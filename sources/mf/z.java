package mf;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f304719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, int i16) {
        super(0);
        this.f304719d = b0Var;
        this.f304720e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f304719d.onKeyboardHeightChanged(true, this.f304720e, false);
        return oh5.f0.f319900a;
    }
}
