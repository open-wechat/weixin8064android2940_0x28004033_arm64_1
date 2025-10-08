package xx0;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.y9;
import mx0.i0;
import ox0.c1;
import rd5.t0;
import rd5.u0;

/* loaded from: classes7.dex */
public final class m extends c {

    /* renamed from: h, reason: collision with root package name */
    public r f428188h;

    /* renamed from: i, reason: collision with root package name */
    public yx0.j f428189i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Activity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void i(m mVar) {
        mVar.g(0, "");
    }

    @Override // xx0.c, xx0.s
    public void a() {
        super.a();
    }

    @Override // xx0.s
    public void b() {
        u0 u0Var = t0.f344539d;
        e eVar = new e(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(eVar, 500L, false);
    }

    @Override // xx0.c, xx0.s
    public void c(int i16, int i17, i0 confirmData) {
        kotlin.jvm.internal.o.g(confirmData, "confirmData");
        super.c(i16, i17, confirmData);
        this.f428188h = new h(this, i16);
        ox0.m mVar = this.f428175e;
        c1 c1Var = mVar instanceof c1 ? (c1) mVar : null;
        yx0.j jVar = new yx0.j(this.f428174d, c1Var != null ? (i15.a) ((oh5.n) c1Var.f322841f).getValue() : null);
        jVar.f440201i = confirmData;
        jVar.setOnKeyListener(new j(this));
        jVar.setOnShowListener(k.f428186d);
        j(new l(this));
        jVar.f440202m = this.f428188h;
        jVar.setCanceledOnTouchOutside(false);
        this.f428189i = jVar;
        jVar.show();
    }

    @Override // xx0.c, xx0.s
    public void d() {
        ox0.m mVar = this.f428175e;
        boolean z16 = false;
        if (mVar != null && ((c1) mVar).i()) {
            z16 = true;
        }
        if (z16) {
            j(new d(this));
            yx0.j jVar = this.f428189i;
            if (jVar != null) {
                jVar.dismiss();
            }
        }
    }

    @Override // xx0.c, xx0.s
    public void e() {
        ox0.m mVar = this.f428175e;
        boolean z16 = false;
        if (mVar != null && ((c1) mVar).h()) {
            z16 = true;
        }
        if (z16) {
            super.e();
        }
    }

    @Override // xx0.c, xx0.s
    public void f(ox0.m confirmController) {
        kotlin.jvm.internal.o.g(confirmController, "confirmController");
        super.f(confirmController);
        Activity activity = this.f428174d;
        if (activity instanceof MMActivity) {
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            y9 controller = ((MMActivity) activity).getController();
            Activity activity2 = this.f428174d;
            kotlin.jvm.internal.o.d(activity2);
            controller.H0(gk.a(activity2.getResources().getColor(R.color.aaw), 0));
        }
    }

    public final void j(wy0.b bVar) {
        yx0.j jVar = this.f428189i;
        if (jVar != null) {
            jVar.setOnDismissListener(new f(bVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    @Override // xx0.c, xx0.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void release() {
        /*
            r3 = this;
            r0 = 0
            r3.f428174d = r0
            yx0.j r0 = r3.f428189i
            r1 = 0
            if (r0 == 0) goto L10
            boolean r0 = r0.isShowing()
            r2 = 1
            if (r0 != r2) goto L10
            goto L11
        L10:
            r2 = r1
        L11:
            if (r2 == 0) goto L1a
            yx0.j r0 = r3.f428189i
            if (r0 == 0) goto L1a
            r0.dismissDialog(r1)
        L1a:
            yx0.j r0 = r3.f428189i
            if (r0 == 0) goto L31
            com.tencent.mm.openim.ui.dialog.OpenIMKefuConfirmDialogView r0 = r0.f440200h
            if (r0 == 0) goto L31
            java.lang.Class<lx0.l> r1 = lx0.l.class
            bv4.m r1 = bv4.n0.c(r1)
            lx0.l r1 = (lx0.l) r1
            wx0.l r1 = r1.ya()
            r1.remove(r0)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xx0.m.release():void");
    }
}
