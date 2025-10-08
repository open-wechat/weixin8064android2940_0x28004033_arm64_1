package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveShadeView;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f228250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f228251f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(l5 l5Var, com.tencent.mm.plugin.finder.live.view.k0 k0Var, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f228249d = l5Var;
        this.f228250e = k0Var;
        this.f228251f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228249d;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f228250e;
        ViewGroup viewGroup = (ViewGroup) l5Var.e(R.id.f_u, k0Var);
        View viewFindViewById = k0Var.findViewById(R.id.f41338fl0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new ka2.w(viewGroup, k0Var, (FinderLiveShadeView) viewFindViewById, (ViewGroup) ((View) this.f228251f.f292782d).findViewById(R.id.f_x));
    }
}
