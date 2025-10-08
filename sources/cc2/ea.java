package cc2;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import dz0.na;
import pp2.qa;

/* loaded from: classes.dex */
public final class ea extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22223h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22224i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22223h = helper.f22535k;
        this.f22224i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22224i;
    }

    @Override // dc2.e
    public boolean l() {
        return s44.r1.f() && ((zd2.v0) this.f209953a.c(zd2.v0.class)).P3 != null;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        int i16 = this.f22223h;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dyf);
        int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35336g);
        boolean z16 = true;
        if (((zd2.v0) p8Var.c(zd2.v0.class)).f444180m != null) {
            FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            if (!(finderObject != null && finderObject.getId() == 0)) {
                z16 = false;
            }
        }
        menu.j(i16, string, R.raw.state_icon_main, color, z16);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.f434443o, md2.k4.f304092a.m(this.f209953a.f22517b), null, null, null, null, false, 124, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22223h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "share2Status isLandscape:" + p8Var.h(), null);
        if (!p8Var.h() || (oj.A() && !oj.Q())) {
            z(p8Var);
        } else {
            e8 e8Var = p8Var.f22525f;
            if (e8Var != null && (d7Var = e8Var.f22200a) != null) {
                ((m8) d7Var).b(new da(this, p8Var));
            }
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.f434302n, md2.k4.f304092a.m(this.f209953a.f22517b), null, null, null, null, false, 124, null);
    }

    public final void z(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
        if (finderObject != null) {
            p8Var.k(finderObject, ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q);
            ux1.i iVar = ux1.o.f376758a;
            String username = ((zd2.v0) p8Var.c(zd2.v0.class)).f444185n;
            if (username == null && (username = finderObject.getUsername()) == null) {
                username = "";
            }
            ux1.o.f376763f = username;
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 16384);
            finderItemA.setEcSource(((zd2.v0) p8Var.c(zd2.v0.class)).S2);
            finderItemA.setShareScene(md2.k4.f304092a.d1());
            bv4.m mVarC = bv4.n0.c(na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            sf2.f1 f1Var = new sf2.f1(finderItemA);
            Bundle bundle = new Bundle();
            bundle.putString("FINDER_LIVE_SHARE_KEY_STATUS_VERIFY", ((zd2.v0) p8Var.c(zd2.v0.class)).P3);
            MMActivity context = p8Var.f22521d;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.assist.r7.f97042a.H(context, f1Var, bundle, 2);
        }
    }
}
