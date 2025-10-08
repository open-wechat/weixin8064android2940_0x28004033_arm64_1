package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.ui.MMActivity;
import pp2.qa;

/* loaded from: classes.dex */
public final class n6 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final String f22461h;

    /* renamed from: i, reason: collision with root package name */
    public final int f22462i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22461h = "anchorlive.more.handoff";
        this.f22462i = helper.f22553t;
    }

    @Override // dc2.e
    public String g() {
        return this.f22461h;
    }

    @Override // dc2.e
    public boolean l() {
        return l82.a.f296591a.a();
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        if (l82.a.f296591a.a()) {
            int i16 = this.f22462i;
            String string = p8Var.f22521d.getResources().getString(R.string.dxe);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            q(menu, i16, string, R.raw.icons_outlined_colorful_handoff, 0);
            if (!k()) {
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                yc2.e3[] e3VarArr = yc2.e3.f433845d;
                p0Var.getClass();
                yc2.p0.Ma(p0Var, yc2.q3.f434344J, String.valueOf(1), 0L, null, null, null, null, null, 252, null);
                return;
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.i4 i4Var = yc2.i4.K;
            yc2.e3[] e3VarArr2 = yc2.e3.f433845d;
            qa.L6(qaVar, i4Var, String.valueOf(1), null, 4, null);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22462i;
    }

    @Override // dc2.g
    public void x(p8 p8Var) {
        MMActivity mMActivity;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        p8 p8Var2 = this.f209953a;
        if (p8Var2 == null || (mMActivity = p8Var2.f22521d) == null) {
            return;
        }
        if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(((zd2.x0) p8Var.c(zd2.x0.class)).f444317q)) {
            tw4.u7.g(mMActivity, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_3));
            return;
        }
        HandOff handOffC = l82.a.f296591a.c(p8Var.f22517b);
        if (handOffC != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveHandOffUtil", "openHandOff " + handOffC, null);
            ((mx2.i) bv4.n0.c(mx2.i.class)).F5(handOffC);
        }
        tw4.u7.i(mMActivity, is4.a.r(mMActivity, R.string.dxf), R.raw.icons_outlined_colorful_handoff_success);
        if (p8Var.f22519c == 0) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.e3[] e3VarArr = yc2.e3.f433845d;
            p0Var.getClass();
            yc2.p0.Ma(p0Var, yc2.q3.f434344J, String.valueOf(2), 0L, null, null, null, null, null, 252, null);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.i4 i4Var = yc2.i4.K;
        yc2.e3[] e3VarArr2 = yc2.e3.f433845d;
        qa.L6(qaVar, i4Var, String.valueOf(2), null, 4, null);
    }
}
