package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e24.j f19204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f19205f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19206g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z14.f f19207h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(boolean z16, e24.j jVar, q0 q0Var, int i16, z14.f fVar) {
        super(0);
        this.f19203d = z16;
        this.f19204e = jVar;
        this.f19205f = q0Var;
        this.f19206g = i16;
        this.f19207h = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f19203d && !this.f19204e.I0()) {
            q0 q0Var = this.f19205f;
            ArrayList arrayList = q0Var.f19218i;
            int i16 = this.f19206g;
            arrayList.set(i16, this.f19207h);
            ArrayList arrayList2 = q0Var.f19218i;
            h hVar = q0Var.f19215f;
            ((j24.a1) hVar).h(0, arrayList2);
            ((j24.a1) hVar).e(0, i16, 1);
            ((j24.a1) hVar).d();
            q0Var.n();
        }
        return oh5.f0.f319900a;
    }
}
