package com.tencent.mm.plugin.finder.convert;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f97832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f97834f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f97835g;

    public g5(View view, c75.s0 s0Var, TextView textView, String str) {
        this.f97832d = view;
        this.f97833e = s0Var;
        this.f97834f = textView;
        this.f97835g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = this.f97832d.getWidth();
        if (width > 0) {
            int iB = is4.a.b(this.f97833e.f20431e, 20);
            TextView textView = this.f97834f;
            TextPaint paint = textView.getPaint();
            String str = this.f97835g;
            if (iB + paint.measureText(str) > width) {
                textView.setText(TextUtils.ellipsize(str, textView.getPaint(), width - iB, TextUtils.TruncateAt.END));
            }
        }
    }
}
