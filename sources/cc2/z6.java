package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import dz0.na;
import pp2.qa;
import wq4.zz1;
import y62.ta;

/* loaded from: classes.dex */
public final class z6 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22819h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22820i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22819h = helper.f22533j;
        this.f22820i = "anchorlive.more.sharemoments";
    }

    @Override // dc2.e
    public String g() {
        return this.f22820i;
    }

    @Override // dc2.e
    public boolean l() {
        return md2.k4.f304092a.p(((zd2.v0) this.f209953a.c(zd2.v0.class)).G1);
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        int i16 = this.f22819h;
        String string = p8Var.f22521d.getResources().getString(R.string.dye);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        boolean z16 = true;
        if (((zd2.v0) p8Var.c(zd2.v0.class)).f444180m != null) {
            FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            if (!(finderObject != null && finderObject.getId() == 0)) {
                z16 = false;
            }
        }
        y(menu.j(i16, string, R.raw.bottomsheet_icon_moment, 0, z16));
        boolean zK = k();
        p8 p8Var2 = this.f209953a;
        if (zK) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.f434441n, md2.k4.f304092a.m(p8Var2.f22517b), null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.w4((qa) mVarC2, yc2.r1.f434441n, md2.k4.f304092a.m(p8Var2.f22517b), null, null, null, null, false, 124, null);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22819h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "share2SNS isLandscape:" + p8Var.h(), null);
        if (!p8Var.h() || ((oj.A() && !oj.Q()) || md2.k4.f304092a.B1())) {
            z(p8Var);
        } else {
            e8 e8Var = p8Var.f22525f;
            if (e8Var != null && (d7Var = e8Var.f22200a) != null) {
                ((m8) d7Var).b(new y6(this, p8Var));
            }
        }
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zA1 = k4Var.A1();
        p8 p8Var2 = this.f209953a;
        if (zA1) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, yc2.q1.f434300m, k4Var.m(p8Var2.f22517b), null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.j5((qa) mVarC2, yc2.q1.f434300m, k4Var.m(p8Var2.f22517b), null, null, null, null, false, 124, null);
        }
        bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        qa.w4((qa) mVarC3, yc2.r1.f434455s, null, null, null, null, null, false, 126, null);
    }

    public final void z(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "share2SNSImpl", null);
        MMActivity mMActivity = p8Var.f22521d;
        FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
        if (finderObject != null) {
            p8Var.k(finderObject, ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q);
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 16384);
            finderItemA.setEcSource(((zd2.v0) p8Var.c(zd2.v0.class)).S2);
            finderItemA.setShareScene(md2.k4.f304092a.d1());
            bv4.m mVarC = bv4.n0.c(na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            na.c4((na) mVarC, mMActivity, new sf2.f1(finderItemA), null, 0, 0, 28, null);
            ((zd2.v0) p8Var.c(zd2.v0.class)).E1 = false;
            ta taVar = (ta) p8Var.e(ta.class);
            if (taVar != null) {
                taVar.T3(zz1.kActionType_ShareLive);
            }
        }
    }
}
