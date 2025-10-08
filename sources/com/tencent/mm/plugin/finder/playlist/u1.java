package com.tencent.mm.plugin.finder.playlist;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f115562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f115563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f115564f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f115565g;

    public u1(View view, x1 x1Var, TextView textView, TextView textView2) {
        this.f115562d = view;
        this.f115563e = x1Var;
        this.f115564f = textView;
        this.f115565g = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i16;
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        int iA = fi5.d.a(i17 * 0.6d);
        View view = this.f115562d;
        int measuredWidth = view.getMeasuredWidth() <= iA ? view.getMeasuredWidth() : iA;
        if (measuredWidth != view.getMeasuredWidth()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = measuredWidth;
            view.setLayoutParams(layoutParams);
        }
        x1 x1Var = this.f115563e;
        int dimensionPixelOffset = measuredWidth - x1Var.getContext().getResources().getDimensionPixelOffset(R.dimen.f36535df);
        TextView textView = this.f115564f;
        float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
        TextView textView2 = this.f115565g;
        float fMeasureText2 = textView2.getPaint().measureText(textView2.getText().toString());
        int dimensionPixelOffset2 = x1Var.getContext().getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        if (measuredWidth >= iA) {
            float f16 = dimensionPixelOffset2;
            float f17 = dimensionPixelOffset;
            if (fMeasureText + fMeasureText2 + f16 > f17) {
                textView.setText(TextUtils.ellipsize(textView.getText(), textView.getPaint(), ((f17 - fMeasureText2) - f16) - textView.getPaint().measureText("\u2026"), TextUtils.TruncateAt.END));
            }
        }
    }
}
