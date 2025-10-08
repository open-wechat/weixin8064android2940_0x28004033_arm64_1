package vk2;

import android.view.View;
import org.json.JSONException;
import wk2.b4;
import yc2.u3;

/* loaded from: classes3.dex */
public final class x extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f383917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b4 f383918b;

    public x(l1 l1Var, b4 b4Var) {
        this.f383917a = l1Var;
        this.f383918b = b4Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            b4 b4Var = this.f383918b;
            this.f383917a.U(b4Var.getAdapterPosition(), b4Var, u3.f434612l1);
        }
    }
}
