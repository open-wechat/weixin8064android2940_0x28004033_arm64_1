package t42;

import android.view.View;
import com.tencent.mm.R;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f360950d;

    /* renamed from: e */
    public final /* synthetic */ f1 f360951e;

    /* renamed from: f */
    public final /* synthetic */ mv0 f360952f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(c75.s0 s0Var, f1 f1Var, mv0 mv0Var) {
        super(0);
        this.f360950d = s0Var;
        this.f360951e = f1Var;
        this.f360952f = mv0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = this.f360950d;
        View viewN = s0Var.n(R.id.ee3);
        if (viewN != null) {
            viewN.post(new g0(this.f360951e, s0Var, this.f360952f));
        }
        return oh5.f0.f319900a;
    }
}
