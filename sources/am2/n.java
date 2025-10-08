package am2;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.a40;
import com.tencent.mm.plugin.finder.storage.b40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import dz0.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;

/* loaded from: classes2.dex */
public final class n {

    /* renamed from: f, reason: collision with root package name */
    public static final n f4461f = new n();

    /* renamed from: a, reason: collision with root package name */
    public final pj0.o f4462a = new pj0.o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "uni_action_like_post_quene"));

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f4463b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f4464c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4465d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f4466e;

    public n() {
        try {
            Iterator it = ((ArrayList) ((b40) ((oh5.n) ((w6) n0.c(w6.class)).f217486v).getValue()).x0()).iterator();
            while (it.hasNext()) {
                a40 a40Var = (a40) it.next();
                this.f4465d.put(Long.valueOf(a40Var.field_localId), a40Var);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.MusicUni.FinderLikeActionMgr", th6, "restoreLocalLikeFeed", new Object[0]);
        }
        this.f4463b = new ConcurrentLinkedQueue();
        this.f4464c = new ConcurrentHashMap();
        this.f4465d = new HashMap();
        this.f4466e = new m(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(long r5, fm2.c r7, int r8) {
        /*
            r4 = this;
            java.lang.String r0 = "commentObj"
            kotlin.jvm.internal.o.g(r7, r0)
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L10
            int r5 = r7.getLikeCount()
            return r5
        L10:
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r0 = r7.D0()
            int r0 = r0.getLikeFlag()
            r1 = 1
            if (r0 != r1) goto L1d
            r0 = r1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r2 = r2.j()
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.util.concurrent.ConcurrentHashMap r3 = r4.f4464c
            if (r2 == r1) goto L56
            int r2 = com.tencent.mm.plugin.finder.storage.a20.I
            if (r2 != r1) goto L56
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.Object r5 = r3.get(r5)
            java.util.concurrent.ConcurrentHashMap r5 = (java.util.concurrent.ConcurrentHashMap) r5
            if (r5 == 0) goto L76
            am2.k r6 = new am2.k
            long r2 = r7.y0()
            r6.<init>(r2, r1)
            java.lang.Object r5 = r5.get(r6)
            am2.t r5 = (am2.t) r5
            if (r5 == 0) goto L76
            boolean r5 = r5.f4475e
            goto L77
        L56:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.Object r5 = r3.get(r5)
            java.util.concurrent.ConcurrentHashMap r5 = (java.util.concurrent.ConcurrentHashMap) r5
            if (r5 == 0) goto L76
            am2.k r6 = new am2.k
            long r2 = r7.y0()
            r6.<init>(r2, r8)
            java.lang.Object r5 = r5.get(r6)
            am2.t r5 = (am2.t) r5
            if (r5 == 0) goto L76
            boolean r5 = r5.f4475e
            goto L77
        L76:
            r5 = r0
        L77:
            if (r0 == 0) goto L81
            if (r0 == r5) goto L81
            int r5 = r7.getLikeCount()
            int r5 = r5 - r1
            return r5
        L81:
            if (r0 != 0) goto L8b
            if (r0 == r5) goto L8b
            int r5 = r7.getLikeCount()
            int r5 = r5 + r1
            return r5
        L8b:
            int r5 = r7.getLikeCount()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: am2.n.a(long, fm2.c, int):int");
    }

    public final boolean b(long j16, fm2.c commentObj, int i16) {
        t tVar;
        t tVar2;
        kotlin.jvm.internal.o.g(commentObj, "commentObj");
        if (j16 == 0) {
            return commentObj.D0().getLikeFlag() == 1;
        }
        boolean z16 = commentObj.D0().getLikeFlag() == 1;
        int iIntValue = ((Number) a20.f118939a.j().p()).intValue();
        ConcurrentHashMap concurrentHashMap = this.f4464c;
        if (iIntValue == 1 || a20.I != 1) {
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j16));
            if (concurrentHashMap2 != null && (tVar = (t) concurrentHashMap2.get(new k(commentObj.y0(), i16))) != null) {
                z16 = tVar.f4475e;
            }
        } else {
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap.get(Long.valueOf(j16));
            if (concurrentHashMap3 != null && (tVar2 = (t) concurrentHashMap3.get(new k(commentObj.y0(), 1))) != null) {
                z16 = tVar2.f4475e;
            }
        }
        String str = z.f182616a;
        return z16;
    }

    public final void c(t action) {
        kotlin.jvm.internal.o.g(action, "action");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f4464c.get(Long.valueOf(action.f4477g));
        if (concurrentHashMap != null) {
            k kVar = new k(action.f4474d.y0(), action.f4478h);
            t tVar = (t) concurrentHashMap.get(kVar);
            if (tVar != null) {
                String str = z.f182616a;
                if (action.f4447b >= tVar.f4447b) {
                    concurrentHashMap.remove(kVar);
                }
            }
        }
    }

    public final void d() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f4463b;
        if (concurrentLinkedQueue.size() <= 0) {
            return;
        }
        e eVar = (e) concurrentLinkedQueue.poll();
        eVar.getClass();
        boolean z16 = eVar.f4446a < 2 && kc.a() - eVar.f4447b <= ((long) 1200000);
        m2.j("MicroMsg.MusicUni.FinderLikeActionMgr", "tryNext isValid:" + z16 + " action:" + eVar + " size:" + concurrentLinkedQueue.size(), null);
        if (z16) {
            this.f4462a.b(new q(eVar), new l(this, eVar));
        } else {
            d();
        }
    }
}
