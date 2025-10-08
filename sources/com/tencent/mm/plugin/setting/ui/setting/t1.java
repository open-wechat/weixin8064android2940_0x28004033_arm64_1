package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Color;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        super(1);
        this.f152023d = colorfulSelfQRCodeUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h it = (h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = ColorfulSelfQRCodeUI.D;
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f152023d;
        colorfulSelfQRCodeUI.getClass();
        int iOrdinal = it.ordinal();
        oh5.g gVar = colorfulSelfQRCodeUI.f150758p;
        if (iOrdinal == 0) {
            colorfulSelfQRCodeUI.setActionbarColor(0);
            ((TextView) ((oh5.n) gVar).getValue()).setTextColor(colorfulSelfQRCodeUI.getContext().getResources().getColorStateList(R.color.ab3));
            colorfulSelfQRCodeUI.O6().setTextColor(colorfulSelfQRCodeUI.getContext().getResources().getColorStateList(R.color.ab3));
            colorfulSelfQRCodeUI.P6().setTextColor(colorfulSelfQRCodeUI.getContext().getResources().getColorStateList(R.color.ab3));
            colorfulSelfQRCodeUI.findViewById(R.id.lf5).setBackgroundColor(Color.parseColor("#1AFFFFFF"));
            colorfulSelfQRCodeUI.findViewById(R.id.lf6).setBackgroundColor(Color.parseColor("#1AFFFFFF"));
        } else if (iOrdinal == 1) {
            colorfulSelfQRCodeUI.setActionbarColor(-1);
            ((TextView) ((oh5.n) gVar).getValue()).setTextColor(colorfulSelfQRCodeUI.getContext().getResources().getColorStateList(R.color.vr));
            colorfulSelfQRCodeUI.O6().setTextColor(colorfulSelfQRCodeUI.getContext().getResources().getColorStateList(R.color.vr));
            colorfulSelfQRCodeUI.P6().setTextColor(colorfulSelfQRCodeUI.getContext().getResources().getColorStateList(R.color.vr));
            colorfulSelfQRCodeUI.findViewById(R.id.lf5).setBackgroundColor(colorfulSelfQRCodeUI.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
            colorfulSelfQRCodeUI.findViewById(R.id.lf6).setBackgroundColor(colorfulSelfQRCodeUI.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        }
        return oh5.f0.f319900a;
    }
}
