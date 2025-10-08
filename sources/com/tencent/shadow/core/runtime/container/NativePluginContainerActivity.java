package com.tencent.shadow.core.runtime.container;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Dialog;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.LoaderManager;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.SharedElementCallback;
import android.app.TaskStackBuilder;
import android.app.VoiceInteractor;
import android.app.assist.AssistContent;
import android.content.AttributionSource;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextParams;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.LocusId;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.OutcomeReceiver;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.Display;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.InputQueue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import android.widget.Toolbar;
import android.window.OnBackInvokedDispatcher;
import android.window.SplashScreen;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import ie0.a;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import je0.c;

/* loaded from: classes14.dex */
public class NativePluginContainerActivity extends GeneratedNativePluginContainerActivity implements HostActivity, HostNativeActivityDelegator {
    private static final Logger logger = LoggerFactory.getLogger("WVA.NativePluginContainerActivity");
    private byte _hellAccFlag_;
    HostNativeActivityDelegate hostActivityDelegate;
    private boolean isBeforeOnCreate = true;
    private Resources.Theme mHostTheme;

    /* JADX WARN: Multi-variable type inference failed */
    public NativePluginContainerActivity() {
        HostNativeActivityDelegate hostNativeActivityDelegate;
        DelegateProvider delegateProvider = DelegateProviderHolder.getDelegateProvider(getDelegateProviderKey());
        if (delegateProvider != 0) {
            hostNativeActivityDelegate = (HostNativeActivityDelegate) delegateProvider.getHostActivityDelegate(getClass());
            hostNativeActivityDelegate.setDelegator(this);
        } else {
            logger.error("NativePluginContainerActivity: DelegateProviderHolder\u6ca1\u6709\u521d\u59cb\u5316");
            hostNativeActivityDelegate = null;
        }
        super.hostActivityDelegate = hostNativeActivityDelegate;
        this.hostActivityDelegate = hostNativeActivityDelegate;
    }

    private boolean isIllegalIntent(Bundle bundle) {
        Bundle extras = getIntent().getExtras();
        if (extras == null && bundle == null) {
            return true;
        }
        if (bundle == null) {
            bundle = extras;
        }
        try {
            String string = bundle.getString(DelegateProvider.LOADER_VERSION_KEY);
            long j16 = bundle.getLong(DelegateProvider.PROCESS_ID_KEY);
            if ("1.1.1".equals(string)) {
                return j16 != DelegateProviderHolder.sCustomPid;
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superAddContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super._superAddContentView(view, layoutParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superApplyOverrideConfiguration(Configuration configuration) {
        super._superApplyOverrideConfiguration(configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superAttachBaseContext(Context context) {
        super._superAttachBaseContext(context);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindIsolatedService(Intent intent, int i16, String str, Executor executor, ServiceConnection serviceConnection) {
        return super._superBindIsolatedService(intent, i16, str, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindService(Intent intent, int i16, Executor executor, ServiceConnection serviceConnection) {
        return super._superBindService(intent, i16, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindServiceAsUser(Intent intent, ServiceConnection serviceConnection, int i16, UserHandle userHandle) {
        return super._superBindServiceAsUser(intent, serviceConnection, i16, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckCallingOrSelfPermission(String str) {
        return super._superCheckCallingOrSelfPermission(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckCallingOrSelfUriPermission(Uri uri, int i16) {
        return super._superCheckCallingOrSelfUriPermission(uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int[] _superCheckCallingOrSelfUriPermissions(List list, int i16) {
        return super._superCheckCallingOrSelfUriPermissions(list, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckCallingPermission(String str) {
        return super._superCheckCallingPermission(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckCallingUriPermission(Uri uri, int i16) {
        return super._superCheckCallingUriPermission(uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int[] _superCheckCallingUriPermissions(List list, int i16) {
        return super._superCheckCallingUriPermissions(list, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckPermission(String str, int i16, int i17) {
        return super._superCheckPermission(str, i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckSelfPermission(String str) {
        return super._superCheckSelfPermission(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckUriPermission(Uri uri, int i16, int i17, int i18) {
        return super._superCheckUriPermission(uri, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int[] _superCheckUriPermissions(List list, int i16, int i17, int i18) {
        return super._superCheckUriPermissions(list, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superClearOverrideActivityTransition(int i16) {
        super._superClearOverrideActivityTransition(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superClearWallpaper() throws IOException {
        super._superClearWallpaper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superCloseContextMenu() {
        super._superCloseContextMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superCloseOptionsMenu() {
        super._superCloseOptionsMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateAttributionContext(String str) {
        return super._superCreateAttributionContext(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateConfigurationContext(Configuration configuration) {
        return super._superCreateConfigurationContext(configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateContext(ContextParams contextParams) {
        return super._superCreateContext(contextParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateContextForSplit(String str) {
        return super._superCreateContextForSplit(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateDeviceContext(int i16) {
        return super._superCreateDeviceContext(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateDeviceProtectedStorageContext() {
        return super._superCreateDeviceProtectedStorageContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateDisplayContext(Display display) {
        return super._superCreateDisplayContext(display);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreatePackageContext(String str, int i16) {
        return super._superCreatePackageContext(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ PendingIntent _superCreatePendingResult(int i16, Intent intent, int i17) {
        return super._superCreatePendingResult(i16, intent, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateWindowContext(int i16, Bundle bundle) {
        return super._superCreateWindowContext(i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String[] _superDatabaseList() {
        return super._superDatabaseList();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDeleteDatabase(String str) {
        return super._superDeleteDatabase(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDeleteFile(String str) {
        return super._superDeleteFile(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDeleteSharedPreferences(String str) {
        return super._superDeleteSharedPreferences(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superDismissDialog(int i16) {
        super._superDismissDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superDismissKeyboardShortcutsHelper() {
        super._superDismissKeyboardShortcutsHelper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDispatchGenericMotionEvent(MotionEvent motionEvent) {
        return super._superDispatchGenericMotionEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDispatchKeyEvent(KeyEvent keyEvent) {
        return super._superDispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return super._superDispatchKeyShortcutEvent(keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return super._superDispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDispatchTouchEvent(MotionEvent motionEvent) {
        return super._superDispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superDispatchTrackballEvent(MotionEvent motionEvent) {
        return super._superDispatchTrackballEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super._superDump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnforceCallingOrSelfPermission(String str, String str2) {
        super._superEnforceCallingOrSelfPermission(str, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnforceCallingOrSelfUriPermission(Uri uri, int i16, String str) {
        super._superEnforceCallingOrSelfUriPermission(uri, i16, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnforceCallingPermission(String str, String str2) {
        super._superEnforceCallingPermission(str, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnforceCallingUriPermission(Uri uri, int i16, String str) {
        super._superEnforceCallingUriPermission(uri, i16, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnforcePermission(String str, int i16, int i17, String str2) {
        super._superEnforcePermission(str, i16, i17, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnforceUriPermission(Uri uri, int i16, int i17, int i18, String str) {
        super._superEnforceUriPermission(uri, i16, i17, i18, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnterPictureInPictureMode() {
        super._superEnterPictureInPictureMode();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String[] _superFileList() {
        return super._superFileList();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ View _superFindViewById(int i16) {
        return super._superFindViewById(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superFinish() {
        super._superFinish();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superFinishActivity(int i16) {
        super._superFinishActivity(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superFinishActivityFromChild(Activity activity, int i16) {
        super._superFinishActivityFromChild(activity, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superFinishAffinity() {
        super._superFinishAffinity();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superFinishAfterTransition() {
        super._superFinishAfterTransition();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superFinishAndRemoveTask() {
        super._superFinishAndRemoveTask();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superFinishFromChild(Activity activity) {
        super._superFinishFromChild(activity);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ActionBar _superGetActionBar() {
        return super._superGetActionBar();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Application _superGetApplication() {
        return super._superGetApplication();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superGetApplicationContext() {
        return super._superGetApplicationContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ApplicationInfo _superGetApplicationInfo() {
        return super._superGetApplicationInfo();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ AssetManager _superGetAssets() {
        return super._superGetAssets();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ AttributionSource _superGetAttributionSource() {
        return super._superGetAttributionSource();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetAttributionTag() {
        return super._superGetAttributionTag();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superGetBaseContext() {
        return super._superGetBaseContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetCacheDir() {
        return super._superGetCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ComponentName _superGetCallingActivity() {
        return super._superGetCallingActivity();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetCallingPackage() {
        return super._superGetCallingPackage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetChangingConfigurations() {
        return super._superGetChangingConfigurations();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ClassLoader _superGetClassLoader() {
        return super._superGetClassLoader();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetCodeCacheDir() {
        return super._superGetCodeCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ComponentName _superGetComponentName() {
        return super._superGetComponentName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ContentResolver _superGetContentResolver() {
        return super._superGetContentResolver();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Scene _superGetContentScene() {
        return super._superGetContentScene();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ TransitionManager _superGetContentTransitionManager() {
        return super._superGetContentTransitionManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ View _superGetCurrentFocus() {
        return super._superGetCurrentFocus();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetDataDir() {
        return super._superGetDataDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetDatabasePath(String str) {
        return super._superGetDatabasePath(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetDeviceId() {
        return super._superGetDeviceId();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetDir(String str, int i16) {
        return super._superGetDir(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Display _superGetDisplay() {
        return super._superGetDisplay();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetExternalCacheDir() {
        return super._superGetExternalCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File[] _superGetExternalCacheDirs() {
        return super._superGetExternalCacheDirs();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetExternalFilesDir(String str) {
        return super._superGetExternalFilesDir(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File[] _superGetExternalFilesDirs(String str) {
        return super._superGetExternalFilesDirs(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File[] _superGetExternalMediaDirs() {
        return super._superGetExternalMediaDirs();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetFileStreamPath(String str) {
        return super._superGetFileStreamPath(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetFilesDir() {
        return super._superGetFilesDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ FragmentManager _superGetFragmentManager() {
        return super._superGetFragmentManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Intent _superGetIntent() {
        return super._superGetIntent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Object _superGetLastNonConfigurationInstance() {
        return super._superGetLastNonConfigurationInstance();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetLaunchedFromPackage() {
        return super._superGetLaunchedFromPackage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetLaunchedFromUid() {
        return super._superGetLaunchedFromUid();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ LayoutInflater _superGetLayoutInflater() {
        return super._superGetLayoutInflater();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ LoaderManager _superGetLoaderManager() {
        return super._superGetLoaderManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetLocalClassName() {
        return super._superGetLocalClassName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Executor _superGetMainExecutor() {
        return super._superGetMainExecutor();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Looper _superGetMainLooper() {
        return super._superGetMainLooper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetMaxNumPictureInPictureActions() {
        return super._superGetMaxNumPictureInPictureActions();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ MediaController _superGetMediaController() {
        return super._superGetMediaController();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ MenuInflater _superGetMenuInflater() {
        return super._superGetMenuInflater();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetNoBackupFilesDir() {
        return super._superGetNoBackupFilesDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File _superGetObbDir() {
        return super._superGetObbDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ File[] _superGetObbDirs() {
        return super._superGetObbDirs();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ OnBackInvokedDispatcher _superGetOnBackInvokedDispatcher() {
        return super._superGetOnBackInvokedDispatcher();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetOpPackageName() {
        return super._superGetOpPackageName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetPackageCodePath() {
        return super._superGetPackageCodePath();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ PackageManager _superGetPackageManager() {
        return super._superGetPackageManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetPackageName() {
        return super._superGetPackageName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetPackageResourcePath() {
        return super._superGetPackageResourcePath();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ContextParams _superGetParams() {
        return super._superGetParams();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Activity _superGetParent() {
        return super._superGetParent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Intent _superGetParentActivityIntent() {
        return super._superGetParentActivityIntent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ SharedPreferences _superGetPreferences(int i16) {
        return super._superGetPreferences(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Uri _superGetReferrer() {
        return super._superGetReferrer();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetRequestedOrientation() {
        return super._superGetRequestedOrientation();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Resources _superGetResources() {
        return super._superGetResources();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ SearchEvent _superGetSearchEvent() {
        return super._superGetSearchEvent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ SharedPreferences _superGetSharedPreferences(String str, int i16) {
        return super._superGetSharedPreferences(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ SplashScreen _superGetSplashScreen() {
        return super._superGetSplashScreen();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Object _superGetSystemService(String str) {
        return super._superGetSystemService(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ String _superGetSystemServiceName(Class cls) {
        return super._superGetSystemServiceName(cls);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetTaskId() {
        return super._superGetTaskId();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Resources.Theme _superGetTheme() {
        return super._superGetTheme();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ CharSequence _superGetTitle() {
        return super._superGetTitle();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetTitleColor() {
        return super._superGetTitleColor();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ VoiceInteractor _superGetVoiceInteractor() {
        return super._superGetVoiceInteractor();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetVolumeControlStream() {
        return super._superGetVolumeControlStream();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Drawable _superGetWallpaper() {
        return super._superGetWallpaper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetWallpaperDesiredMinimumHeight() {
        return super._superGetWallpaperDesiredMinimumHeight();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superGetWallpaperDesiredMinimumWidth() {
        return super._superGetWallpaperDesiredMinimumWidth();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Window _superGetWindow() {
        return super._superGetWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ WindowManager _superGetWindowManager() {
        return super._superGetWindowManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superGrantUriPermission(String str, Uri uri, int i16) {
        super._superGrantUriPermission(str, uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superHasWindowFocus() {
        return super._superHasWindowFocus();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superInvalidateOptionsMenu() {
        super._superInvalidateOptionsMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsActivityTransitionRunning() {
        return super._superIsActivityTransitionRunning();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsChangingConfigurations() {
        return super._superIsChangingConfigurations();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsChild() {
        return super._superIsChild();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsDestroyed() {
        return super._superIsDestroyed();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsDeviceProtectedStorage() {
        return super._superIsDeviceProtectedStorage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsFinishing() {
        return super._superIsFinishing();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsImmersive() {
        return super._superIsImmersive();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsInMultiWindowMode() {
        return super._superIsInMultiWindowMode();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsInPictureInPictureMode() {
        return super._superIsInPictureInPictureMode();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsLaunchedFromBubble() {
        return super._superIsLaunchedFromBubble();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsLocalVoiceInteractionSupported() {
        return super._superIsLocalVoiceInteractionSupported();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsRestricted() {
        return super._superIsRestricted();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsTaskRoot() {
        return super._superIsTaskRoot();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsUiContext() {
        return super._superIsUiContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsVoiceInteraction() {
        return super._superIsVoiceInteraction();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superIsVoiceInteractionRoot() {
        return super._superIsVoiceInteractionRoot();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Cursor _superManagedQuery(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return super._superManagedQuery(uri, strArr, str, strArr2, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superMoveDatabaseFrom(Context context, String str) {
        return super._superMoveDatabaseFrom(context, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superMoveSharedPreferencesFrom(Context context, String str) {
        return super._superMoveSharedPreferencesFrom(context, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superMoveTaskToBack(boolean z16) {
        return super._superMoveTaskToBack(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superNavigateUpTo(Intent intent) {
        return super._superNavigateUpTo(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superNavigateUpToFromChild(Activity activity, Intent intent) {
        return super._superNavigateUpToFromChild(activity, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnActionModeFinished(ActionMode actionMode) {
        super._superOnActionModeFinished(actionMode);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnActionModeStarted(ActionMode actionMode) {
        super._superOnActionModeStarted(actionMode);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnActivityReenter(int i16, Intent intent) {
        super._superOnActivityReenter(i16, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnActivityResult(int i16, int i17, Intent intent) {
        super._superOnActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnApplyThemeResource(Resources.Theme theme, int i16, boolean z16) {
        super._superOnApplyThemeResource(theme, i16, z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnAttachFragment(Fragment fragment) {
        super._superOnAttachFragment(fragment);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnAttachedToWindow() {
        super._superOnAttachedToWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnBackPressed() {
        super._superOnBackPressed();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnChildTitleChanged(Activity activity, CharSequence charSequence) {
        super._superOnChildTitleChanged(activity, charSequence);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnConfigurationChanged(Configuration configuration) {
        super._superOnConfigurationChanged(configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnContentChanged() {
        super._superOnContentChanged();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnContextItemSelected(MenuItem menuItem) {
        return super._superOnContextItemSelected(menuItem);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnContextMenuClosed(Menu menu) {
        super._superOnContextMenuClosed(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super._superOnCreate(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super._superOnCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ CharSequence _superOnCreateDescription() {
        return super._superOnCreateDescription();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Dialog _superOnCreateDialog(int i16) {
        return super._superOnCreateDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super._superOnCreateNavigateUpTaskStack(taskStackBuilder);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnCreateOptionsMenu(Menu menu) {
        return super._superOnCreateOptionsMenu(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnCreatePanelMenu(int i16, Menu menu) {
        return super._superOnCreatePanelMenu(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ View _superOnCreatePanelView(int i16) {
        return super._superOnCreatePanelView(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        return super._superOnCreateThumbnail(bitmap, canvas);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ View _superOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return super._superOnCreateView(view, str, context, attributeSet);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnDestroy() {
        super._superOnDestroy();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnDetachedFromWindow() {
        super._superOnDetachedFromWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnEnterAnimationComplete() {
        super._superOnEnterAnimationComplete();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnGenericMotionEvent(MotionEvent motionEvent) {
        return super._superOnGenericMotionEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnGetDirectActions(CancellationSignal cancellationSignal, Consumer consumer) {
        super._superOnGetDirectActions(cancellationSignal, consumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnKeyDown(int i16, KeyEvent keyEvent) {
        return super._superOnKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnKeyLongPress(int i16, KeyEvent keyEvent) {
        return super._superOnKeyLongPress(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        return super._superOnKeyMultiple(i16, i17, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnKeyShortcut(int i16, KeyEvent keyEvent) {
        return super._superOnKeyShortcut(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnKeyUp(int i16, KeyEvent keyEvent) {
        return super._superOnKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnLocalVoiceInteractionStarted() {
        super._superOnLocalVoiceInteractionStarted();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnLocalVoiceInteractionStopped() {
        super._superOnLocalVoiceInteractionStopped();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnLowMemory() {
        super._superOnLowMemory();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnMenuOpened(int i16, Menu menu) {
        return super._superOnMenuOpened(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnMultiWindowModeChanged(boolean z16) {
        super._superOnMultiWindowModeChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnNavigateUp() {
        return super._superOnNavigateUp();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnNavigateUpFromChild(Activity activity) {
        return super._superOnNavigateUpFromChild(activity);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnNewIntent(Intent intent) {
        super._superOnNewIntent(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnOptionsItemSelected(MenuItem menuItem) {
        return super._superOnOptionsItemSelected(menuItem);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnOptionsMenuClosed(Menu menu) {
        super._superOnOptionsMenuClosed(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPanelClosed(int i16, Menu menu) {
        super._superOnPanelClosed(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPause() {
        super._superOnPause();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer consumer) {
        super._superOnPerformDirectAction(str, bundle, cancellationSignal, consumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPictureInPictureModeChanged(boolean z16) {
        super._superOnPictureInPictureModeChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnPictureInPictureRequested() {
        return super._superOnPictureInPictureRequested();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super._superOnPictureInPictureUiStateChanged(pictureInPictureUiState);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPointerCaptureChanged(boolean z16) {
        super._superOnPointerCaptureChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPostCreate(Bundle bundle) {
        super._superOnPostCreate(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPostResume() {
        super._superOnPostResume();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPrepareDialog(int i16, Dialog dialog) {
        super._superOnPrepareDialog(i16, dialog);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super._superOnPrepareNavigateUpTaskStack(taskStackBuilder);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnPrepareOptionsMenu(Menu menu) {
        return super._superOnPrepareOptionsMenu(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnPreparePanel(int i16, View view, Menu menu) {
        return super._superOnPreparePanel(i16, view, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnProvideAssistContent(AssistContent assistContent) {
        super._superOnProvideAssistContent(assistContent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnProvideAssistData(Bundle bundle) {
        super._superOnProvideAssistData(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnProvideKeyboardShortcuts(List list, Menu menu, int i16) {
        super._superOnProvideKeyboardShortcuts(list, menu, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Uri _superOnProvideReferrer() {
        return super._superOnProvideReferrer();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super._superOnRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnRestart() {
        super._superOnRestart();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnRestoreInstanceState(Bundle bundle) {
        super._superOnRestoreInstanceState(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnResume() {
        super._superOnResume();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnSaveInstanceState(Bundle bundle) {
        super._superOnSaveInstanceState(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnSearchRequested() {
        return super._superOnSearchRequested();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnStart() {
        super._superOnStart();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnStateNotSaved() {
        super._superOnStateNotSaved();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnStop() {
        super._superOnStop();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnTitleChanged(CharSequence charSequence, int i16) {
        super._superOnTitleChanged(charSequence, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnTopResumedActivityChanged(boolean z16) {
        super._superOnTopResumedActivityChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnTouchEvent(MotionEvent motionEvent) {
        return super._superOnTouchEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnTrackballEvent(MotionEvent motionEvent) {
        return super._superOnTrackballEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnTrimMemory(int i16) {
        super._superOnTrimMemory(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnUserInteraction() {
        super._superOnUserInteraction();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnUserLeaveHint() {
        super._superOnUserLeaveHint();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnVisibleBehindCanceled() {
        super._superOnVisibleBehindCanceled();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        super._superOnWindowAttributesChanged(layoutParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnWindowFocusChanged(boolean z16) {
        super._superOnWindowFocusChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ActionMode _superOnWindowStartingActionMode(ActionMode.Callback callback) {
        return super._superOnWindowStartingActionMode(callback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOpenContextMenu(View view) {
        super._superOpenContextMenu(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ FileInputStream _superOpenFileInput(String str) {
        return super._superOpenFileInput(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ FileOutputStream _superOpenFileOutput(String str, int i16) {
        return super._superOpenFileOutput(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOpenOptionsMenu() {
        super._superOpenOptionsMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ SQLiteDatabase _superOpenOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory) {
        return super._superOpenOrCreateDatabase(str, i16, cursorFactory);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOverrideActivityTransition(int i16, int i17, int i18) {
        super._superOverrideActivityTransition(i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOverridePendingTransition(int i16, int i17) {
        super._superOverridePendingTransition(i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Drawable _superPeekWallpaper() {
        return super._superPeekWallpaper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superPostponeEnterTransition() {
        super._superPostponeEnterTransition();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRecreate() {
        super._superRecreate();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRegisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super._superRegisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRegisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        super._superRegisterComponentCallbacks(componentCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRegisterDeviceIdChangeListener(Executor executor, IntConsumer intConsumer) {
        super._superRegisterDeviceIdChangeListener(executor, intConsumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRegisterForContextMenu(View view) {
        super._superRegisterForContextMenu(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return super._superRegisterReceiver(broadcastReceiver, intentFilter);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRegisterScreenCaptureCallback(Executor executor, Activity.ScreenCaptureCallback screenCaptureCallback) {
        super._superRegisterScreenCaptureCallback(executor, screenCaptureCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superReleaseInstance() {
        return super._superReleaseInstance();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRemoveDialog(int i16) {
        super._superRemoveDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRemoveStickyBroadcast(Intent intent) {
        super._superRemoveStickyBroadcast(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRemoveStickyBroadcastAsUser(Intent intent, UserHandle userHandle) {
        super._superRemoveStickyBroadcastAsUser(intent, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superReportFullyDrawn() {
        super._superReportFullyDrawn();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ DragAndDropPermissions _superRequestDragAndDropPermissions(DragEvent dragEvent) {
        return super._superRequestDragAndDropPermissions(dragEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRequestFullscreenMode(int i16, OutcomeReceiver outcomeReceiver) {
        super._superRequestFullscreenMode(i16, outcomeReceiver);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRequestPermissions(String[] strArr, int i16) {
        super._superRequestPermissions(strArr, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRequestShowKeyboardShortcuts() {
        super._superRequestShowKeyboardShortcuts();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superRequestVisibleBehind(boolean z16) {
        return super._superRequestVisibleBehind(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superRequestWindowFeature(int i16) {
        return super._superRequestWindowFeature(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ View _superRequireViewById(int i16) {
        return super._superRequireViewById(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRevokeSelfPermissionOnKill(String str) {
        super._superRevokeSelfPermissionOnKill(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRevokeSelfPermissionsOnKill(Collection collection) {
        super._superRevokeSelfPermissionsOnKill(collection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRevokeUriPermission(Uri uri, int i16) {
        super._superRevokeUriPermission(uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRunOnUiThread(Runnable runnable) {
        super._superRunOnUiThread(runnable);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendBroadcast(Intent intent) {
        super._superSendBroadcast(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendBroadcastAsUser(Intent intent, UserHandle userHandle) {
        super._superSendBroadcastAsUser(intent, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendBroadcastWithMultiplePermissions(Intent intent, String[] strArr) {
        super._superSendBroadcastWithMultiplePermissions(intent, strArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendOrderedBroadcast(Intent intent, int i16, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, String str3, Bundle bundle, Bundle bundle2) {
        super._superSendOrderedBroadcast(intent, i16, str, str2, broadcastReceiver, handler, str3, bundle, bundle2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle) {
        super._superSendOrderedBroadcastAsUser(intent, userHandle, str, broadcastReceiver, handler, i16, str2, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendStickyBroadcast(Intent intent) {
        super._superSendStickyBroadcast(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendStickyBroadcastAsUser(Intent intent, UserHandle userHandle) {
        super._superSendStickyBroadcastAsUser(intent, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendStickyOrderedBroadcast(Intent intent, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle) {
        super._superSendStickyOrderedBroadcast(intent, broadcastReceiver, handler, i16, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendStickyOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle) {
        super._superSendStickyOrderedBroadcastAsUser(intent, userHandle, broadcastReceiver, handler, i16, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetActionBar(Toolbar toolbar) {
        super._superSetActionBar(toolbar);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetContentTransitionManager(TransitionManager transitionManager) {
        super._superSetContentTransitionManager(transitionManager);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetContentView(int i16) {
        super._superSetContentView(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetDefaultKeyMode(int i16) {
        super._superSetDefaultKeyMode(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        super._superSetEnterSharedElementCallback(sharedElementCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        super._superSetExitSharedElementCallback(sharedElementCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetFeatureDrawable(int i16, Drawable drawable) {
        super._superSetFeatureDrawable(i16, drawable);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetFeatureDrawableAlpha(int i16, int i17) {
        super._superSetFeatureDrawableAlpha(i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetFeatureDrawableResource(int i16, int i17) {
        super._superSetFeatureDrawableResource(i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetFeatureDrawableUri(int i16, Uri uri) {
        super._superSetFeatureDrawableUri(i16, uri);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetFinishOnTouchOutside(boolean z16) {
        super._superSetFinishOnTouchOutside(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetImmersive(boolean z16) {
        super._superSetImmersive(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetInheritShowWhenLocked(boolean z16) {
        super._superSetInheritShowWhenLocked(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetIntent(Intent intent) {
        super._superSetIntent(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetLocusContext(LocusId locusId, Bundle bundle) {
        super._superSetLocusContext(locusId, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetMediaController(MediaController mediaController) {
        super._superSetMediaController(mediaController);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        super._superSetPictureInPictureParams(pictureInPictureParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetProgress(int i16) {
        super._superSetProgress(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetProgressBarIndeterminate(boolean z16) {
        super._superSetProgressBarIndeterminate(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetProgressBarIndeterminateVisibility(boolean z16) {
        super._superSetProgressBarIndeterminateVisibility(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetProgressBarVisibility(boolean z16) {
        super._superSetProgressBarVisibility(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetRecentsScreenshotEnabled(boolean z16) {
        super._superSetRecentsScreenshotEnabled(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetRequestedOrientation(int i16) {
        super._superSetRequestedOrientation(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetResult(int i16) {
        super._superSetResult(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetSecondaryProgress(int i16) {
        super._superSetSecondaryProgress(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetShouldDockBigOverlays(boolean z16) {
        super._superSetShouldDockBigOverlays(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetShowWhenLocked(boolean z16) {
        super._superSetShowWhenLocked(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetTaskDescription(ActivityManager.TaskDescription taskDescription) {
        super._superSetTaskDescription(taskDescription);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetTheme(int i16) {
        super._superSetTheme(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetTitle(int i16) {
        super._superSetTitle(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetTitleColor(int i16) {
        super._superSetTitleColor(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superSetTranslucent(boolean z16) {
        return super._superSetTranslucent(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetTurnScreenOn(boolean z16) {
        super._superSetTurnScreenOn(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetVisible(boolean z16) {
        super._superSetVisible(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetVolumeControlStream(int i16) {
        super._superSetVolumeControlStream(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetVrModeEnabled(boolean z16, ComponentName componentName) throws PackageManager.NameNotFoundException {
        super._superSetVrModeEnabled(z16, componentName);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetWallpaper(Bitmap bitmap) throws IOException {
        super._superSetWallpaper(bitmap);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superShouldDockBigOverlays() {
        return super._superShouldDockBigOverlays();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superShouldShowRequestPermissionRationale(String str) {
        return super._superShouldShowRequestPermissionRationale(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superShouldUpRecreateTask(Intent intent) {
        return super._superShouldUpRecreateTask(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superShowAssist(Bundle bundle) {
        return super._superShowAssist(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superShowDialog(int i16) {
        super._superShowDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superShowLockTaskEscapeMessage() {
        super._superShowLockTaskEscapeMessage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ActionMode _superStartActionMode(ActionMode.Callback callback) {
        return super._superStartActionMode(callback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivities(Intent[] intentArr) {
        super._superStartActivities(intentArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivity(Intent intent) {
        super._superStartActivity(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivityForResult(Intent intent, int i16) {
        super._superStartActivityForResult(intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivityFromChild(Activity activity, Intent intent, int i16) {
        super._superStartActivityFromChild(activity, intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivityFromFragment(Fragment fragment, Intent intent, int i16) {
        super._superStartActivityFromFragment(fragment, intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superStartActivityIfNeeded(Intent intent, int i16) {
        return super._superStartActivityIfNeeded(intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ComponentName _superStartForegroundService(Intent intent) {
        return super._superStartForegroundService(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superStartInstrumentation(ComponentName componentName, String str, Bundle bundle) {
        return super._superStartInstrumentation(componentName, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18) throws IntentSender.SendIntentException {
        super._superStartIntentSender(intentSender, intent, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19) throws IntentSender.SendIntentException {
        super._superStartIntentSenderForResult(intentSender, i16, intent, i17, i18, i19);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19) throws IntentSender.SendIntentException {
        super._superStartIntentSenderFromChild(activity, intentSender, i16, intent, i17, i18, i19);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartLocalVoiceInteraction(Bundle bundle) {
        super._superStartLocalVoiceInteraction(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartLockTask() {
        super._superStartLockTask();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartManagingCursor(Cursor cursor) {
        super._superStartManagingCursor(cursor);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superStartNextMatchingActivity(Intent intent) {
        return super._superStartNextMatchingActivity(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartPostponedEnterTransition() {
        super._superStartPostponedEnterTransition();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartSearch(String str, boolean z16, Bundle bundle, boolean z17) {
        super._superStartSearch(str, z16, bundle, z17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ComponentName _superStartService(Intent intent) {
        return super._superStartService(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStopLocalVoiceInteraction() {
        super._superStopLocalVoiceInteraction();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStopLockTask() {
        super._superStopLockTask();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStopManagingCursor(Cursor cursor) {
        super._superStopManagingCursor(cursor);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superStopService(Intent intent) {
        return super._superStopService(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superTakeKeyEvents(boolean z16) {
        super._superTakeKeyEvents(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superTriggerSearch(String str, Bundle bundle) {
        super._superTriggerSearch(str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUnbindService(ServiceConnection serviceConnection) {
        super._superUnbindService(serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUnregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super._superUnregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUnregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        super._superUnregisterComponentCallbacks(componentCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUnregisterDeviceIdChangeListener(IntConsumer intConsumer) {
        super._superUnregisterDeviceIdChangeListener(intConsumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUnregisterForContextMenu(View view) {
        super._superUnregisterForContextMenu(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUnregisterReceiver(BroadcastReceiver broadcastReceiver) {
        super._superUnregisterReceiver(broadcastReceiver);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUnregisterScreenCaptureCallback(Activity.ScreenCaptureCallback screenCaptureCallback) {
        super._superUnregisterScreenCaptureCallback(screenCaptureCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superUpdateServiceGroup(ServiceConnection serviceConnection, int i16, int i17) {
        super._superUpdateServiceGroup(serviceConnection, i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return super.dispatchTrackballEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ComponentName getCallingActivity() {
        return super.getCallingActivity();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.content.ContextWrapper, android.content.Context, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ClassLoader getClassLoader() {
        return super.getClassLoader();
    }

    public String getDelegateProviderKey() {
        return DelegateProviderHolder.DEFAULT_KEY;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivityDelegator
    public HostActivity getHostActivity() {
        return this;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivity
    public Activity getImplementActivity() {
        return this;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivity
    public EditText getImplementEditText(Context context) {
        return null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivity
    public SurfaceView getImplementSurfaceView(Context context) {
        return null;
    }

    @Override // com.tencent.shadow.core.runtime.container.HostActivity
    public Window getImplementWindow() {
        return getWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ LayoutInflater getLayoutInflater() {
        return super.getLayoutInflater();
    }

    @Override // android.content.ContextWrapper, android.content.Context, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public PackageManager getPackageManager() {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        return hostNativeActivityDelegate != null ? hostNativeActivityDelegate.getPackageManager() : super.getPackageManager();
    }

    public final Object getPluginActivity() {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            return hostNativeActivityDelegate.getPluginActivity();
        }
        return null;
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Resources getResources() {
        return super.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Resources.Theme getTheme() {
        if (!this.isBeforeOnCreate) {
            return super.getTheme();
        }
        if (this.mHostTheme == null) {
            this.mHostTheme = super.getResources().newTheme();
        }
        return this.mHostTheme;
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean isChangingConfigurations() {
        return super.isChangingConfigurations();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onActionModeStarted(ActionMode actionMode) {
        super.onActionModeStarted(actionMode);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onActivityReenter(int i16, Intent intent) {
        super.onActivityReenter(i16, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.NativeActivity, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onContentChanged() {
        super.onContentChanged();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onContextItemSelected(MenuItem menuItem) {
        return super.onContextItemSelected(menuItem);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onContextMenuClosed(Menu menu) {
        super.onContextMenuClosed(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.View.OnCreateContextMenuListener
    public /* bridge */ /* synthetic */ void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ CharSequence onCreateDescription() {
        return super.onCreateDescription();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super.onCreateNavigateUpTaskStack(taskStackBuilder);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean onCreatePanelMenu(int i16, Menu menu) {
        return super.onCreatePanelMenu(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ View onCreatePanelView(int i16) {
        return super.onCreatePanelView(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        return super.onCreateThumbnail(bitmap, canvas);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.LayoutInflater.Factory2
    public /* bridge */ /* synthetic */ View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return super.onCreateView(view, str, context, attributeSet);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onGetDirectActions(CancellationSignal cancellationSignal, Consumer consumer) {
        super.onGetDirectActions(cancellationSignal, consumer);
    }

    @Override // android.app.NativeActivity, android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.onGlobalLayout();
        } else {
            super.onGlobalLayout();
        }
    }

    @Override // android.app.NativeActivity, android.view.InputQueue.Callback
    public void onInputQueueCreated(InputQueue inputQueue) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.onInputQueueCreated(inputQueue);
        } else {
            super.onInputQueueCreated(inputQueue);
        }
    }

    @Override // android.app.NativeActivity, android.view.InputQueue.Callback
    public void onInputQueueDestroyed(InputQueue inputQueue) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.onInputQueueDestroyed(inputQueue);
        } else {
            super.onInputQueueDestroyed(inputQueue);
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyLongPress(int i16, KeyEvent keyEvent) {
        return super.onKeyLongPress(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        return super.onKeyMultiple(i16, i17, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onKeyShortcut(int i16, KeyEvent keyEvent) {
        return super.onKeyShortcut(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i16, KeyEvent keyEvent) {
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onLocalVoiceInteractionStarted() {
        super.onLocalVoiceInteractionStarted();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onLocalVoiceInteractionStopped() {
        super.onLocalVoiceInteractionStopped();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.NativeActivity, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onLowMemory() {
        super.onLowMemory();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean onMenuOpened(int i16, Menu menu) {
        return super.onMenuOpened(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onMultiWindowModeChanged(boolean z16) {
        super.onMultiWindowModeChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onNavigateUp() {
        return super.onNavigateUp();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onNavigateUpFromChild(Activity activity) {
        return super.onNavigateUpFromChild(activity);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onOptionsMenuClosed(Menu menu) {
        super.onOptionsMenuClosed(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onPanelClosed(int i16, Menu menu) {
        super.onPanelClosed(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer consumer) {
        super.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onPictureInPictureModeChanged(boolean z16) {
        super.onPictureInPictureModeChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onPictureInPictureRequested() {
        return super.onPictureInPictureRequested();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onPointerCaptureChanged(boolean z16) {
        super.onPointerCaptureChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onPostCreate(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super.onPrepareNavigateUpTaskStack(taskStackBuilder);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onPrepareOptionsMenu(Menu menu) {
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean onPreparePanel(int i16, View view, Menu menu) {
        return super.onPreparePanel(i16, view, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onProvideAssistContent(AssistContent assistContent) {
        super.onProvideAssistContent(assistContent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onProvideAssistData(Bundle bundle) {
        super.onProvideAssistData(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onProvideKeyboardShortcuts(List list, Menu menu, int i16) {
        super.onProvideKeyboardShortcuts(list, menu, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ Uri onProvideReferrer() {
        return super.onProvideReferrer();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onRestoreInstanceState(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean onSearchRequested() {
        return super.onSearchRequested();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onStateNotSaved() {
        super.onStateNotSaved();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onTopResumedActivityChanged(boolean z16) {
        super.onTopResumedActivityChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ boolean onTrackballEvent(MotionEvent motionEvent) {
        return super.onTrackballEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.content.ComponentCallbacks2
    public /* bridge */ /* synthetic */ void onTrimMemory(int i16) {
        super.onTrimMemory(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onUserInteraction() {
        super.onUserInteraction();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onVisibleBehindCanceled() {
        super.onVisibleBehindCanceled();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        super.onWindowAttributesChanged(layoutParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.NativeActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return super.onWindowStartingActionMode(callback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void recreate() {
        super.recreate();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void setTheme(int i16) {
        if (this.isBeforeOnCreate) {
            return;
        }
        super.setTheme(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.HostNativeActivityDelegator
    public void superOnGlobalLayout() {
        super.onGlobalLayout();
    }

    @Override // com.tencent.shadow.core.runtime.container.HostNativeActivityDelegator
    public void superOnInputQueueCreated(InputQueue inputQueue) {
        super.onInputQueueCreated(inputQueue);
    }

    @Override // com.tencent.shadow.core.runtime.container.HostNativeActivityDelegator
    public void superOnInputQueueDestroyed(InputQueue inputQueue) {
        super.onInputQueueDestroyed(inputQueue);
    }

    @Override // com.tencent.shadow.core.runtime.container.HostNativeActivityDelegator
    public void superSurfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        super.surfaceChanged(surfaceHolder, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.HostNativeActivityDelegator
    public void superSurfaceCreated(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
    }

    @Override // com.tencent.shadow.core.runtime.container.HostNativeActivityDelegator
    public void superSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        super.surfaceDestroyed(surfaceHolder);
    }

    @Override // com.tencent.shadow.core.runtime.container.HostNativeActivityDelegator
    public void superSurfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        super.surfaceRedrawNeeded(surfaceHolder);
    }

    @Override // android.app.NativeActivity, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.surfaceChanged(surfaceHolder, i16, i17, i18);
        } else {
            super.surfaceChanged(surfaceHolder, i16, i17, i18);
        }
    }

    @Override // android.app.NativeActivity, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.surfaceCreated(surfaceHolder);
        } else {
            super.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.app.NativeActivity, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.surfaceDestroyed(surfaceHolder);
        } else {
            super.surfaceDestroyed(surfaceHolder);
        }
    }

    @Override // android.app.NativeActivity, android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.surfaceRedrawNeeded(surfaceHolder);
        } else {
            super.surfaceRedrawNeeded(surfaceHolder);
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindIsolatedService(Intent intent, Context.BindServiceFlags bindServiceFlags, String str, Executor executor, ServiceConnection serviceConnection) {
        return super._superBindIsolatedService(intent, bindServiceFlags, str, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindService(Intent intent, Context.BindServiceFlags bindServiceFlags, Executor executor, ServiceConnection serviceConnection) {
        return super._superBindService(intent, bindServiceFlags, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindServiceAsUser(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags, UserHandle userHandle) {
        return super._superBindServiceAsUser(intent, serviceConnection, bindServiceFlags, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ int _superCheckUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18) {
        return super._superCheckUriPermission(uri, str, str2, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Context _superCreateWindowContext(Display display, int i16, Bundle bundle) {
        return super._superCreateWindowContext(display, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superEnforceUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18, String str3) {
        super._superEnforceUriPermission(uri, str, str2, i16, i17, i18, str3);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superEnterPictureInPictureMode(PictureInPictureParams pictureInPictureParams) {
        return super._superEnterPictureInPictureMode(pictureInPictureParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnCreate(Bundle bundle) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.onPreSuperOnCreate();
        }
        super._superOnCreate(bundle);
        HostNativeActivityDelegate hostNativeActivityDelegate2 = this.hostActivityDelegate;
        if (hostNativeActivityDelegate2 != null) {
            hostNativeActivityDelegate2.onPostSuperOnCreate();
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Dialog _superOnCreateDialog(int i16, Bundle bundle) {
        return super._superOnCreateDialog(i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ View _superOnCreateView(String str, Context context, AttributeSet attributeSet) {
        return super._superOnCreateView(str, context, attributeSet);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnMultiWindowModeChanged(boolean z16, Configuration configuration) {
        super._superOnMultiWindowModeChanged(z16, configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPictureInPictureModeChanged(boolean z16, Configuration configuration) {
        super._superOnPictureInPictureModeChanged(z16, configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super._superOnPostCreate(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnPrepareDialog(int i16, Dialog dialog, Bundle bundle) {
        super._superOnPrepareDialog(i16, dialog, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super._superOnRestoreInstanceState(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOnSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super._superOnSaveInstanceState(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superOnSearchRequested(SearchEvent searchEvent) {
        return super._superOnSearchRequested(searchEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ActionMode _superOnWindowStartingActionMode(ActionMode.Callback callback, int i16) {
        return super._superOnWindowStartingActionMode(callback, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ SQLiteDatabase _superOpenOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return super._superOpenOrCreateDatabase(str, i16, cursorFactory, databaseErrorHandler);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOverrideActivityTransition(int i16, int i17, int i18, int i19) {
        super._superOverrideActivityTransition(i16, i17, i18, i19);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superOverridePendingTransition(int i16, int i17, int i18) {
        super._superOverridePendingTransition(i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i16) {
        return super._superRegisterReceiver(broadcastReceiver, intentFilter, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superRevokeUriPermission(String str, Uri uri, int i16) {
        super._superRevokeUriPermission(str, uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendBroadcast(Intent intent, String str) {
        super._superSendBroadcast(intent, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendBroadcastAsUser(Intent intent, UserHandle userHandle, String str) {
        super._superSendBroadcastAsUser(intent, userHandle, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendOrderedBroadcast(Intent intent, String str) {
        super._superSendOrderedBroadcast(intent, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendStickyBroadcast(Intent intent, Bundle bundle) {
        super._superSendStickyBroadcast(intent, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetContentView(View view) {
        super._superSetContentView(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetResult(int i16, Intent intent) {
        super._superSetResult(i16, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetTheme(Resources.Theme theme) {
        super._superSetTheme(theme);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetTitle(CharSequence charSequence) {
        super._superSetTitle(charSequence);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetWallpaper(InputStream inputStream) throws IOException {
        super._superSetWallpaper(inputStream);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superShowDialog(int i16, Bundle bundle) {
        return super._superShowDialog(i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ActionMode _superStartActionMode(ActionMode.Callback callback, int i16) {
        return super._superStartActionMode(callback, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivities(Intent[] intentArr, Bundle bundle) {
        super._superStartActivities(intentArr, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivity(Intent intent, Bundle bundle) {
        super._superStartActivity(intent, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        super._superStartActivityForResult(intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivityFromChild(Activity activity, Intent intent, int i16, Bundle bundle) {
        super._superStartActivityFromChild(activity, intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartActivityFromFragment(Fragment fragment, Intent intent, int i16, Bundle bundle) {
        super._superStartActivityFromFragment(fragment, intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superStartActivityIfNeeded(Intent intent, int i16, Bundle bundle) {
        return super._superStartActivityIfNeeded(intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18, Bundle bundle) throws IntentSender.SendIntentException {
        super._superStartIntentSender(intentSender, intent, i16, i17, i18, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle) throws IntentSender.SendIntentException {
        super._superStartIntentSenderForResult(intentSender, i16, intent, i17, i18, i19, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle) throws IntentSender.SendIntentException {
        super._superStartIntentSenderFromChild(activity, intentSender, i16, intent, i17, i18, i19, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superStartNextMatchingActivity(Intent intent, Bundle bundle) {
        return super._superStartNextMatchingActivity(intent, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.NativeActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        this.isBeforeOnCreate = false;
        this.mHostTheme = null;
        if (isIllegalIntent(bundle)) {
            super.hostActivityDelegate = null;
            this.hostActivityDelegate = null;
            logger.error("illegalIntent savedInstanceState==" + bundle + " getIntent().getExtras()==" + getIntent().getExtras());
        }
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.onCreate(bundle);
            return;
        }
        super.onCreate(null);
        logger.error("onCreate: hostActivityDelegate==null finish activity");
        finish();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/shadow/core/runtime/container/NativePluginContainerActivity", "onCreate", "(Landroid/os/Bundle;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        a.f(obj, "com/tencent/shadow/core/runtime/container/NativePluginContainerActivity", "onCreate", "(Landroid/os/Bundle;)V", "java/lang/System_EXEC_", "exit", "(I)V");
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.LayoutInflater.Factory
    public /* bridge */ /* synthetic */ View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return super.onCreateView(str, context, attributeSet);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onMultiWindowModeChanged(boolean z16, Configuration configuration) {
        super.onMultiWindowModeChanged(z16, configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onPictureInPictureModeChanged(boolean z16, Configuration configuration) {
        super.onPictureInPictureModeChanged(z16, configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.NativeActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        HostNativeActivityDelegate hostNativeActivityDelegate = this.hostActivityDelegate;
        if (hostNativeActivityDelegate != null) {
            hostNativeActivityDelegate.onSaveInstanceState(bundle);
        } else {
            super.onSaveInstanceState(bundle);
        }
        bundle.putString(DelegateProvider.LOADER_VERSION_KEY, "1.1.1");
        bundle.putLong(DelegateProvider.PROCESS_ID_KEY, DelegateProviderHolder.sCustomPid);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean onSearchRequested(SearchEvent searchEvent) {
        return super.onSearchRequested(searchEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i16) {
        return super.onWindowStartingActionMode(callback, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindService(Intent intent, ServiceConnection serviceConnection, int i16) {
        return super._superBindService(intent, serviceConnection, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        return super._superRegisterReceiver(broadcastReceiver, intentFilter, str, handler);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendBroadcast(Intent intent, String str, Bundle bundle) {
        super._superSendBroadcast(intent, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendOrderedBroadcast(Intent intent, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle) {
        super._superSendOrderedBroadcast(intent, str, broadcastReceiver, handler, i16, str2, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSetContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super._superSetContentView(view, layoutParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ boolean _superBindService(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags) {
        return super._superBindService(intent, serviceConnection, bindServiceFlags);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i16) {
        return super._superRegisterReceiver(broadcastReceiver, intentFilter, str, handler, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendOrderedBroadcast(Intent intent, String str, Bundle bundle) {
        super._superSendOrderedBroadcast(intent, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendOrderedBroadcast(Intent intent, String str, Bundle bundle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle2) {
        super._superSendOrderedBroadcast(intent, str, bundle, broadcastReceiver, handler, i16, str2, bundle2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedNativePluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public /* bridge */ /* synthetic */ void _superSendOrderedBroadcast(Intent intent, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str3, Bundle bundle) {
        super._superSendOrderedBroadcast(intent, str, str2, broadcastReceiver, handler, i16, str3, bundle);
    }
}
