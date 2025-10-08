package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.l5;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427329d;

    /* renamed from: e */
    public final /* synthetic */ l5 f427330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b2 b2Var, l5 l5Var) {
        super(0);
        this.f427329d = b2Var;
        this.f427330e = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427329d;
        kotlinx.coroutines.l.d(b2Var.getMainScope(), null, null, new c(b2Var, this.f427330e, null), 3, null);
        return oh5.f0.f319900a;
    }
}
