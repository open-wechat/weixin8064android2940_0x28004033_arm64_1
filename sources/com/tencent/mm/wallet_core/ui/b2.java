package com.tencent.mm.wallet_core.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.mm.ui.widget.dialog.s3;

/* loaded from: classes10.dex */
public abstract class b2 extends s3 {
    public static void b(Context context, View view) {
        if (view == null) {
            m2.e("MicroMsg.WalletProgressDialog", "view is null", null);
            return;
        }
        float fQ = is4.a.q(context);
        if (fQ > 1.4f) {
            fQ = 1.4f;
        }
        float fA = is4.a.a(context, 8.0f);
        TextView textView = (TextView) view.findViewById(R.id.czu);
        float minimumWidth = view.getMinimumWidth();
        TextPaint paint = textView.getPaint();
        float fMeasureText = paint.measureText(textView.getText().toString());
        float f16 = js4.e.f284028g;
        float f17 = 2.0f;
        if (((minimumWidth - fMeasureText) * f16) / 2.0f < fA) {
            int i16 = 6;
            float[] fArr = {1.4f, 1.125f, 1.12f, 1.1f, 1.0f, 0.8f};
            float textSize = textView.getTextSize();
            float f18 = fQ;
            int i17 = 0;
            while (i17 < i16) {
                float f19 = fArr[i17];
                if (f18 >= f19) {
                    paint.setTextSize((textSize / fQ) * f19);
                    float fMeasureText2 = paint.measureText(textView.getText().toString());
                    float f26 = ((minimumWidth - fMeasureText2) * f16) / f17;
                    m2.j("MicroMsg.WalletProgressDialog", "resetTextSize viewPx:" + minimumWidth + " tvPx:" + fMeasureText2 + " fontScale:" + f19 + " distance:" + f26, null);
                    f18 = f19;
                    if (f26 >= fA) {
                        break;
                    }
                }
                i17++;
                i16 = 6;
                f17 = 2.0f;
            }
            textView.setTextSize(0, (textSize / fQ) * f18);
        }
    }

    public static Dialog d(Context context, CharSequence charSequence, boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        return tw4.e1.P(context, context.getString(R.string.tj), charSequence.toString(), false, z16, onCancelListener);
    }

    public static Dialog e(Context context, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        return tw4.e1.P(context, context.getString(R.string.tj), context.getString(R.string.kvq), z17, z16, onCancelListener);
    }

    public static Dialog g(Context context, String str, boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        View viewInflate = View.inflate(context, R.layout.d7z, null);
        b(context, viewInflate);
        ((TextView) viewInflate.findViewById(R.id.czu)).setText(str);
        h2 h2Var = new h2(context, R.style.t4);
        h2Var.setCancelable(z16);
        h2Var.setContentView(viewInflate);
        h2Var.setOnCancelListener(onCancelListener);
        h2Var.show();
        return h2Var;
    }

    public static Dialog h(Context context, boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        View viewInflate = View.inflate(context, R.layout.d7z, null);
        b(context, viewInflate);
        h2 h2Var = new h2(context, R.style.t4);
        h2Var.setCancelable(z16);
        h2Var.setContentView(viewInflate);
        h2Var.setOnCancelListener(onCancelListener);
        h2Var.show();
        return h2Var;
    }

    public static Dialog j(Context context, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        View viewInflate = View.inflate(context, R.layout.d7z, null);
        b(context, viewInflate);
        h2 h2Var = new h2(context, R.style.t4);
        h2Var.setCancelable(z16);
        h2Var.setContentView(viewInflate);
        h2Var.setCanceledOnTouchOutside(z17);
        h2Var.setOnCancelListener(onCancelListener);
        h2Var.show();
        return h2Var;
    }
}
