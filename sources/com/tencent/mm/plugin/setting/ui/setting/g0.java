package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes9.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151590d;

    public g0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151590d = colorfulChatroomQRCodeUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        int i16 = ColorfulChatroomQRCodeUI.f150736u;
        ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI = this.f151590d;
        if (colorfulChatroomQRCodeUI.N6().getLineCount() > 1) {
            ViewGroup.LayoutParams layoutParams = colorfulChatroomQRCodeUI.N6().getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(0, 0, 0, (int) (colorfulChatroomQRCodeUI.getResources().getDimensionPixelSize(R.dimen.cz) / is4.a.m(colorfulChatroomQRCodeUI)));
                colorfulChatroomQRCodeUI.N6().setLayoutParams(layoutParams2);
            }
        }
        colorfulChatroomQRCodeUI.O6().getLayoutParams().width = (int) (colorfulChatroomQRCodeUI.O6().getWidth() / is4.a.m(colorfulChatroomQRCodeUI));
        colorfulChatroomQRCodeUI.O6().getLayoutParams().height = (int) (colorfulChatroomQRCodeUI.O6().getHeight() / is4.a.m(colorfulChatroomQRCodeUI));
        colorfulChatroomQRCodeUI.N6().requestLayout();
        colorfulChatroomQRCodeUI.O6().requestLayout();
        if (!nt0.b2.P(colorfulChatroomQRCodeUI.getUserName())) {
            String strP6 = colorfulChatroomQRCodeUI.P6(colorfulChatroomQRCodeUI.N6().a().toString(), "...", "", colorfulChatroomQRCodeUI.N6(), true);
            MMNeat7extView mMNeat7extViewN6 = colorfulChatroomQRCodeUI.N6();
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = colorfulChatroomQRCodeUI.N6().getTextSize();
            ((w90.e) xVar).getClass();
            mMNeat7extViewN6.b(com.tencent.mm.pluginsdk.ui.span.a0.j(colorfulChatroomQRCodeUI, strP6, textSize));
            return;
        }
        String strP62 = colorfulChatroomQRCodeUI.P6(colorfulChatroomQRCodeUI.N6().a().toString(), "...", "@@@@", colorfulChatroomQRCodeUI.N6(), true);
        Drawable drawable = colorfulChatroomQRCodeUI.getResources().getDrawable(R.raw.open_im_main_logo);
        drawable.setBounds(0, 0, colorfulChatroomQRCodeUI.N6().getLineHeight(), colorfulChatroomQRCodeUI.N6().getLineHeight());
        ImageSpan imageSpan = new ImageSpan(drawable);
        SpannableString spannableString = new SpannableString(strP62);
        MMNeat7extView mMNeat7extViewN62 = colorfulChatroomQRCodeUI.N6();
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        float textSize2 = colorfulChatroomQRCodeUI.N6().getTextSize();
        ((w90.e) xVar2).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(colorfulChatroomQRCodeUI, spannableString, textSize2);
        spannableStringJ.setSpan(imageSpan, strP62.length() - 4, strP62.length(), 18);
        mMNeat7extViewN62.b(spannableStringJ);
    }
}
