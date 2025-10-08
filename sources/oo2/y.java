package oo2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderVideoBackPreview f321231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(0);
        this.f321231d = snsFinderVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f321231d.findViewById(R.id.a8f);
    }
}
