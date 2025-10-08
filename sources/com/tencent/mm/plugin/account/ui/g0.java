package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f69544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69545e;

    public g0(BaseLoginVoiceUI baseLoginVoiceUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f69545e = baseLoginVoiceUI;
        this.f69544d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$31", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f69545e.hideVKB();
        this.f69544d.u();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$31", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
