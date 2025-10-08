package oo2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBanner;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderImageBackView f321204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321204d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SnsFinderImageBanner) this.f321204d.findViewById(R.id.n7k);
    }
}
