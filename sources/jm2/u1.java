package jm2;

import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class u1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v1 f281195a;

    /* renamed from: b */
    public final /* synthetic */ n1 f281196b;

    public u1(v1 v1Var, n1 n1Var) {
        this.f281195a = v1Var;
        this.f281196b = n1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object obj2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("Finder.LikeActionTask", "LikeActionTask callback " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c, null);
        v1 v1Var = this.f281195a;
        int iA = q1.a(v1Var.f281213g);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        h1 h1Var = v1Var.f281175a;
        n1 n1Var = this.f281196b;
        if (i16 != 0 || fVar.f66521b != 0) {
            obj2 = null;
            if (i16 == 4) {
                ah0.v.V(new t1(v1Var, iA));
                n1Var.a(pj0.u.f327775g, false);
            } else {
                n1Var.a(pj0.u.f327775g, true);
            }
            if (h1Var != null) {
                int i17 = fVar.f66520a;
                int i18 = fVar.f66521b;
                String str = fVar.f66522c;
                if (str == null) {
                    str = "";
                }
                h1Var.b(i17, i18, str);
                return f0Var;
            }
            return obj2;
        }
        ld0 ld0Var = v1Var.f281212f;
        int likeCount = ld0Var.getLikeCount();
        boolean z16 = ld0Var.getLikeFlag() == 1;
        w1 w1Var = v1Var.f281213g;
        kotlin.jvm.internal.o.g(w1Var, "<this>");
        w1 w1Var2 = w1.f281224d;
        if (!(w1Var == w1Var2 || w1Var == w1.f281229i) || z16) {
            if ((w1Var == w1.f281225e || w1Var == w1.f281230m) && z16) {
                ld0Var.D0().setLikeCount(ld0Var.getLikeCount() - 1);
            }
        } else {
            ld0Var.D0().setLikeCount(ld0Var.getLikeCount() + 1);
        }
        if (w1Var == w1.f281227g) {
            ah0.v.V(new r1(v1Var));
        } else if (w1Var == w1.f281228h) {
            ah0.v.V(new s1(v1Var));
        } else {
            if (w1Var == w1Var2 || w1Var == w1.f281229i) {
                ld0Var.D0().setLikeFlag(1);
            } else {
                if ((w1Var == w1.f281225e || w1Var == w1.f281230m) || w1Var == w1.f281226f) {
                    ld0Var.D0().setLikeFlag(0);
                }
            }
        }
        if (v1Var.f281216j && v1Var.f281214h == 1) {
            if (w1Var == w1Var2) {
                ld0Var.u1(ld0Var.I0() | 1);
            } else {
                ld0Var.u1(ld0Var.I0() & (-2));
            }
        }
        obj2 = null;
        m2.j("Finder.LikeCommentAction", "CgiFinderLikeFeed end likeFlag: " + ld0Var.getLikeFlag() + " likeCount " + ld0Var.getLikeCount() + ' ' + z16 + ' ' + likeCount, null);
        m1.f281151h.n(v1Var, iA);
        n1Var.a(pj0.u.f327774f, false);
        if (h1Var != null) {
            h1Var.a(ld0Var);
            return f0Var;
        }
        return obj2;
    }
}
