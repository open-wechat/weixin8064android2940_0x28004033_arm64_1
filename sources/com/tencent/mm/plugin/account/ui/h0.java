package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f69570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69571e;

    public h0(BaseLoginVoiceUI baseLoginVoiceUI, List list) {
        this.f69571e = baseLoginVoiceUI;
        this.f69570d = list;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseLoginVoiceUI.K6(this.f69571e, ((tw4.h4) this.f69570d.get(0)).f367654g);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
