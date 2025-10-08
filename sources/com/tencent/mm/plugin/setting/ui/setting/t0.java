package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f152022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        super(0);
        this.f152022d = colorfulChatroomQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f152022d.findViewById(R.id.lfj);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        return textView;
    }
}
