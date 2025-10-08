package hu0;

import android.content.Context;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes7.dex */
public final class v extends ug0.g {

    /* renamed from: n */
    public static final oh5.g f265106n = oh5.h.a(a.f264853d);

    /* renamed from: f */
    public final oh5.g f265107f;

    /* renamed from: g */
    public volatile boolean f265108g;

    /* renamed from: h */
    public final oh5.g f265109h;

    /* renamed from: i */
    public final oh5.g f265110i;

    /* renamed from: m */
    public final oh5.g f265111m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f265107f = oh5.h.a(new u(service));
        this.f265109h = oh5.h.a(c.f264869d);
        this.f265110i = oh5.h.a(q.f265055d);
        this.f265111m = oh5.h.a(r.f265063d);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void I3(hu0.v r17, java.util.concurrent.ConcurrentHashMap r18, dm.l r19, kotlinx.coroutines.flow.h2 r20) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.v.I3(hu0.v, java.util.concurrent.ConcurrentHashMap, dm.l, kotlinx.coroutines.flow.h2):void");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSC", "onAccountInit", null);
        c3.Ka().f264950s.observe(this.f372752d, new m(this));
        this.f265108g = true;
        b(1);
        ((rd5.t0) rd5.t0.f344539d).j(new m.c(this), 1000L);
    }

    public final kotlinx.coroutines.flow.m2 J3(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlinx.coroutines.flow.h2 h2VarB = kotlinx.coroutines.flow.q2.b(3, 0, null, 6, null);
        R3(new e(this, mediaId, h2VarB, null));
        return kotlinx.coroutines.flow.l.a(h2VarB);
    }

    public int K3(String mediaId, b runningObj) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(runningObj, "runningObj");
        boolean z16 = runningObj.f264860a.f214948e;
        kotlinx.coroutines.flow.h2 h2Var = runningObj.f264861b;
        if (z16) {
            c3.Ka().getClass();
            CdnLogic.cancelTask(mediaId);
            j1 j1Var = new j1(i1.f264980v, mediaId);
            j1Var.f264995c = 0;
            L3(h2Var, j1Var);
        } else {
            c3.Ka().getClass();
            CdnLogic.cancelTask(mediaId);
            j1 j1Var2 = new j1(i1.f264975q, mediaId);
            j1Var2.f264995c = 0;
            L3(h2Var, j1Var2);
        }
        return 0;
    }

    public final void L3(kotlinx.coroutines.flow.h2 h2Var, j1 j1Var) {
        us4.i.d(P3(), null, new h(h2Var, j1Var, null), 1, null);
    }

    public final ConcurrentLinkedDeque M3() {
        return (ConcurrentLinkedDeque) ((oh5.n) this.f265109h).getValue();
    }

    public final ConcurrentHashMap N3() {
        return (ConcurrentHashMap) ((oh5.n) this.f265110i).getValue();
    }

    public final ConcurrentHashMap O3() {
        return (ConcurrentHashMap) ((oh5.n) this.f265111m).getValue();
    }

    public final LifecycleScope P3() {
        return (LifecycleScope) ((oh5.n) this.f265107f).getValue();
    }

    public final void R3(di5.p pVar) {
        if (!this.f265108g) {
            us4.i.d(P3(), null, new p(this, pVar, null), 1, null);
        } else {
            b(3);
            us4.i.d(P3(), null, pVar, 1, null);
        }
    }

    public final kotlinx.coroutines.flow.m2 S3(dm.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlinx.coroutines.flow.h2 h2VarB = kotlinx.coroutines.flow.q2.b(3, 0, null, 6, null);
        String str = task.field_mediaId;
        if (str == null || str.length() == 0) {
            i1 i1Var = i1.f264971m;
            String str2 = task.field_mediaId;
            if (str2 == null) {
                str2 = "";
            }
            j1 j1Var = new j1(i1Var, str2);
            j1Var.f264996d = task;
            L3(h2VarB, j1Var);
            return h2VarB;
        }
        String log = "startDownloadTask " + task.field_mediaId + ' ' + N3().size();
        kotlin.jvm.internal.o.g(log, "log");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSC", log, null);
        task.f214948e = false;
        R3(new s(this, task, h2VarB, null));
        return kotlinx.coroutines.flow.l.a(h2VarB);
    }

    public final kotlinx.coroutines.flow.m2 T3(dm.l task) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlinx.coroutines.flow.h2 h2VarB = kotlinx.coroutines.flow.q2.b(3, 0, null, 6, null);
        String str = task.field_mediaId;
        if (str == null || str.length() == 0) {
            i1 i1Var = i1.f264976r;
            String str2 = task.field_mediaId;
            if (str2 == null) {
                str2 = "";
            }
            j1 j1Var = new j1(i1Var, str2);
            j1Var.f264996d = task;
            L3(h2VarB, j1Var);
            return kotlinx.coroutines.flow.l.a(h2VarB);
        }
        String log = "startUploadTask " + task.field_mediaId + ' ' + N3().size();
        kotlin.jvm.internal.o.g(log, "log");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSC", log, null);
        task.f214948e = true;
        R3(new t(this, task, h2VarB, null));
        return kotlinx.coroutines.flow.l.a(h2VarB);
    }

    public final boolean b(int i16) {
        if (!(!M3().isEmpty())) {
            return false;
        }
        us4.i.d(P3(), null, new o(this, i16, null), 1, null);
        return true;
    }
}
