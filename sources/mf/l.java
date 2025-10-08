package mf;

/* loaded from: classes12.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f304681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b0 b0Var, int i16) {
        super(0);
        this.f304681d = b0Var;
        this.f304682e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f304682e;
        this.f304681d.onKeyboardHeightChanged(i16 > 0, i16, false);
        return oh5.f0.f319900a;
    }
}
