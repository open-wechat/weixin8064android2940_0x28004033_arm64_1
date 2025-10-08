package oo2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeImageView;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderImageBackView f321220d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321220d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SnsCoverFadeImageView) this.f321220d.findViewById(R.id.ehr);
    }
}
