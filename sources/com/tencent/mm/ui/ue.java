package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ue implements View.OnClickListener {

    /* renamed from: d */
    public final nx4.c f197709d;

    public ue(nx4.c cVar) {
        this.f197709d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MediaIconClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof com.tencent.mm.ui.chatting.viewitems.i3) {
            com.tencent.mm.ui.chatting.l5.u(view);
            this.f197709d.G();
        }
        ie0.a.h(this, "com/tencent/mm/ui/MediaIconClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
