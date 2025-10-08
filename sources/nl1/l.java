package nl1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import dv0.j2;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import pj0.r;
import pj0.t;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a */
    public final ConcurrentHashMap f312670a = new ConcurrentHashMap();

    /* renamed from: b */
    public final t f312671b;

    /* renamed from: c */
    public final q3 f312672c;

    public l() {
        t tVar = new t("BypSyncExecutor");
        tVar.e();
        this.f312671b = tVar;
        ee5.b bVar = j2.f216354e;
        this.f312672c = new q3(j2.f216354e, new i(this));
    }

    public static /* synthetic */ void b(l lVar, List list, g gVar, boolean z16, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        lVar.a(list, gVar, z16, i16);
    }

    public final void a(List selector, g source, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(selector, "selector");
        kotlin.jvm.internal.o.g(source, "source");
        try {
            m2.j("Byp.BypSyncCore", "[doSync] selector=" + selector + " source=" + source + " isContinue=" + z16 + " retryCount=" + i16, null);
        } catch (Throwable th6) {
            m2.n("Byp.BypSyncCore", th6, "doSync err", new Object[0]);
        }
        if (i16 >= 3) {
            m2.e("Byp.BypSyncCore", "[doSync] over limit retry count[" + i16 + "] limit=3", null);
            g0.INSTANCE.B(1465L, 130L, 1L);
            return;
        }
        r rVar = new r(new k(selector, source, this, i16), null, 2, null);
        t tVar = this.f312671b;
        if (!z16) {
            tVar.b(rVar);
            return;
        }
        tVar.getClass();
        m2.j("Loader.SingleTaskExecutor", "[postTask] name=" + tVar.f327765a + " isRunningTask=" + tVar.f327768d + " task=" + rVar, null);
        rVar.f327763h = tVar.f327770f;
        tVar.f327767c.addFirst(rVar);
        tVar.c();
    }
}
