package fe2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import com.tencent.mm.plugin.finder.live.plugin.eu;

/* loaded from: classes3.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f228353d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f228354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        super(0);
        this.f228353d = h0Var;
        this.f228354e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = ((View) this.f228353d.f292782d).findViewById(R.id.f6d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new eu((LinearBubbleAnimateContainer) viewFindViewById, this.f228354e);
    }
}
