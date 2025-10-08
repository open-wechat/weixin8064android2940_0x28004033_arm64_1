package com.tencent.mm.ui.chatting.gallery;

import android.widget.CheckBox;

/* loaded from: classes3.dex */
public class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189192d;

    public n4(ImageGalleryUI imageGalleryUI) {
        this.f189192d = imageGalleryUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CheckBox checkBox;
        ImageGalleryUI imageGalleryUI = this.f189192d;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var == null) {
            return;
        }
        p3 p3Var = n3.f189191a;
        if (p3Var.f189243b && (checkBox = imageGalleryUI.f188688t3) != null) {
            checkBox.setChecked(p3Var.d(n0Var.w()));
            imageGalleryUI.f188692u3.setOnClickListener(imageGalleryUI);
        }
        int i16 = g1.f188928o;
        if (imageGalleryUI.f188665o.getCurrentItem() != i16) {
            return;
        }
        i1 i1VarC = n0.C(imageGalleryUI.f188641h.y(i16));
        if (!imageGalleryUI.f188691u2 && i1VarC == i1.video) {
            n0 n0Var2 = imageGalleryUI.f188641h;
            n0Var2.f189148p.z(n0Var2.y(i16), i16);
        }
        if (i1VarC == i1.sight) {
            imageGalleryUI.f188641h.Q(i16);
        }
    }
}
