package com.tencent.mm.plugin.aa.ui;

import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class e7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f68438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f68439e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68440f;

    public e7(PaylistAAUI paylistAAUI, TextView textView, TextView textView2) {
        this.f68440f = paylistAAUI;
        this.f68438d = textView;
        this.f68439e = textView2;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.f68438d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.topMargin = this.f68439e.getHeight() + is4.a.b(this.f68440f.getContext(), 10);
        textView.setLayoutParams(layoutParams);
    }
}
