package oo2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverNoFadeImageView;

/* loaded from: classes4.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderVideoBackPreview f321197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(0);
        this.f321197d = snsFinderVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        return (SnsCoverNoFadeImageView) this.f321197d.findViewById(R.id.g4r);
    }
}
