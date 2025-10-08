package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151553d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(0);
        this.f151553d = colorfulSelfQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f151553d.findViewById(R.id.ml1);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        return (ImageView) viewFindViewById;
    }
}
