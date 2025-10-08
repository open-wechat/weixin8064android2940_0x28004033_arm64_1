package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusDoWhatActivity f163977d;

    public f5(TextStatusDoWhatActivity textStatusDoWhatActivity) {
        this.f163977d = textStatusDoWhatActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivity textStatusDoWhatActivity = this.f163977d;
        textStatusDoWhatActivity.onBackPressed();
        textStatusDoWhatActivity.getContext().overridePendingTransition(R.anim.p, R.anim.dd);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
