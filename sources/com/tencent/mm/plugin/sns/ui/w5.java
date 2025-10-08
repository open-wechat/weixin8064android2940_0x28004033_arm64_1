package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import wq4.l94;

/* loaded from: classes4.dex */
public class w5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x5 f160893d;

    public w5(x5 x5Var) {
        this.f160893d = x5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        l94 l94Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/MegaVideoWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        x5 x5Var = this.f160893d;
        x5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("gotoFinderDetail", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        tv0.p pVar = x5Var.f161631q;
        if (pVar != null && (l94Var = pVar.f367132a) != null) {
            long jE0 = pw3.x0.E0(l94Var.getString(0));
            if (jE0 != 0) {
                Intent intent = new Intent();
                intent.putExtra("report_scene", 3);
                intent.putExtra("from_user", x5Var.f161631q.f367132a.getString(1));
                intent.putExtra("feed_object_id", jE0);
                intent.putExtra("business_type", 1);
                intent.putExtra("finder_user_name", x5Var.f161631q.f367132a.getString(1));
                intent.putExtra("feed_object_nonceId", x5Var.f161631q.f367132a.getString(7));
                intent.putExtra("key_from_user_name", x5Var.f161631q.f367132a.getString(1));
                intent.putExtra("tab_type", 5);
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 25, intent);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1.f11528a.w(x5Var.f159994d, intent, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("gotoFinderDetail", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/MegaVideoWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.MegaVideoWidget$1");
    }
}
