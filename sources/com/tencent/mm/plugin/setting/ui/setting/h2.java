package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151623d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f151623d.findViewById(R.id.o_9);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewFindViewById;
    }
}
