package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ip implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTagPartlyUI f159333d;

    public ip(SnsTagPartlyUI snsTagPartlyUI) {
        this.f159333d = snsTagPartlyUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SnsTagPartlyUI snsTagPartlyUI = this.f159333d;
        if (i16 < SnsTagPartlyUI.K6(snsTagPartlyUI).getCount() - 1) {
            Intent intent = new Intent();
            com.tencent.mm.plugin.sns.storage.l2 l2Var = (com.tencent.mm.plugin.sns.storage.l2) SnsTagPartlyUI.K6(snsTagPartlyUI).getItem(i16);
            if (l2Var == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$2");
                return;
            }
            intent.putExtra("k_sns_tag_id", l2Var.field_tagId);
            intent.setClass(snsTagPartlyUI, SnsTagDetailUI.class);
            SnsTagPartlyUI snsTagPartlyUI2 = this.f159333d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(snsTagPartlyUI2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            snsTagPartlyUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(snsTagPartlyUI2, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Intent intent2 = new Intent();
            String strS = nt0.w1.s();
            intent2.putExtra("titile", snsTagPartlyUI.getString(R.string.f45897ft));
            intent2.putExtra("list_type", 1);
            intent2.putExtra("KBlockOpenImFav", true);
            com.tencent.mm.ui.contact.h5.e();
            intent2.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193827c, 1024, 64, 262144) & (-16777217));
            intent2.putExtra("min_limit_num", 1);
            intent2.putExtra("block_contact", strS);
            oq4.l.v(snsTagPartlyUI, ".ui.contact.SelectContactUI", intent2, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$2");
    }
}
