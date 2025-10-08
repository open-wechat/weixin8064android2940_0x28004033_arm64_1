package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class w5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94169d;

    public w5(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94169d = exdeviceRankInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m14.g.a(24);
        Intent intent = new Intent();
        intent.putExtra("Select_Talker_Name", "gh_43f2581f6fd6");
        intent.putExtra("Select_block_List", "gh_43f2581f6fd6");
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("mutil_select_is_ret", true);
        intent.putExtra("Select_Send_Card", true);
        oq4.l.v(this.f94169d, ".ui.transmit.SelectConversationUI", intent, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
