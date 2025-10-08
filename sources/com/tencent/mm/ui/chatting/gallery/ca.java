package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ca implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga f188851d;

    public ca(ga gaVar) {
        this.f188851d = gaVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ga gaVar = this.f188851d;
        if (gaVar.f188952b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryViewHolder", "%d video wait play on click, play video %d", Integer.valueOf(gaVar.hashCode()), Integer.valueOf(gaVar.f188953c));
            int i16 = gaVar.f188953c;
            n0 n0Var = gaVar.f188952b;
            n0Var.f189148p.z(n0Var.y(i16), i16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
