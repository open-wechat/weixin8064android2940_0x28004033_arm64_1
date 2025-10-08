package ui3;

import wm4.k4;

/* loaded from: classes13.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xi3.b f373090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f373091e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(xi3.b bVar, boolean z16) {
        super(0);
        this.f373090d = bVar;
        this.f373091e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var;
        xi3.b bVar = this.f373090d;
        if (bVar != null && (k4Var = bVar.f424026v) != null) {
            k4Var.C(this.f373091e, 100);
        }
        return oh5.f0.f319900a;
    }
}
