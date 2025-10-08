package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class z implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AAQueryListUI f68677d;

    public z(AAQueryListUI aAQueryListUI) {
        this.f68677d = aAQueryListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/AAQueryListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        AAQueryListUI aAQueryListUI = this.f68677d;
        w wVar = aAQueryListUI.f68265m;
        if (wVar != null) {
            if (i16 < 0 || i16 >= wVar.getCount()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "click out of bound! %s", Integer.valueOf(i16));
                ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/AAQueryListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            int top = view.getTop();
            wq4.p pVar = (wq4.p) aAQueryListUI.f68265m.getItem(i16);
            if (pVar != null) {
                if (!x8.K0(pVar.f406928m)) {
                    com.tencent.mm.wallet_core.ui.r1.Y(aAQueryListUI.getContext(), pVar.f406928m, true);
                } else if (!x8.K0(pVar.f406922d)) {
                    String strS = pVar.f406927i == 2 ? nt0.w1.s() : null;
                    Intent intent = new Intent(aAQueryListUI, (Class<?>) PaylistAAUI.class);
                    intent.putExtra("bill_no", pVar.f406922d);
                    intent.putExtra("launcher_user_name", strS);
                    intent.putExtra("enter_scene", 4);
                    intent.putExtra("chatroom", pVar.f406929n);
                    intent.putExtra("item_position", i16);
                    intent.putExtra("item_offset", top);
                    aAQueryListUI.startActivityForResult(intent, 1);
                }
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 5, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/AAQueryListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
