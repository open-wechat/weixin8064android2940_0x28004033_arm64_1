package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class vr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160840d;

    public vr(SnsTimeLineUI snsTimeLineUI) {
        this.f160840d = snsTimeLineUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$57");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$57", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsTimeLineUI snsTimeLineUI = this.f160840d;
        if (SnsTimeLineUI.O6(snsTimeLineUI) != null && SnsTimeLineUI.O6(snsTimeLineUI).f159689d != null) {
            SnsTimeLineUI.O6(snsTimeLineUI).f159689d.a().m(true);
        }
        c14.i iVar = (c14.i) snsTimeLineUI.K6().c(c14.i.class);
        tv0.w.d(725);
        int i16 = iVar.f19063b;
        if (SnsMsgInteractionMgr.N6().booleanValue()) {
            Intent intent = new Intent();
            intent.setClass(snsTimeLineUI, SnsMsgUIWithRelevance.class);
            intent.putExtra("sns_msg_force_show_all", false);
            intent.putExtra("sns_msg_can_update_to_read", true);
            intent.putExtra("sns_msg_comment_list_scene", 1);
            snsTimeLineUI.startActivityForResult(intent, 13);
        } else {
            Intent intent2 = new Intent();
            intent2.setClass(snsTimeLineUI, SnsMsgUI.class);
            intent2.putExtra("sns_msg_comment_list_scene", 1);
            intent2.putExtra("sns_msg_can_update_to_read", true);
            snsTimeLineUI.startActivityForResult(intent2, 13);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$57", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$57");
    }
}
