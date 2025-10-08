package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163224d;

    public r6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        this.f163224d = teenModePrivatePwdUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$onCreate$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TeenModePrivatePwdUI.R6(this.f163224d);
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI$onCreate$5$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
