package com.tencent.mm.plugin.game.ui;

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* loaded from: classes9.dex */
public class u5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f133336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f133337e;

    public u5(z5 z5Var, TextView textView, TextView textView2) {
        this.f133336d = textView;
        this.f133337e = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        TextView textView = this.f133336d;
        int lineCount = textView.getLineCount();
        TextView textView2 = this.f133337e;
        if (lineCount <= 1) {
            textView2.setMaxLines(2);
        } else {
            textView.setMaxLines(2);
            textView2.setMaxLines(1);
        }
    }
}
