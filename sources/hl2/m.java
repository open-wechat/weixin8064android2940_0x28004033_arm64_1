package hl2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderThanksButton f263172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FinderThanksButton finderThanksButton) {
        super(0);
        this.f263172d = finderThanksButton;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f263172d.findViewById(R.id.o5s);
    }
}
