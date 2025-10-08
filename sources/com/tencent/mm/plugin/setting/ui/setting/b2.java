package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151406d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f151406d.findViewById(R.id.lfk);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        return textView;
    }
}
