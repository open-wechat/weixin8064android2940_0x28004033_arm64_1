package oo2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderVideoBackPreview f321195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(0);
        this.f321195d = snsFinderVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f321195d.findViewById(R.id.n8d);
    }
}
