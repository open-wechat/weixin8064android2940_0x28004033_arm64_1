package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class q3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga f189266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f189267e;

    public q3(r3 r3Var, ga gaVar) {
        this.f189267e = r3Var;
        this.f189266d = gaVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ga gaVar = this.f189266d;
        gaVar.c();
        gaVar.f188956f.b(this.f189267e.f188867d.f189142g.getContext(), true);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
