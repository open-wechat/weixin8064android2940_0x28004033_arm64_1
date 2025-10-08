package io.flutter.embedding.engine.deferredcomponents;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.eclipsesource.mmv8.Platform;
import com.google.android.play.core.splitinstall.SplitInstallException;
import ga.b;
import ga.c;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.loader.ApplicationInfoLoader;
import io.flutter.embedding.engine.loader.FlutterApplicationInfo;
import io.flutter.embedding.engine.systemchannels.DeferredComponentChannel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import s.e;

/* loaded from: classes11.dex */
public class PlayStoreDeferredComponentManager implements DeferredComponentManager {
    public static final String MAPPING_KEY = DeferredComponentManager.class.getName().concat(".loadingUnitMapping");
    private static final String TAG = "PlayStoreDeferredComponentManager";
    private DeferredComponentChannel channel;
    private Context context;
    private FlutterApplicationInfo flutterApplicationInfo;
    private FlutterJNI flutterJNI;
    private FeatureInstallStateUpdatedListener listener;
    protected SparseArray<String> loadingUnitIdToComponentNames;
    protected SparseArray<String> loadingUnitIdToSharedLibraryNames;
    private Map<String, Integer> nameToSessionId;
    private SparseIntArray sessionIdToLoadingUnitId;
    private SparseArray<String> sessionIdToName;
    private SparseArray<String> sessionIdToState;
    private b splitInstallManager;

    /* renamed from: io.flutter.embedding.engine.deferredcomponents.PlayStoreDeferredComponentManager$1, reason: invalid class name */
    public class AnonymousClass1 {
        final /* synthetic */ String val$componentName;
        final /* synthetic */ int val$loadingUnitId;

        public AnonymousClass1(int i16, String str) {
            this.val$loadingUnitId = i16;
            this.val$componentName = str;
        }

        public void onFailure(Exception exc) {
            SplitInstallException splitInstallException = (SplitInstallException) exc;
            int errorCode = splitInstallException.getErrorCode();
            if (errorCode == -6) {
                PlayStoreDeferredComponentManager.this.flutterJNI.deferredComponentInstallFailure(this.val$loadingUnitId, "Install of deferred component module \"" + this.val$componentName + "\" failed with a network error", true);
                return;
            }
            if (errorCode != -2) {
                PlayStoreDeferredComponentManager.this.flutterJNI.deferredComponentInstallFailure(this.val$loadingUnitId, String.format("Install of deferred component module \"%s\" failed with error %d: %s", this.val$componentName, Integer.valueOf(splitInstallException.getErrorCode()), splitInstallException.getMessage()), false);
                return;
            }
            PlayStoreDeferredComponentManager.this.flutterJNI.deferredComponentInstallFailure(this.val$loadingUnitId, "Install of deferred component module \"" + this.val$componentName + "\" failed as it is unavailable", false);
        }
    }

    /* renamed from: io.flutter.embedding.engine.deferredcomponents.PlayStoreDeferredComponentManager$2, reason: invalid class name */
    public class AnonymousClass2 {
        final /* synthetic */ int val$loadingUnitId;
        final /* synthetic */ String val$resolvedComponentName;

        public AnonymousClass2(String str, int i16) {
            this.val$resolvedComponentName = str;
            this.val$loadingUnitId = i16;
        }

        public void onSuccess(Integer num) {
            PlayStoreDeferredComponentManager.this.sessionIdToName.put(num.intValue(), this.val$resolvedComponentName);
            PlayStoreDeferredComponentManager.this.sessionIdToLoadingUnitId.put(num.intValue(), this.val$loadingUnitId);
            if (PlayStoreDeferredComponentManager.this.nameToSessionId.containsKey(this.val$resolvedComponentName)) {
                PlayStoreDeferredComponentManager.this.sessionIdToState.remove(((Integer) PlayStoreDeferredComponentManager.this.nameToSessionId.get(this.val$resolvedComponentName)).intValue());
            }
            PlayStoreDeferredComponentManager.this.nameToSessionId.put(this.val$resolvedComponentName, num);
            PlayStoreDeferredComponentManager.this.sessionIdToState.put(num.intValue(), "Requested");
        }
    }

    public class FeatureInstallStateUpdatedListener {
        private FeatureInstallStateUpdatedListener() {
        }

        public /* bridge */ /* synthetic */ void onStateUpdate(Object obj) {
            e.a(obj);
            onStateUpdate((c) null);
        }

        public /* synthetic */ FeatureInstallStateUpdatedListener(PlayStoreDeferredComponentManager playStoreDeferredComponentManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        public void onStateUpdate(c cVar) {
            throw null;
        }
    }

    public PlayStoreDeferredComponentManager(Context context, FlutterJNI flutterJNI) {
        this.context = context;
        this.flutterJNI = flutterJNI;
        this.flutterApplicationInfo = ApplicationInfoLoader.load(context);
        throw new RuntimeException("stub!");
    }

    private ApplicationInfo getApplicationInfo() {
        try {
            return this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e16) {
            throw new RuntimeException(e16);
        }
    }

    private void initLoadingUnitMappingToComponentNames() throws NumberFormatException {
        Bundle bundle;
        ApplicationInfo applicationInfo = getApplicationInfo();
        if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
            return;
        }
        String str = MAPPING_KEY;
        String string = bundle.getString(str, null);
        if (string == null) {
            Log.e(TAG, "No loading unit to dynamic feature module name found. Ensure '" + str + "' is defined in the base module's AndroidManifest.");
            return;
        }
        if (string.equals("")) {
            return;
        }
        for (String str2 : string.split(",")) {
            String[] strArrSplit = str2.split(":", -1);
            int i16 = Integer.parseInt(strArrSplit[0]);
            this.loadingUnitIdToComponentNames.put(i16, strArrSplit[1]);
            if (strArrSplit.length > 2) {
                this.loadingUnitIdToSharedLibraryNames.put(i16, strArrSplit[2]);
            }
        }
    }

    private boolean verifyJNI() {
        if (this.flutterJNI != null) {
            return true;
        }
        Log.e(TAG, "No FlutterJNI provided. `setJNI` must be called on the DeferredComponentManager before attempting to load dart libraries or invoking with platform channels.");
        return false;
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public void destroy() {
        throw null;
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public String getDeferredComponentInstallState(int i16, String str) {
        if (str == null) {
            str = this.loadingUnitIdToComponentNames.get(i16);
        }
        if (str == null) {
            Log.e(TAG, "Deferred component name was null and could not be resolved from loading unit id.");
            return Platform.UNKNOWN;
        }
        if (this.nameToSessionId.containsKey(str)) {
            return this.sessionIdToState.get(this.nameToSessionId.get(str).intValue());
        }
        b bVar = null;
        bVar.getInstalledModules();
        throw null;
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public void installDeferredComponent(int i16, String str) {
        if (str == null) {
            str = this.loadingUnitIdToComponentNames.get(i16);
        }
        if (str == null) {
            Log.e(TAG, "Deferred component name was null and could not be resolved from loading unit id.");
        } else {
            if (!str.equals("") || i16 <= 0) {
                throw new RuntimeException("stub!");
            }
            loadDartLibrary(i16, str);
        }
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public void loadAssets(int i16, String str) throws PackageManager.NameNotFoundException {
        if (verifyJNI()) {
            try {
                Context context = this.context;
                Context contextCreatePackageContext = context.createPackageContext(context.getPackageName(), 0);
                this.context = contextCreatePackageContext;
                this.flutterJNI.updateJavaAssetManager(contextCreatePackageContext.getAssets(), this.flutterApplicationInfo.flutterAssetsDir);
            } catch (PackageManager.NameNotFoundException e16) {
                throw new RuntimeException(e16);
            }
        }
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public void loadDartLibrary(int i16, String str) {
        if (verifyJNI() && i16 >= 0) {
            String str2 = this.loadingUnitIdToSharedLibraryNames.get(i16);
            if (str2 == null) {
                str2 = this.flutterApplicationInfo.aotSharedLibraryName + "-" + i16 + ".part.so";
            }
            String str3 = Build.SUPPORTED_ABIS[0];
            String strReplace = str3.replace("-", "_");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LinkedList linkedList = new LinkedList();
            linkedList.add(this.context.getFilesDir());
            for (String str4 : this.context.getApplicationInfo().splitSourceDirs) {
                linkedList.add(new File(str4));
            }
            while (!linkedList.isEmpty()) {
                File file = (File) linkedList.remove();
                if (file == null || !file.isDirectory() || file.listFiles() == null) {
                    String name = file.getName();
                    if (name.endsWith(".apk") && ((name.startsWith(str) || name.startsWith("split_config")) && name.contains(strReplace))) {
                        arrayList.add(file.getAbsolutePath());
                    } else if (name.equals(str2)) {
                        arrayList2.add(file.getAbsolutePath());
                    }
                } else {
                    for (File file2 : file.listFiles()) {
                        linkedList.add(file2);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(str2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(((String) it.next()) + "!lib/" + str3 + "/" + str2);
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList3.add((String) it5.next());
            }
            this.flutterJNI.loadDartDeferredLibrary(i16, (String[]) arrayList3.toArray(new String[arrayList3.size()]));
        }
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public void setDeferredComponentChannel(DeferredComponentChannel deferredComponentChannel) {
        this.channel = deferredComponentChannel;
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public void setJNI(FlutterJNI flutterJNI) {
        this.flutterJNI = flutterJNI;
    }

    @Override // io.flutter.embedding.engine.deferredcomponents.DeferredComponentManager
    public boolean uninstallDeferredComponent(int i16, String str) {
        if (str == null) {
            str = this.loadingUnitIdToComponentNames.get(i16);
        }
        if (str == null) {
            Log.e(TAG, "Deferred component name was null and could not be resolved from loading unit id.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        b bVar = null;
        bVar.deferredUninstall(arrayList);
        throw null;
    }
}
