package a10;

import android.content.Context;
import io.flutter.plugin.report.FlutterAnrReport;
import io.flutter.plugin.report.FlutterSlowRunnerReport;

@cv4.b
/* loaded from: classes11.dex */
public class x0 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        bd0.r rVar = bd0.r.f14420a;
        bd0.r.f14421b = new qq2.m();
        FlutterAnrReport.setCallback(new yq2.a());
        FlutterSlowRunnerReport.setCallback(new yq2.c());
    }
}
