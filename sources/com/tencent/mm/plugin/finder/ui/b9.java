package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderManagementUI f121278d;

    public b9(FinderManagementUI finderManagementUI) {
        this.f121278d = finderManagementUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderManagementUI finderManagementUI = this.f121278d;
        intent.setClass(finderManagementUI, FinderSettingInteractiveInfoUI.class);
        AppCompatActivity context = finderManagementUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
