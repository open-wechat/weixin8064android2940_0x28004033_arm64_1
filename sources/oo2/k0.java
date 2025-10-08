package oo2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeImageView;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderVideoBackPreview f321207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(0);
        this.f321207d = snsFinderVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        return (SnsCoverFadeImageView) this.f321207d.findViewById(R.id.g4s);
    }
}
