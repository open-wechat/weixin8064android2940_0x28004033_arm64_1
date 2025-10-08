package hl2;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderThanksButton f263170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(FinderThanksButton finderThanksButton) {
        super(0);
        this.f263170d = finderThanksButton;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f263170d.findViewById(R.id.u0j);
    }
}
