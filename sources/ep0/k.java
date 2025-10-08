package ep0;

import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g0 f222603d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(g0 g0Var) {
        super(0);
        this.f222603d = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(nk.b(this.f222603d.getContext()).x / 2);
    }
}
