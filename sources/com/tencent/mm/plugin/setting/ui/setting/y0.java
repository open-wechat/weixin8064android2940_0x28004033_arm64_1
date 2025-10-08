package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f152206d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f152206d.findViewById(R.id.lez);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        return textView;
    }
}
