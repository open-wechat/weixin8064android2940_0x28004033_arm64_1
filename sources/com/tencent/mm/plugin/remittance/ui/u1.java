package com.tencent.mm.plugin.remittance.ui;

import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes4.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f148661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f148662e;

    public u1(RemittanceBusiResultUI remittanceBusiResultUI, ImageView imageView, ViewGroup viewGroup) {
        this.f148661d = imageView;
        this.f148662e = viewGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImageView imageView = this.f148661d;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup viewGroup = this.f148662e;
        if (viewGroup != null) {
            layoutParams.width = viewGroup.getWidth();
            layoutParams.height = viewGroup.getHeight();
            imageView.setLayoutParams(layoutParams);
        }
    }
}
