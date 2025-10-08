package com.tencent.mm.ui.chatting.viewitems;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f4 f190578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f190579e;

    public a4(f4 f4Var, boolean z16) {
        this.f190578d = f4Var;
        this.f190579e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        f4 f4Var = this.f190578d;
        int height = f4Var.clickArea.getHeight();
        f4Var.clickArea.getWidth();
        ViewGroup.LayoutParams layoutParams = f4Var.f190986g.getLayoutParams();
        layoutParams.height = height;
        f4Var.f190986g.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = f4Var.f191005z.getLayoutParams();
        layoutParams2.height = height;
        f4Var.f191005z.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = f4Var.f191004y.getLayoutParams();
        layoutParams3.height = height;
        f4Var.f191004y.setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = f4Var.H.getLayoutParams();
        layoutParams4.height = height;
        f4Var.H.setLayoutParams(layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = f4Var.I.getLayoutParams();
        layoutParams5.height = (int) (height * 1.45f);
        f4Var.I.setLayoutParams(layoutParams5);
        int height2 = (int) (f4Var.clickArea.getHeight() * 1.45f);
        int i16 = (int) (height2 * 1.25f);
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) f4Var.f190990k.getLayoutParams();
        layoutParams6.height = height2;
        layoutParams6.width = i16;
        f4Var.f190990k.setLayoutParams(layoutParams6);
        f4Var.f191001v = (int) ((f4Var.clickArea.getHeight() * 0.45d) / 2.0d);
        f4Var.f191002w = f4Var.clickArea.getWidth() - (i16 + is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4));
        l4.h(f4Var, f4Var.f191001v, this.f190579e);
    }
}
