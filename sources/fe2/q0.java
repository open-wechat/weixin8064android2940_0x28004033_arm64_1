package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ma;

/* loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f228283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f228284e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        super(0);
        this.f228283d = h0Var;
        this.f228284e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = ((View) this.f228283d.f292782d).findViewById(R.id.f41117eo0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new ma((ViewGroup) viewFindViewById, this.f228284e);
    }
}
