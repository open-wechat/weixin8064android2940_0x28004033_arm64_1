package fw3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import oy1.e;
import rd5.t0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f233933a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static long f233934b = -1;

    public static final /* synthetic */ long a() {
        SnsMethodCalculate.markStartTimeMs("access$getLocalTest$p", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
        long j16 = f233934b;
        SnsMethodCalculate.markEndTimeMs("access$getLocalTest$p", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
        return j16;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("triggerClean", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_post_media_clean_enable, true);
        m2.j("MicroMsg.SnsPostMediaCleanManager", "triggerClean enable:" + zNa, null);
        if (!zNa) {
            SnsMethodCalculate.markEndTimeMs("triggerClean", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
            return;
        }
        m2.j("MicroMsg.SnsPostMediaCleanManager", "triggerClean start", null);
        ((t0) t0.f344539d).g(c.f233932d);
        SnsMethodCalculate.markEndTimeMs("triggerClean", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager");
    }
}
