package o74;

import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gi1.b f317220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f317221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f317222f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(gi1.b bVar, boolean z16, boolean z17) {
        super(0);
        this.f317220d = bVar;
        this.f317221e = z16;
        this.f317222f = z17;
    }

    @Override // di5.a
    public Object invoke() {
        gi1.b bVar = this.f317220d;
        boolean z16 = this.f317221e;
        boolean z17 = this.f317222f;
        bVar.f394653f = z16;
        bVar.f394654g = z17 && i.f317227e;
        ((vt.b) i.f317223a.c()).Ba(bVar);
        return f0.f319900a;
    }
}
