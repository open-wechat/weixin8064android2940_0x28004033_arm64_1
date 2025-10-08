package com.tencent.mm.plugin.appbrand.ui;

import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.t15;

/* loaded from: classes3.dex */
public final class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f85016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t15 f85017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w5 f85018f;

    public u5(TextView textView, t15 t15Var, w5 w5Var) {
        this.f85016d = textView;
        this.f85017e = t15Var;
        this.f85018f = w5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f85016d;
        TextPaint paint = textView.getPaint();
        t15 t15Var = this.f85017e;
        String string = t15Var.f410392d;
        if (string == null) {
            string = this.f85018f.f85071c.getResources().getText(R.string.f46606df1).toString();
        }
        float fMeasureText = paint.measureText(string);
        TextPaint paint2 = textView.getPaint();
        String str = t15Var.f410402q;
        if (str == null) {
            str = "";
        }
        float fMeasureText2 = paint2.measureText(str);
        if (fMeasureText + fMeasureText2 > textView.getWidth()) {
            t15Var.f410392d = TextUtils.ellipsize(t15Var.f410392d, textView.getPaint(), textView.getWidth() - fMeasureText2, TextUtils.TruncateAt.END).toString();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(t15Var.f410392d);
        String str2 = t15Var.f410402q;
        sb6.append(str2 != null ? str2 : "");
        textView.setText(sb6.toString());
    }
}
