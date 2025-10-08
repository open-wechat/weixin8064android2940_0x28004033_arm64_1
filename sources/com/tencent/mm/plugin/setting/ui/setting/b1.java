package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151405d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f151405d.findViewById(R.id.lf4);
    }
}
