package com.tencent.mm.ui.conversation.banner;

import android.view.View;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f194591d;

    public a(e eVar) {
        this.f194591d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/ADBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f194591d;
        f fVar = eVar.f194598m;
        if (fVar != null && eVar.f194601p != null) {
            g gVar = (g) fVar.f194603o.get(0);
            d dVar = eVar.f194601p;
            String str = gVar.f194606a.f385374a;
            ((c) dVar).getClass();
            vp4.b.a();
            ((lv0.b0) n8.b().x()).f(new lv0.u(3, str));
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/ADBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
