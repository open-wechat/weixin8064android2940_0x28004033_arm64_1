package xj2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f424224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f424225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        super(0);
        this.f424224d = yVar;
        this.f424225e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424225e;
        View viewFindViewById = k0Var.findViewById(R.id.lyc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        bk2.u0 u0Var = new bk2.u0((ViewGroup) viewFindViewById, k0Var);
        this.f424224d.getClass();
        return u0Var;
    }
}
