package vl3;

import android.view.View;
import android.widget.FrameLayout;
import c75.s0;
import com.tencent.mm.R;
import y00.u0;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f384354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f384355e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f0 f0Var, s0 s0Var) {
        super(0);
        this.f384354d = f0Var;
        this.f384355e = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f384354d.f384323n;
        View viewN = this.f384355e.n(R.id.f42966m63);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        ((nk2.b) u0Var).a((FrameLayout) viewN, false);
        return oh5.f0.f319900a;
    }
}
