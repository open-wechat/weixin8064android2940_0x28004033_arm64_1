package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderManagementUI f121191d;

    public a9(FinderManagementUI finderManagementUI) {
        this.f121191d = finderManagementUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderManagementUI finderManagementUI = this.f121191d;
        intent.setClass(finderManagementUI, FinderSettingPersonalizedUI.class);
        AppCompatActivity context = finderManagementUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        intent.putExtra("key_click_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        intent.putExtra("key_context_id", jzVar != null ? jzVar.f126832o : null);
        AppCompatActivity context2 = finderManagementUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderManagementUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
