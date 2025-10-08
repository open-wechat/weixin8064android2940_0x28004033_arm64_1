package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151436d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f151436d.findViewById(R.id.mkx);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        return (LinearLayout) viewFindViewById;
    }
}
