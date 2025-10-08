package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151475d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f151475d.findViewById(R.id.mkz);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        return (ImageView) viewFindViewById;
    }
}
