package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f152552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152553e;

    public l0(ShakeSayHiListUI shakeSayHiListUI, View view) {
        this.f152553e = shakeSayHiListUI;
        this.f152552d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeSayHiListUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ShakeSayHiListUI shakeSayHiListUI = this.f152553e;
        int i16 = shakeSayHiListUI.f152463h + 8;
        shakeSayHiListUI.f152463h = i16;
        g gVar = shakeSayHiListUI.f152461f;
        gVar.c();
        gVar.f152513p = i16;
        gVar.q();
        if (shakeSayHiListUI.f152464i <= shakeSayHiListUI.f152463h) {
            shakeSayHiListUI.f152462g.removeFooterView(this.f152552d);
            int i17 = shakeSayHiListUI.f152463h;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeSayHiListUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
