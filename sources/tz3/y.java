package tz3;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlinx.coroutines.q2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: f */
    public static final u f368415f = new u(null);

    /* renamed from: g */
    public static final HashMap f368416g = new HashMap();

    /* renamed from: a */
    public w64.p f368417a;

    /* renamed from: b */
    public n04.b f368418b;

    /* renamed from: c */
    public q84 f368419c;

    /* renamed from: d */
    public q2 f368420d;

    /* renamed from: e */
    public CdnLogic.VideoInfo f368421e;

    public static final /* synthetic */ HashMap a() {
        SnsMethodCalculate.markStartTimeMs("access$getFlexibleDownloadMap$cp", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        HashMap map = f368416g;
        SnsMethodCalculate.markEndTimeMs("access$getFlexibleDownloadMap$cp", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        return map;
    }

    public final void b(String str) {
        SnsMethodCalculate.markStartTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        String strD = d();
        StringBuilder sb6 = new StringBuilder("[");
        q84 q84Var = this.f368419c;
        sb6.append(q84Var != null ? q84Var.f408099d : null);
        sb6.append(']');
        sb6.append(str);
        m2.e(strD, sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("logE", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
    }

    public final void c(String str) {
        SnsMethodCalculate.markStartTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        String strD = d();
        StringBuilder sb6 = new StringBuilder("[");
        q84 q84Var = this.f368419c;
        sb6.append(q84Var != null ? q84Var.f408099d : null);
        sb6.append(']');
        sb6.append(str);
        m2.j(strD, sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("logI", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("tag", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        String str = "MicroMsg.FlexibleResourceHelper@" + hashCode();
        SnsMethodCalculate.markEndTimeMs("tag", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        return str;
    }

    public final void e() {
        t64.k kVarA;
        SnsMethodCalculate.markStartTimeMs("triggerDownload", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
        n04.b bVar = this.f368418b;
        if (bVar != null && (kVarA = bVar.a()) != null) {
            kVarA.o();
        }
        c("start download");
        SnsMethodCalculate.markEndTimeMs("triggerDownload", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00e3 A[Catch: Exception -> 0x003e, CancellationException -> 0x0100, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0100, blocks: (B:72:0x0039, B:102:0x00d5, B:104:0x00da, B:106:0x00e3), top: B:117:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(int r18, di5.l r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tz3.y.f(int, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
