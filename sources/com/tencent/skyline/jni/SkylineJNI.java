package com.tencent.skyline.jni;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class SkylineJNI {
    private static SkylineCronetClientInterface cronetClient;
    private static SkylineReporterInterface reporter;
    private static ISkylineExperiment skylineExperiment;

    private SkylineJNI() {
    }

    public static native void disableNewImage();

    public static native void disableNewSVGImage();

    public static native void enableNewImage();

    public static native void enableNewSVGImage();

    public static native void exitFullscreen(int i16, long j16);

    public static String getExperiment(String str, String str2) {
        ISkylineExperiment iSkylineExperiment = skylineExperiment;
        return iSkylineExperiment == null ? str2 : iSkylineExperiment.get(str, str2);
    }

    public static native void getSkylineDebugInfo(HashMap<String, String> map);

    public static void idKeyReport(int i16, int i17, int i18) {
        SkylineReporterInterface skylineReporterInterface = reporter;
        if (skylineReporterInterface != null) {
            skylineReporterInterface.idKeyReport(i16, i17, i18);
        }
    }

    public static void kvStatReport(int i16, String str) {
        SkylineReporterInterface skylineReporterInterface = reporter;
        if (skylineReporterInterface != null) {
            skylineReporterInterface.kvReport(i16, str);
        }
    }

    public static native void notifyCronetResponse(int i16, int i17, int i18, String[] strArr, String[] strArr2, byte[] bArr);

    public static void setCronetClient(SkylineCronetClientInterface skylineCronetClientInterface) {
        cronetClient = skylineCronetClientInterface;
    }

    public static native void setDiskCacheDirPath(String str);

    public static native void setEnableCronet(long j16, boolean z16);

    public static native void setEnableCronet2(long j16, boolean z16, String str, String str2);

    public static native void setEnableReport(boolean z16);

    public static void setReporter(SkylineReporterInterface skylineReporterInterface) {
        reporter = skylineReporterInterface;
    }

    public static void setSkylineExperiment(ISkylineExperiment iSkylineExperiment) {
        skylineExperiment = iSkylineExperiment;
    }

    public static void startCronetHttpTask(int i16, String str, HashMap<String, String> map) {
        SkylineCronetClientInterface skylineCronetClientInterface = cronetClient;
        if (skylineCronetClientInterface != null) {
            skylineCronetClientInterface.StartCronetHttpTask(i16, str, map);
        } else {
            notifyCronetResponse(i16, 0, 0, null, null, null);
        }
    }
}
