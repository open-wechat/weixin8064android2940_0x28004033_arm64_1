package y42;

import wq4.kw5;

/* loaded from: classes2.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw5 f429730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(kw5 kw5Var) {
        super(0);
        this.f429730d = kw5Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("Failed to preload POI basic info, id:");
        kw5 kw5Var = this.f429730d;
        sb6.append(kw5Var.getString(5));
        sb6.append(" name:");
        sb6.append(kw5Var.getString(3));
        com.tencent.mm.sdk.platformtools.m2.e("PoiPreloadAndJumpHandler", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
