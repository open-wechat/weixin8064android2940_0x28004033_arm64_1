package oo2;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFinderImageBackView f321198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321198d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f321198d.findViewById(R.id.bej);
    }
}
