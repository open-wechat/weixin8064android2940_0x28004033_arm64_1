package oo2;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderVideoBackPreview f321199d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(0);
        this.f321199d = snsFinderVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f321199d.findViewById(R.id.hpu);
    }
}
