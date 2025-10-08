package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ki implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Boolean f187671d;

    /* renamed from: e */
    public final /* synthetic */ mi f187672e;

    public ki(mi miVar, Boolean bool) {
        this.f187672e = miVar;
        this.f187671d = bool;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/TipsBubbleComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zBooleanValue = this.f187671d.booleanValue();
        mi miVar = this.f187672e;
        if (zBooleanValue) {
            Boolean bool = Boolean.TRUE;
            miVar.i0(bool, bool);
            ((n8) ((hx4.k0) miVar.f186947d.f315255c.a(hx4.k0.class))).f187816e.t(null);
        } else {
            miVar.i0(Boolean.TRUE, Boolean.FALSE);
            ((n8) ((hx4.k0) miVar.f186947d.f315255c.a(hx4.k0.class))).f187816e.setMode(2);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/TipsBubbleComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
