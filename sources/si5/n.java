package si5;

import ti5.v0;

/* loaded from: classes14.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f356719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f356720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v0 v0Var, boolean z16) {
        super(0);
        this.f356719d = v0Var;
        this.f356720e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        return new k(this.f356719d, this.f356720e);
    }
}
