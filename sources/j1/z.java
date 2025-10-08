package j1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f275894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f275895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f275896f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.p pVar, y0 y0Var, Object obj) {
        super(0);
        this.f275894d = pVar;
        this.f275895e = y0Var;
        this.f275896f = obj;
    }

    @Override // di5.a
    public Object invoke() {
        y0 y0Var = this.f275895e;
        di5.p pVar = this.f275894d;
        if (pVar != null) {
            y0Var.R(200, e1.f275590a);
            kotlin.jvm.internal.m0.e(pVar, 2);
            pVar.invoke(y0Var, 1);
            y0Var.o(false);
        } else {
            y0Var.getClass();
            if (((ArrayList) y0Var.f275875s).isEmpty()) {
                y0Var.f275869m += y0Var.E.n();
            } else {
                i4 i4Var = y0Var.E;
                int iF = i4Var.f();
                int i16 = i4Var.f275648f;
                int i17 = i4Var.f275649g;
                int[] iArr = i4Var.f275644b;
                Object objK = i16 < i17 ? i4Var.k(iArr, i16) : null;
                Object objE = i4Var.e();
                y0Var.a0(iF, objK, objE);
                y0Var.T(k4.d(iArr, i4Var.f275648f), null);
                y0Var.F();
                i4Var.d();
                y0Var.b0(iF, objK, objE);
            }
        }
        return oh5.f0.f319900a;
    }
}
