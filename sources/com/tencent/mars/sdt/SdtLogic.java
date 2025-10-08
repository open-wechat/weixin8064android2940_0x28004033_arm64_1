package com.tencent.mars.sdt;

import com.tencent.mars.Mars;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class SdtLogic {
    private static final String TAG = "mars.SdtLogic";
    private static ICallBack callBack;

    public interface ICallBack {
    }

    static {
        ArrayList<String> loadLibraries;
        try {
            loadLibraries = getLoadLibraries();
        } catch (UnsatisfiedLinkError unused) {
            Mars.loadCppSharedLibrary();
            loadLibraries = null;
        }
        Mars.checkLoadedModules(loadLibraries, TAG);
        callBack = null;
    }

    private static native ArrayList<String> getLoadLibraries();

    private static void reportSignalDetectResults(String str) {
    }

    public static void setCallBack(ICallBack iCallBack) {
        callBack = iCallBack;
    }

    public static native void setHttpNetcheckCGI(String str);
}
