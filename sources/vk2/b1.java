package vk2;

import android.view.View;
import org.json.JSONException;
import wk2.b4;
import yc2.u3;

/* loaded from: classes3.dex */
public final class b1 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f383720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b4 f383721b;

    public b1(l1 l1Var, b4 b4Var) {
        this.f383720a = l1Var;
        this.f383721b = b4Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
            this.f383720a.U(((Integer) tag).intValue(), this.f383721b, u3.f434614n);
        }
    }
}
