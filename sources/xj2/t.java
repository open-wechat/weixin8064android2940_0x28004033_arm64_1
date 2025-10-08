package xj2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f424233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f424234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        super(0);
        this.f424233d = yVar;
        this.f424234e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f424233d;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(yVar.f424185b);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424234e;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.ayb, (ViewGroup) k0Var, false);
        k0Var.addView(viewInflate);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        bk2.n1 n1Var = new bk2.n1((ViewGroup) viewInflate, k0Var);
        yVar.f424260o = n1Var;
        return n1Var;
    }
}
