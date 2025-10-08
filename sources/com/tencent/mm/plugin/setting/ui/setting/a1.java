package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151372d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f151372d.findViewById(R.id.lf3);
    }
}
