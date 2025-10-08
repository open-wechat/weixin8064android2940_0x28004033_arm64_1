package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import wq4.q84;

/* loaded from: classes4.dex */
public class hl implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f158710d;

    public hl(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f158710d = snsOnlineVideoActivity;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$10");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = SnsOnlineVideoActivity.f157536t1;
        SnsMethodCalculate.markStartTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f158710d;
        snsOnlineVideoActivity.f157559w = true;
        SnsMethodCalculate.markEndTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        m04.l1 l1Var = new m04.l1(snsOnlineVideoActivity, 4);
        SnsMethodCalculate.markStartTimeMs("access$2602", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        snsOnlineVideoActivity.f157558v = l1Var;
        SnsMethodCalculate.markEndTimeMs("access$2602", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        m04.l1 l1VarL6 = SnsOnlineVideoActivity.L6(snsOnlineVideoActivity);
        SnsInfo snsInfoM6 = SnsOnlineVideoActivity.M6(snsOnlineVideoActivity);
        SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        q84 q84Var = snsOnlineVideoActivity.f157547p;
        SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        l1VarL6.b(snsInfoM6, q84Var);
        m04.l1 l1VarL62 = SnsOnlineVideoActivity.L6(snsOnlineVideoActivity);
        SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        List listY6 = snsOnlineVideoActivity.Y6();
        SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        List listZ6 = snsOnlineVideoActivity.Z6();
        SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        l1VarL62.n(listY6, listZ6, null);
        SnsOnlineVideoActivity.L6(snsOnlineVideoActivity).l(snsOnlineVideoActivity.f157555s1);
        SnsOnlineVideoActivity.L6(snsOnlineVideoActivity).k(new gl(this));
        SnsOnlineVideoActivity.L6(snsOnlineVideoActivity).m();
        m04.c3.a(snsOnlineVideoActivity);
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/SnsOnlineVideoActivity$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$10");
        return true;
    }
}
