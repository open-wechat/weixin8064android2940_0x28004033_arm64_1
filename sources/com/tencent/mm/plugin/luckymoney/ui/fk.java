package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;

/* loaded from: classes6.dex */
public final class fk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f138279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f138280e;

    public fk(ImageView imageView, ImageView imageView2) {
        this.f138279d = imageView;
        this.f138280e = imageView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f138279d.setVisibility(4);
        this.f138280e.setVisibility(4);
    }
}
