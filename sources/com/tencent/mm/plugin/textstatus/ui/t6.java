package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class t6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164349d;

    public t6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164349d = textStatusDoWhatActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164349d;
        textStatusDoWhatActivityV2.hideVKB();
        l5 l5Var = TextStatusDoWhatActivityV2.f163595w1;
        View view2 = textStatusDoWhatActivityV2.f163612r1;
        if (((view2 != null && view2.getVisibility() == 0) || textStatusDoWhatActivityV2.S6().isExpand) ? false : true) {
            textStatusDoWhatActivityV2.U6().f309173e = f64.k.f226119e;
        }
        textStatusDoWhatActivityV2.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
