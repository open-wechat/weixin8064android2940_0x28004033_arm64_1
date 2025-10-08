package vk2;

import md2.k4;
import sf2.j5;
import uk2.b2;

/* loaded from: classes3.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f383792e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f383793f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(l1 l1Var, j11.w0 w0Var, j5 j5Var) {
        super(2);
        this.f383791d = l1Var;
        this.f383792e = w0Var;
        this.f383793f = j5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        k4 k4Var = k4.f304092a;
        l1 l1Var = this.f383791d;
        k4Var.g3(l1Var.f383824h, false);
        b2 b2Var = b2.f373613a;
        j11.w0 w0Var = this.f383792e;
        b2Var.k(w0Var);
        di5.p pVar = l1Var.f383837x;
        if (pVar != null) {
            pVar.invoke(1, w0Var);
        }
        di5.l lVar = l1Var.A;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(((qd2.m0) this.f383793f).f335607w));
        }
        return oh5.f0.f319900a;
    }
}
