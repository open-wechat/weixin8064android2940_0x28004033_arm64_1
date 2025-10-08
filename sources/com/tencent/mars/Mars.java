package com.tencent.mars;

import android.content.Context;
import com.tencent.cso.CsoLoader;
import com.tencent.mars.comm.PlatformComm;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.c9;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import eo.d0;
import ga5.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.chromium.net.impl.CronetLibraryLoader;

/* loaded from: classes11.dex */
public class Mars {
    public static final String CerName_Default = "default";
    public static final String CerName_Ilink = "ilink";
    private static final int CertVersion_Mainland = 1;
    private static final int CertVersion_WeChatUS = 2;
    private static final String TAG = "Mars";
    public static final String libAndromeda = "andromeda";
    public static final String libMarsBase = "wechatbase";
    public static final String libMarsMM = "wechatmm";
    public static final String libMarsNetwork = "wechatnetwork";
    public static final String libMarsQuic = "marsquic";
    public static final String libMarsXlog = "wechatxlog";
    private byte _hellAccFlag_;
    private static ArrayList<String[]> libModules = new ArrayList<>();
    private static final k2 appForegroundListener = new k2() { // from class: com.tencent.mars.Mars.1
        @Override // com.tencent.mm.app.l2
        public void onAppBackground(String str) {
            Mars.onForeground(false);
        }

        @Override // com.tencent.mm.app.l2
        public void onAppForeground(String str) {
            Mars.onForeground(true);
        }
    };
    private static volatile boolean hasInitialized = false;

    /* renamed from: com.tencent.mars.Mars$1 */
    public class AnonymousClass1 extends k2 {
        @Override // com.tencent.mm.app.l2
        public void onAppBackground(String str) {
            Mars.onForeground(false);
        }

        @Override // com.tencent.mm.app.l2
        public void onAppForeground(String str) {
            Mars.onForeground(true);
        }
    }

    public static synchronized void checkLoadedModules(ArrayList<String> arrayList, String str) {
        if (arrayList == null) {
            return;
        }
        int i16 = 0;
        String[] strArr = new String[0];
        m2.j(str, "loaded modules: " + Arrays.toString(arrayList.toArray(strArr)), null);
        Arrays.sort(strArr);
        libModules.add(strArr);
        boolean z16 = true;
        for (int i17 = 0; i17 < libModules.size(); i17++) {
            if (!Arrays.equals(libModules.get(i17), libModules.get(0))) {
                z16 = false;
            }
        }
        if (!z16) {
            while (i16 < libModules.size()) {
                int i18 = i16 + 1;
                for (int i19 = i18; i19 < libModules.size() && (!hasInterSection(libModules.get(i16), libModules.get(i19))); i19++) {
                }
                if (!z16) {
                    break;
                } else {
                    i16 = i18;
                }
            }
        }
        if (!z16) {
            throw new IllegalStateException("mars lib module custom made error, pls check your *.so.");
        }
    }

    public static int currentCertVer() {
        String str = d9.f182035a;
        c9 c9Var = a.f236988a;
        return 1;
    }

    private static String getCallStack() {
        StringBuilder sb6 = new StringBuilder();
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            sb6.append(stackTraceElement.toString());
            sb6.append("\n");
        }
        return sb6.toString();
    }

    private static boolean hasInterSection(String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str);
        }
        for (String str2 : strArr2) {
            if (arrayList.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void init(Context context, q3 q3Var) {
        PlatformComm.init(context, q3Var);
        hasInitialized = true;
    }

    private static void initCert() {
        onInit(currentCertVer());
    }

    public static void loadCppSharedLibrary() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("c++_shared");
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mars/Mars", "loadCppSharedLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mars/Mars", "loadCppSharedLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        } catch (Throwable unused) {
        }
    }

    public static void loadDependentLibraries() {
        m2.j(TAG, "load mars from %s", getCallStack());
        d0.o("wechatbase");
        d0.o(CronetLibraryLoader.libraryName());
        d0.o(libAndromeda);
        d0.o("wechatmm");
    }

    public static void loadDependentLibrariesAll() {
        m2.j(TAG, "load mars from %s", getCallStack());
        d0.o("wechatbase");
        d0.o(CronetLibraryLoader.libraryName());
        d0.o(libAndromeda);
        d0.o(libMarsQuic);
        d0.o("wechatmm");
        d0.o("wechatnetwork");
    }

    public static void loadDependentLibrariesForNetwork() {
        m2.j(TAG, "load mars from %s", getCallStack());
        d0.o("wechatbase");
        d0.o(CronetLibraryLoader.libraryName());
        d0.o(libMarsQuic);
        d0.o("wechatmm");
        d0.o("wechatnetwork");
    }

    public static void onCreate(boolean z16) {
        if (!(z16 && hasInitialized) && z16) {
            throw new IllegalStateException("function MarsCore.init must be executed before Mars.onCreate when application firststartup.");
        }
        onCreate();
        appForegroundListener.alive();
    }

    public static void onDestroy() {
        onDestroyImpl();
        appForegroundListener.dead();
    }

    private static void onDestroyImpl() {
        BaseEvent.onDestroy();
    }

    public static void onExceptionCrash() {
        BaseEvent.onExceptionCrash();
    }

    public static void onForeground(boolean z16) {
        BaseEvent.onForeground(z16);
    }

    private static void onInit(int i16) {
        m2.j("MicroMsg.Mars", "packerEncoderVersion %s", Integer.valueOf(i16));
        BaseEvent.onInitConfigBeforeOnCreate(i16);
    }

    public static void onNetworkChange() {
        BaseEvent.onNetworkChange();
    }

    public static void onSingalCrash(int i16) {
        BaseEvent.onSingalCrash(i16);
    }

    public static void onCreate() {
        initCert();
        BaseEvent.onCreate();
    }
}
