package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class tb implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingCheckUnProcessWalletConvUI f195231d;

    public tb(SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI) {
        this.f195231d = settingCheckUnProcessWalletConvUI;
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
        ie0.a.b("com/tencent/mm/ui/conversation/SettingCheckUnProcessWalletConvUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI = this.f195231d;
        com.tencent.mm.storage.p3 item = settingCheckUnProcessWalletConvUI.f194504g.getItem(i16);
        if (item == null) {
            ie0.a.h(this, "com/tencent/mm/ui/conversation/SettingCheckUnProcessWalletConvUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", item.l1());
        intent.putExtra("chat_from_scene", 4);
        oq4.l.u(settingCheckUnProcessWalletConvUI, ".ui.chatting.ChattingUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/SettingCheckUnProcessWalletConvUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
