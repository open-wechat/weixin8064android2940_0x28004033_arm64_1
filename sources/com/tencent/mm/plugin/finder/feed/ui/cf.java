package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderSettingPersonalizedUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class cf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderNewManagementUI f104011d;

    public cf(FinderNewManagementUI finderNewManagementUI) {
        this.f104011d = finderNewManagementUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderNewManagementUI finderNewManagementUI = this.f104011d;
        intent.setClass(finderNewManagementUI, FinderSettingPersonalizedUI.class);
        AppCompatActivity context = finderNewManagementUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        intent.putExtra("key_click_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        intent.putExtra("key_context_id", jzVar != null ? jzVar.f126832o : null);
        AppCompatActivity context2 = finderNewManagementUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
