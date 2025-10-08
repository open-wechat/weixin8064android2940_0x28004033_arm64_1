package com.tencent.mm.plugin.luckymoney.ui;

import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class yc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f139057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f139058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f139059f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cd f139060g;

    public yc(TextView textView, boolean z16, TextView textView2, cd cdVar) {
        this.f139057d = textView;
        this.f139058e = z16;
        this.f139059f = textView2;
        this.f139060g = cdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        String string2;
        TextView textView = this.f139057d;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (this.f139058e) {
            TextView textView2 = this.f139059f;
            if (textView2 != null && textView2.getVisibility() == 0) {
                CharSequence text = textView2.getText();
                String str = "";
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                TextPaint paint = textView2.getPaint();
                int iMeasureText = paint != null ? (int) paint.measureText(string) : 0;
                CharSequence text2 = textView.getText();
                if (text2 != null && (string2 = text2.toString()) != null) {
                    str = string2;
                }
                TextPaint paint2 = textView.getPaint();
                int iMeasureText2 = paint2 != null ? (int) paint2.measureText(str) : 0;
                cd cdVar = this.f139060g;
                int iB = iMeasureText2 + is4.a.b(cdVar.getContext(), 16);
                int iB2 = (((int) (cdVar.f138141d * 0.61d)) - is4.a.b(cdVar.getContext(), 6)) - iMeasureText;
                StringBuilder sb6 = new StringBuilder("[doLimitedDescTextWidth] isOver\uff1a");
                sb6.append(iB >= iB2);
                sb6.append("\uff0callWidth: ");
                sb6.append(iB);
                sb6.append("\uff0cmaxWidth\uff1a");
                sb6.append(iB2);
                sb6.append(", targetWidth\uff1a");
                sb6.append(iMeasureText);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUISkinUIC", sb6.toString(), null);
                if (iB >= iB2) {
                    if (layoutParams != null) {
                        layoutParams.width = iB2;
                    }
                } else if (layoutParams != null) {
                    layoutParams.width = -2;
                }
                textView.setLayoutParams(layoutParams);
                return;
            }
        }
        if (layoutParams != null) {
            layoutParams.width = -2;
        }
        textView.setLayoutParams(layoutParams);
    }
}
