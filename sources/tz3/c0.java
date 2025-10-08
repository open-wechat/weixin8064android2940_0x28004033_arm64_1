package tz3;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class c0 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f368320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f368321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f368322c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f368323d;

    public c0(Context context, e0 e0Var, long j16, String str) {
        this.f368320a = context;
        this.f368321b = e0Var;
        this.f368322c = j16;
        this.f368323d = str;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        SnsMethodCalculate.markStartTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1$accept$1");
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        Context context = this.f368320a;
        co.a.makeText(context, context.getString(R.string.k7b, mt4.c.c(destPath)), 1).show();
        mt4.c.f(destPath, this.f368320a);
        e0 e0Var = this.f368321b;
        SnsMethodCalculate.markStartTimeMs("access$reportExportAsync", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        e0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        ((rd5.t0) rd5.t0.f344539d).h(new b0(e0Var), "SnsVideoExportReport");
        SnsMethodCalculate.markEndTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        SnsMethodCalculate.markEndTimeMs("access$reportExportAsync", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper");
        SnsMethodCalculate.markEndTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1$accept$1");
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        SnsMethodCalculate.markStartTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1$accept$1");
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        Context context = this.f368320a;
        co.a.makeText(context, context.getString(R.string.k7a), 1).show();
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.s("MicroMsg.FlexibleShareHelper", "%d save downloaded video finish %d %s", numValueOf, Long.valueOf(SystemClock.elapsedRealtime() - this.f368322c), this.f368323d);
        SnsMethodCalculate.markEndTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$saveDownloadedVideo$1$accept$1");
    }
}
