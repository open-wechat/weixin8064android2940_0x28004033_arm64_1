package com.tencent.mm.plugin.mv.ui.uic;

import android.widget.ImageView;

/* loaded from: classes6.dex */
public final class r3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f142587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f142588e;

    public r3(ImageView imageView, di5.l lVar) {
        this.f142587d = imageView;
        this.f142588e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f142587d;
        imageView.setVisibility(4);
        xa3.w wVarA = xa3.x.a(imageView);
        di5.l lVar = this.f142588e;
        if (lVar != null) {
            lVar.invoke(wVarA);
        }
    }
}
