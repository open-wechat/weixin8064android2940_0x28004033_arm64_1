package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes.dex */
public final class ke extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(boolean z16, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        af0.c.b("MicroMsg.LuckyMoneyNewReceiveUIC", "[doTextStyle] hasEnvelope :" + z16 + ' ', new Object[0]);
        if (z16) {
            com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
            com.tencent.mm.ui.oj.o0(textView2 != null ? textView2.getPaint() : null, 0.8f);
            com.tencent.mm.ui.oj.o0(textView3 != null ? textView3.getPaint() : null, 0.8f);
            int color = Color.parseColor("#FA755411");
            if (textView != null) {
                textView.setShadowLayer(12.0f, 0.0f, 0.0f, color);
            }
            if (textView2 != null) {
                textView2.setShadowLayer(12.0f, 0.0f, 0.0f, color);
            }
            if (textView3 != null) {
                textView3.setShadowLayer(12.0f, 0.0f, 0.0f, color);
            }
            if (textView != null) {
                textView.setTextColor(getResources().getColor(R.color.ail));
            }
            if (textView2 != null) {
                textView2.setTextColor(getResources().getColor(R.color.ail));
            }
            if (textView3 != null) {
                textView3.setTextColor(getResources().getColor(R.color.aik));
            }
            if (textView4 != null) {
                textView4.setTextColor(getResources().getColor(R.color.ail));
            }
            if (textView4 != null) {
                textView4.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(R.drawable.d2e), (Drawable) null);
            }
        }
    }
}
