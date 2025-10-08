package com.tencent.mm.ui.chatting;

import android.text.Layout;
import android.widget.ScrollView;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class cb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f186905d;

    /* renamed from: e, reason: collision with root package name */
    public final ScrollView f186906e;

    /* renamed from: f, reason: collision with root package name */
    public final int f186907f;

    /* renamed from: g, reason: collision with root package name */
    public final int f186908g;

    public cb(TextView textView, ScrollView scrollView, int i16, int i17) {
        kotlin.jvm.internal.o.g(textView, "textView");
        kotlin.jvm.internal.o.g(scrollView, "scrollView");
        this.f186905d = textView;
        this.f186906e = scrollView;
        this.f186907f = i16;
        this.f186908g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.f186905d;
        Layout layout = textView.getLayout();
        if (layout == null) {
            textView.postDelayed(this, 100L);
            return;
        }
        int lineForOffset = layout.getLineForOffset(this.f186907f);
        int lineForOffset2 = layout.getLineForOffset(this.f186908g);
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        textView.getLocationInWindow(iArr);
        ScrollView scrollView = this.f186906e;
        scrollView.getLocationInWindow(iArr2);
        int i16 = iArr[1] - iArr2[1];
        int lineTop = (layout.getLineTop(lineForOffset) + layout.getLineBottom(lineForOffset2)) / 2;
        scrollView.scrollTo(0, Math.max(0, Math.min((lineTop - (scrollView.getHeight() / 2)) + i16, (layout.getHeight() + i16) - scrollView.getHeight())));
    }
}
