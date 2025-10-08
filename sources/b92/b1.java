package b92;

import com.tencent.mm.R;

/* loaded from: classes14.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f13225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, int i16) {
        super(0);
        this.f13225d = c1Var;
        this.f13226e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f13225d;
        c1Var.f13236h.setText(c1Var.f13215a.getResources().getString(R.string.mjt, Integer.valueOf(this.f13226e)));
        return oh5.f0.f319900a;
    }
}
