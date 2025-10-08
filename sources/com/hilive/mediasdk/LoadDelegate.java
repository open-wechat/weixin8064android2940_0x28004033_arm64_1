package com.hilive.mediasdk;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class LoadDelegate {
    private static final String TAG = "[hilive][java]";
    private static ILoadLibrary sInstance = new ILoadLibrary() { // from class: com.hilive.mediasdk.LoadDelegate.1
        private byte _hellAccFlag_;

        private boolean loadSo(String str) {
            for (int i16 = 0; i16 < 3; i16++) {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "com/hilive/mediasdk/LoadDelegate$1", "loadSo", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList.get(0));
                    a.f(obj, "com/hilive/mediasdk/LoadDelegate$1", "loadSo", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    LogDelegate.i(LoadDelegate.TAG, "loadSo " + str + " success!", new Object[0]);
                    return true;
                } catch (NullPointerException e16) {
                    LogDelegate.e(LoadDelegate.TAG, "loadSo " + str + " failed NullPointerException " + (e16.getMessage() == null ? "null" : e16.getMessage()), new Object[0]);
                } catch (SecurityException e17) {
                    LogDelegate.e(LoadDelegate.TAG, "loadSo " + str + " failed SecurityException " + (e17.getMessage() == null ? "null" : e17.getMessage()), new Object[0]);
                } catch (UnsatisfiedLinkError e18) {
                    LogDelegate.e(LoadDelegate.TAG, "loadSo " + str + " failed UnsatisfiedLinkError " + (e18.getMessage() == null ? "null" : e18.getMessage()), new Object[0]);
                } catch (Throwable th6) {
                    LogDelegate.printStackTrace(LoadDelegate.TAG, th6, "loadSo", new Object[0]);
                }
            }
            return false;
        }

        @Override // com.hilive.mediasdk.LoadDelegate.ILoadLibrary
        public void loadLibrary(String str, ClassLoader classLoader) {
        }

        @Override // com.hilive.mediasdk.LoadDelegate.ILoadLibrary
        public void loadLibrary(String str) {
            loadSo(str);
        }
    };
    private static boolean sLibraryLoaded;

    public interface ILoadLibrary {
        void loadLibrary(String str);

        void loadLibrary(String str, ClassLoader classLoader);
    }

    public static void loadLibraries() {
        if (sLibraryLoaded) {
            return;
        }
        sInstance.loadLibrary("c++_shared");
        sInstance.loadLibrary("wxVcodec1");
        sInstance.loadLibrary("xffmpeg");
        sInstance.loadLibrary("mmmediasdk");
    }

    public static void loadLibrary(String str) {
        sInstance.loadLibrary(str);
    }

    public static void setInstance(ILoadLibrary iLoadLibrary) {
        if (iLoadLibrary != null) {
            sInstance = iLoadLibrary;
        }
    }

    public static void loadLibrary(String str, ClassLoader classLoader) {
        sInstance.loadLibrary(str, classLoader);
    }
}
