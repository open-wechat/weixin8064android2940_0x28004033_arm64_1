package rg2;

import qb2.t9;
import qb2.x9;

/* loaded from: classes9.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.f0 f345736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f345737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f345738f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ug2.f0 f0Var, z1 z1Var, int i16) {
        super(2);
        this.f345736d = f0Var;
        this.f345737e = z1Var;
        this.f345738f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x9 questions = (x9) obj;
        Iterable options = (Iterable) obj2;
        z1 z1Var = this.f345737e;
        ug2.f0 f0Var = this.f345736d;
        kotlin.jvm.internal.o.g(questions, "questions");
        kotlin.jvm.internal.o.g(options, "options");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "onResponseOptionsEntered: ".concat(ph5.n0.e0(options, null, null, null, 0, null, null, 63, null)), null);
        try {
            t9 t9Var = f0Var.f372845f;
            if (t9Var != null) {
                t9Var.b(questions, options);
            }
            f0Var.a(z1Var.f345863a, this.f345738f);
            f0Var.b(z1Var.f345863a, options);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveEntranceFragmentViewCallback", "onResponseOptionsEntered: " + e16, null);
        }
        return oh5.f0.f319900a;
    }
}
