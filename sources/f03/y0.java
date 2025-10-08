package f03;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tenpay.android.wechat.MyKeyboardWindow;

/* loaded from: classes10.dex */
public final class y0 extends MyKeyboardWindow {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void a() {
        TextView textView = (TextView) findViewById(getId("tenpay_keyboard_0"));
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView2 = (TextView) findViewById(getId("tenpay_keyboard_1"));
        if (textView2 != null) {
            textView2.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView2.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView3 = (TextView) findViewById(getId("tenpay_keyboard_2"));
        if (textView3 != null) {
            textView3.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView3.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView4 = (TextView) findViewById(getId("tenpay_keyboard_3"));
        if (textView4 != null) {
            textView4.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView4.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView5 = (TextView) findViewById(getId("tenpay_keyboard_4"));
        if (textView5 != null) {
            textView5.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView5.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView6 = (TextView) findViewById(getId("tenpay_keyboard_5"));
        if (textView6 != null) {
            textView6.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView6.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView7 = (TextView) findViewById(getId("tenpay_keyboard_6"));
        if (textView7 != null) {
            textView7.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView7.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView8 = (TextView) findViewById(getId("tenpay_keyboard_7"));
        if (textView8 != null) {
            textView8.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView8.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView9 = (TextView) findViewById(getId("tenpay_keyboard_8"));
        if (textView9 != null) {
            textView9.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView9.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView10 = (TextView) findViewById(getId("tenpay_keyboard_9"));
        if (textView10 != null) {
            textView10.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView10.setBackgroundResource(R.drawable.b5p);
        }
        TextView textView11 = (TextView) findViewById(getId("tenpay_keyboard_x"));
        if (textView11 != null) {
            textView11.setTextColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView11.setBackgroundResource(R.drawable.b5k);
        }
        View viewFindViewById = findViewById(getId("tenpay_keyboard_d"));
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.drawable.b5k);
        }
        View viewFindViewById2 = findViewById(getId("tenpay_keyboard_d_inner"));
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        ((WeImageView) viewFindViewById2).setIconColor(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        findViewById(R.id.root_view).setBackgroundResource(R.color.BW_BG_100);
        findViewById(R.id.divider1).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider2).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider3).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider4).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider5).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider6).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider7).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider8).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider9).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider10).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider11).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        findViewById(R.id.divider12).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
    }
}
