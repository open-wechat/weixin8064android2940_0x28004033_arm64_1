package fd2;

import oh5.f0;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f227900d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f227901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, di5.a aVar) {
        super(0);
        this.f227900d = uVar;
        this.f227901e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f227900d.f227904d.getWindow().getDecorView().post(new q(this.f227901e));
        return f0.f319900a;
    }
}
