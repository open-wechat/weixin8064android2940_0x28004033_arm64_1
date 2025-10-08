package h32;

import g32.k3;
import g32.l3;
import g32.q0;
import java.util.List;
import wq4.al2;

/* loaded from: classes2.dex */
public final class b0 extends t52.b {

    /* renamed from: g, reason: collision with root package name */
    public final int f258698g;

    /* renamed from: h, reason: collision with root package name */
    public final al2 f258699h;

    /* renamed from: i, reason: collision with root package name */
    public final w f258700i;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f258702n;

    /* renamed from: m, reason: collision with root package name */
    public final c65.c f258701m = new c65.c();

    /* renamed from: o, reason: collision with root package name */
    public boolean f258703o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f258704p = true;

    public b0(int i16, al2 al2Var) {
        this.f258698g = i16;
        this.f258699h = al2Var;
        this.f258700i = new w(i16);
    }

    public static void l0(b0 b0Var, k3 k3Var, boolean z16, int i16, List list, boolean z17, boolean z18, l3 l3Var, int i17, Object obj) {
        boolean z19 = (i17 & 2) != 0 ? false : z16;
        List list2 = (i17 & 8) != 0 ? null : list;
        boolean z26 = (i17 & 16) != 0 ? false : z17;
        l3 l3Var2 = (i17 & 64) != 0 ? null : l3Var;
        b0Var.getClass();
        new q0(i16, b0Var.f258698g, new y(list2, b0Var, i16, z26, z19, k3Var), l3Var2, b0Var.f258700i.f258832c, false, b0Var.f258699h).j().m(b0Var.f258701m);
    }
}
