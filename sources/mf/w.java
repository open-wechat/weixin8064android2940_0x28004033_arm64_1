package mf;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f304712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b0 b0Var, int i16) {
        super(0);
        this.f304712d = b0Var;
        this.f304713e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f304712d.onKeyboardHeightChanged(true, this.f304713e, false);
        return oh5.f0.f319900a;
    }
}
