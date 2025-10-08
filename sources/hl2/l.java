package hl2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderThanksButton f263171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderThanksButton finderThanksButton) {
        super(0);
        this.f263171d = finderThanksButton;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f263171d.findViewById(R.id.o5p);
    }
}
