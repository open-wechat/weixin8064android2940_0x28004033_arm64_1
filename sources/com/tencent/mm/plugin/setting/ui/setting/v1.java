package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f152105d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f152105d.findViewById(R.id.lfg);
    }
}
