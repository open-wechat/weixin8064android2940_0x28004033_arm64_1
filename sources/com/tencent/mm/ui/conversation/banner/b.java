package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import nt0.n8;
import qo4.x1;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f194596d;

    public b(e eVar) {
        this.f194596d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/ADBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f194596d;
        f fVar = eVar.f194598m;
        if (fVar != null && eVar.f194601p != null) {
            g gVar = (g) fVar.f194603o.get(0);
            d dVar = eVar.f194601p;
            vp4.b bVar = gVar.f194606a;
            String str = bVar.f385374a;
            String str2 = bVar.f385381h;
            c cVar = (c) dVar;
            cVar.getClass();
            vp4.b.a();
            ((lv0.b0) n8.b().x()).f(new lv0.u(2, str));
            ((com.tencent.mm.app.plugin.j) x1.a()).c((Context) cVar.f194597a.f438412g.get(), str2, true, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/ADBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
