package h32;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import dz0.w6;
import g32.k3;
import g32.l3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rg0.j1;
import to2.l0;
import wq4.al2;

/* loaded from: classes2.dex */
public final class j0 extends t52.b {

    /* renamed from: g */
    public final int f258785g;

    /* renamed from: h */
    public final al2 f258786h;

    /* renamed from: i */
    public final c0 f258787i;

    /* renamed from: m */
    public final c65.c f258788m = new c65.c();

    /* renamed from: n */
    public final x0 f258789n = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));

    /* renamed from: o */
    public final int f258790o;

    /* renamed from: p */
    public volatile boolean f258791p;

    /* renamed from: q */
    public final l0 f258792q;

    /* renamed from: r */
    public final to2.g0 f258793r;

    /* renamed from: s */
    public volatile boolean f258794s;

    /* renamed from: t */
    public volatile int f258795t;

    /* renamed from: u */
    public final String f258796u;

    public j0(int i16, al2 al2Var, c0 c0Var) {
        this.f258785g = i16;
        this.f258786h = al2Var;
        this.f258787i = c0Var;
        this.f258790o = c0Var != null ? c0Var.f258715h : 0;
        String name = String.valueOf(i16);
        com.tencent.mm.plugin.finder.feed.model.internal.y0 policy = (true && true) ? com.tencent.mm.plugin.finder.feed.model.internal.y0.f102203d : null;
        name = (1 & 2) != 0 ? "" : name;
        kotlin.jvm.internal.o.g(policy, "policy");
        kotlin.jvm.internal.o.g(name, "name");
        new ReentrantLock().newCondition();
        new LinkedList();
        c1 c1VarA = d05.u.f207372a.e(w6.class).a(l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        l0 l0Var = (l0) c1VarA;
        this.f258792q = l0Var;
        this.f258793r = l0Var.A3(i16);
        this.f258796u = "Finder.TimelineFeedFetcher#" + i16;
    }

    public static void l0(j0 j0Var, k3 callback, int i16, l3 l3Var, com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17, List list, l75.a aVar, com.tencent.mm.protobuf.g gVar2, com.tencent.mm.plugin.finder.feed.model.f fVar, int i17, Object obj) {
        int i18 = (i17 & 2) != 0 ? 0 : i16;
        l3 l3Var2 = (i17 & 4) != 0 ? null : l3Var;
        com.tencent.mm.protobuf.g gVarB = (i17 & 8) != 0 ? null : gVar;
        boolean z18 = (i17 & 16) != 0 ? false : z16;
        boolean z19 = (i17 & 32) != 0 ? false : z17;
        l75.a aVar2 = (i17 & 128) != 0 ? null : aVar;
        com.tencent.mm.protobuf.g gVar3 = (i17 & 256) != 0 ? null : gVar2;
        com.tencent.mm.plugin.finder.feed.model.f fVar2 = (i17 & 512) != 0 ? null : fVar;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j(j0Var.f258796u, "[fetch] pullType=" + i18 + " tabType=" + j0Var.f258785g + " isPreloadMore=" + z18 + ", isGetHistory=" + j0Var.f258791p + " tabStateVM=" + j0Var.f258792q.hashCode() + " isAtAppPush=" + j0Var.f258793r.f366228k, null);
        d0 d0Var = new d0(callback);
        if (i18 == 0 || i18 == 1) {
            j0Var.f258791p = false;
        }
        boolean z26 = gVarB == null;
        if (z26) {
            m2.j(j0Var.f258796u, "[innerFetch] use tabType=" + j0Var.f258785g + " GlobalLastBuffer", null);
            Iterator it = j0Var.f258793r.f366230m.iterator();
            while (it.hasNext()) {
            }
            if (i18 == 0) {
                j1.u().d().x(j42.y.c(j0Var.f258785g), null);
            }
            Object objM = j1.u().d().m(j42.y.c(j0Var.f258785g), "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            gVarB = com.tencent.mm.protobuf.g.b(x8.h((String) objM));
        }
        String str = j0Var.f258796u;
        StringBuilder sb6 = new StringBuilder("innerFetch: lastBufferSize=");
        sb6.append(gVarB != null ? Integer.valueOf(gVarB.f181696a.length) : null);
        sb6.append(", lastBuffer=");
        sb6.append(gVarB == null ? "null" : z2.b(gVarB.f181696a));
        sb6.append(" subTabItem=null");
        m2.j(str, sb6.toString(), null);
        kotlinx.coroutines.l.d(j0Var.f258789n, null, null, new i0(j0Var, i18, gVarB, list, z19, aVar2, gVar3, l3Var2, fVar2, z26, d0Var, null), 3, null);
    }
}
