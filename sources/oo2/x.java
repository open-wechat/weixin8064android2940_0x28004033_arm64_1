package oo2;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderVideoBackPreview f321230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(0);
        this.f321230d = snsFinderVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f321230d.findViewById(R.id.bej);
    }
}
