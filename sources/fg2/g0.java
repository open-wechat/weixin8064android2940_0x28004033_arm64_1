package fg2;

import org.json.JSONException;

/* loaded from: classes9.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f229064e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, f fVar) {
        super(0);
        this.f229063d = i0Var;
        this.f229064e = fVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        i0 i0Var = this.f229063d;
        i0Var.f229089r = false;
        i0Var.L(this.f229064e);
        return oh5.f0.f319900a;
    }
}
