package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.lj0;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f228298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f228299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        super(0);
        this.f228298d = h0Var;
        this.f228299e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = ((View) this.f228298d.f292782d).findViewById(R.id.frg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new lj0((ViewGroup) viewFindViewById, this.f228299e);
    }
}
