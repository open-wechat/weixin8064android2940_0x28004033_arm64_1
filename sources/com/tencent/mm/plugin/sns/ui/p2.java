package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import wq4.um2;

/* loaded from: classes4.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f160161d;

    public p2(q2 q2Var) {
        this.f160161d = q2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        um2 um2Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/FinderMediaWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        q2 q2Var = this.f160161d;
        q2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("gotoFinderDetail", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        tv0.k kVar = q2Var.f160324q;
        if (kVar != null && (um2Var = kVar.f367127a) != null) {
            long jE0 = pw3.x0.E0(um2Var.getString(0));
            long j16 = q2Var.f160324q.f367127a.getLong(9);
            if (jE0 != 0 || j16 != 0) {
                Intent intent = new Intent();
                intent.putExtra("report_scene", 3);
                intent.putExtra("from_user", q2Var.f160324q.f367127a.getString(1));
                intent.putExtra("feed_object_id", jE0);
                intent.putExtra("business_type", 0);
                intent.putExtra("finder_user_name", q2Var.f160324q.f367127a.getString(1));
                intent.putExtra("feed_object_nonceId", q2Var.f160324q.f367127a.getString(8));
                intent.putExtra("key_from_user_name", q2Var.f160324q.f367127a.getString(1));
                intent.putExtra("tab_type", 5);
                intent.putExtra("feed_local_id", j16);
                intent.putExtra("key_need_related_list", false);
                if (jE0 == 0 && j16 != 0) {
                    intent.putExtra("key_posting_scene", true);
                }
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(4, 2, 25, intent);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1.f11528a.w(q2Var.f159994d, intent, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("gotoFinderDetail", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/FinderMediaWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.FinderMediaWidget$2");
    }
}
