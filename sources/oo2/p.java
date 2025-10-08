package oo2;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderImageBackView f321216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321216d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f321216d.findViewById(R.id.hpu);
    }
}
