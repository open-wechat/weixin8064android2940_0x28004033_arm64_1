package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151516d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151516d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f151516d.findViewById(R.id.ml0);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        return (ImageView) viewFindViewById;
    }
}
