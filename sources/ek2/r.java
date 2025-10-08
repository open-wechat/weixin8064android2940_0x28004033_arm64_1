package ek2;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f221924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar) {
        super(0);
        this.f221924d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderLiveMiniView finderLiveMiniView = new FinderLiveMiniView(context, null, 0, 6, null);
        finderLiveMiniView.setupClickListener(this.f221924d.f221930h);
        return finderLiveMiniView;
    }
}
