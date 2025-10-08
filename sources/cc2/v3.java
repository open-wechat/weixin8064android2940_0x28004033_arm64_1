package cc2;

import com.tencent.mm.R;
import org.json.JSONException;
import pp2.qa;

/* loaded from: classes3.dex */
public final class v3 extends dc2.g {

    /* renamed from: h */
    public final int f22697h;

    /* renamed from: i */
    public final int f22698i;

    /* renamed from: j */
    public final int f22699j;

    /* renamed from: k */
    public final int f22700k;

    /* renamed from: l */
    public final int f22701l;

    /* renamed from: m */
    public final int f22702m;

    /* renamed from: n */
    public com.tencent.mm.ui.widget.dialog.i1 f22703n;

    /* renamed from: o */
    public final String f22704o;

    /* renamed from: p */
    public final int f22705p;

    /* renamed from: q */
    public final tw4.t4 f22706q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22697h = 1;
        this.f22698i = 2;
        this.f22699j = 3;
        this.f22700k = 4;
        this.f22701l = 5;
        this.f22702m = 6;
        this.f22704o = "anchorlive.bottom.tools.screenshare";
        this.f22705p = helper.S;
        this.f22706q = new u3(this, helper);
    }

    public static final void A(v3 v3Var) {
        v3Var.getClass();
        lf0.g gVar = new lf0.g();
        yc2.r2[] r2VarArr = yc2.r2.f434482d;
        gVar.s("type", 2);
        yc2.s2[] s2VarArr = yc2.s2.f434500d;
        gVar.s("result", 1);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.H, gVar.toString(), null, 4, null);
    }

    public static final void z(v3 v3Var) {
        v3Var.getClass();
        lf0.g gVar = new lf0.g();
        yc2.r2[] r2VarArr = yc2.r2.f434482d;
        gVar.s("type", 2);
        yc2.s2[] s2VarArr = yc2.s2.f434500d;
        gVar.s("result", 2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.H, gVar.toString(), null, 4, null);
    }

    @Override // dc2.e
    public String g() {
        return this.f22704o;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        if (((zd2.x0) p8Var.c(zd2.x0.class)).N3()) {
            return false;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        return (k4Var.p2(((zd2.x0) p8Var.c(zd2.x0.class)).f444318r) || k4Var.D1(p8Var.f22517b) || k4Var.X1(p8Var.f22517b) || ((zd2.x0) p8Var.c(zd2.x0.class)).R3()) ? false : true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        xc2.e.f422337a.j(this.f22704o, false);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.f434437l1, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        String string = this.f209953a.f22521d.getString(R.string.ec9);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        p(menu, this.f22705p, string, R.raw.icons_outlined_screen_cast);
    }

    @Override // dc2.g
    public int u() {
        return this.f22705p;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0118  */
    @Override // dc2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x(cc2.p8 r16) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.v3.x(cc2.p8):void");
    }
}
