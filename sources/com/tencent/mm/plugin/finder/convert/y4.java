package com.tencent.mm.plugin.finder.convert;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f99293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f99295f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f99296g;

    public y4(View view, c75.s0 s0Var, TextView textView, String str) {
        this.f99293d = view;
        this.f99294e = s0Var;
        this.f99295f = textView;
        this.f99296g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = this.f99293d.getWidth();
        if (width > 0) {
            int iB = is4.a.b(this.f99294e.f20431e, 20);
            TextView textView = this.f99295f;
            TextPaint paint = textView.getPaint();
            String str = this.f99296g;
            if (iB + paint.measureText(str) > width) {
                textView.setText(TextUtils.ellipsize(str, textView.getPaint(), width - iB, TextUtils.TruncateAt.END));
            }
        }
    }
}
