package hl2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderThanksButton f263165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(FinderThanksButton finderThanksButton) {
        super(0);
        this.f263165d = finderThanksButton;
    }

    @Override // di5.a
    public Object invoke() {
        return (PAGView) this.f263165d.findViewById(R.id.sfa);
    }
}
