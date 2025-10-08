package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f152510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeMsgListUI f152511e;

    public f0(ShakeMsgListUI shakeMsgListUI, View view) {
        this.f152511e = shakeMsgListUI;
        this.f152510d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeMsgListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ShakeMsgListUI shakeMsgListUI = this.f152511e;
        int i16 = shakeMsgListUI.f152354i + 8;
        shakeMsgListUI.f152354i = i16;
        a0 a0Var = shakeMsgListUI.f152351f;
        a0Var.c();
        a0Var.f152485q = i16;
        a0Var.q();
        if (shakeMsgListUI.f152355m <= shakeMsgListUI.f152354i) {
            shakeMsgListUI.f152352g.removeFooterView(this.f152510d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeMsgListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
