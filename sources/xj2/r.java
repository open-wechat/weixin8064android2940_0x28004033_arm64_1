package xj2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f424218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f424219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(y yVar, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        super(0);
        this.f424218d = yVar;
        this.f424219e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f424219e;
        View viewGenRootViewByStub = k0Var.genRootViewByStub(R.id.ly_, k0Var);
        kotlin.jvm.internal.o.e(viewGenRootViewByStub, "null cannot be cast to non-null type android.view.ViewGroup");
        bk2.i iVar = new bk2.i((ViewGroup) viewGenRootViewByStub, k0Var);
        this.f424218d.f424259n = iVar;
        return iVar;
    }
}
