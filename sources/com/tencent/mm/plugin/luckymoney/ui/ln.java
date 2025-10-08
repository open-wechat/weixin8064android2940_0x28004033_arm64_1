package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class ln implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ on f138546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn f138547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f138548f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f138549g;

    public ln(on onVar, rn rnVar, TextView textView, ImageView imageView) {
        this.f138546d = onVar;
        this.f138547e = rnVar;
        this.f138548f = textView;
        this.f138549g = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        on onVar = this.f138546d;
        if (onVar.getContext().isFinishing() || onVar.getContext().isDestroyed()) {
            return;
        }
        int[] iArr = new int[2];
        this.f138547e.getContentView().getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        TextView textView = this.f138548f;
        textView.getLocationOnScreen(iArr2);
        ImageView imageView = this.f138549g;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = (iArr2[0] - iArr[0]) + ((textView.getWidth() / 2) - (imageView.getMeasuredWidth() / 2));
        imageView.setLayoutParams(layoutParams2);
    }
}
