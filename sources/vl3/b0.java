package vl3;

import android.view.View;
import android.widget.FrameLayout;
import c75.s0;
import com.tencent.mm.R;
import y00.u0;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f384301d;

    /* renamed from: e */
    public final /* synthetic */ s0 f384302e;

    /* renamed from: f */
    public final /* synthetic */ boolean f384303f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var, s0 s0Var, boolean z16) {
        super(0);
        this.f384301d = f0Var;
        this.f384302e = s0Var;
        this.f384303f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f384301d.f384323n;
        View viewN = this.f384302e.n(R.id.m63);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        ((nk2.b) u0Var).a((FrameLayout) viewN, this.f384303f);
        return oh5.f0.f319900a;
    }
}
