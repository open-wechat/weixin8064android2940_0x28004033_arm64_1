package r54;

import android.view.View;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f342561d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a0 a0Var) {
        super(0);
        this.f342561d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f342561d;
        View view = a0Var.D1;
        return Integer.valueOf(view != null ? view.getHeight() : s65.x.a(a0Var.s(), 40.0f));
    }
}
