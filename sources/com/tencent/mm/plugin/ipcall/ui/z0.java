package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class z0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134617d;

    public z0(IPCallContactUI iPCallContactUI) {
        this.f134617d = iPCallContactUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        IPCallContactUI iPCallContactUI = this.f134617d;
        if (iPCallContactUI.f134082h.p(i16)) {
            ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        bz2.c item = iPCallContactUI.f134082h.getItem(i16);
        if (item != null) {
            if (!iPCallContactUI.f134094w) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12767, 2);
            }
            Intent intent = new Intent(iPCallContactUI.getContext(), (Class<?>) IPCallUserProfileUI.class);
            intent.putExtra("IPCallProfileUI_contactid", item.field_contactId);
            intent.putExtra("IPCallProfileUI_systemUsername", item.field_systemAddressBookUsername);
            intent.putExtra("IPCallProfileUI_wechatUsername", item.field_wechatUsername);
            AppCompatActivity context = iPCallContactUI.getContext();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$3", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$3", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallContactUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
