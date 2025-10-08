package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class cf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusShowExpireStatusUI f163862d;

    public cf(TextStatusShowExpireStatusUI textStatusShowExpireStatusUI) {
        this.f163862d = textStatusShowExpireStatusUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusShowExpireStatusUI$onCreate$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusShowExpireStatusUI", " btnClose OnClickListener ", null);
        this.f163862d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusShowExpireStatusUI$onCreate$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
