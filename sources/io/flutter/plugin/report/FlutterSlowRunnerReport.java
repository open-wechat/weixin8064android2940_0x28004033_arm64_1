package io.flutter.plugin.report;

/* loaded from: classes11.dex */
public class FlutterSlowRunnerReport {
    private static ReportCallback callback;

    public interface ReportCallback {
        void onReport(String str, String[] strArr, long j16, String str2);
    }

    private static void report(String str, String[] strArr, long j16, String str2) {
        ReportCallback reportCallback = callback;
        if (reportCallback != null) {
            reportCallback.onReport(str, strArr, j16, str2);
        }
    }

    public static void setCallback(ReportCallback reportCallback) {
        callback = reportCallback;
    }
}
