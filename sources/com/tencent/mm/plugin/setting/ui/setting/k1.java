package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151723d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151723d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f151723d.findViewById(R.id.lf7);
    }
}
