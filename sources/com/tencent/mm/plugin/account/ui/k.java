package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f69644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69645e;

    public k(BaseLoginVoiceUI baseLoginVoiceUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f69645e = baseLoginVoiceUI;
        this.f69644d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f69645e.hideVKB();
        this.f69644d.u();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
