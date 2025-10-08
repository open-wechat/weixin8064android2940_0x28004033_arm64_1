package com.tencent.mm.ui.conversation;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class h implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194827d;

    public h(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI) {
        this.f194827d = appBrandServiceConversationFmUI;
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
        ie0.a.b("com/tencent/mm/ui/conversation/AppBrandServiceConversationUI$AppBrandServiceConversationFmUI$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI = this.f194827d;
        appBrandServiceConversationFmUI.conversation = (com.tencent.mm.storage.p3) appBrandServiceConversationFmUI.adapter.getItem(i16);
        com.tencent.mm.storage.p3 p3Var = appBrandServiceConversationFmUI.conversation;
        if (p3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceConversationFmUI", "user should not be null. position:%d, size:%d", Integer.valueOf(i16), Integer.valueOf(appBrandServiceConversationFmUI.adapter.getCount()));
            appBrandServiceConversationFmUI.adapter.notifyDataSetChanged();
            ie0.a.h(this, "com/tencent/mm/ui/conversation/AppBrandServiceConversationUI$AppBrandServiceConversationFmUI$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        appBrandServiceConversationFmUI.talker = p3Var.l1();
        Bundle bundle = new Bundle();
        bundle.putBoolean("finish_direct", false);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_appbrand_contact_support_send_video, zA);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandContactABTests", "isSupportSendVideo#get, " + zA, null);
        if (!zA) {
            bundle.putBoolean("key_need_send_video", false);
        }
        bundle.putString("key_scene_id", appBrandServiceConversationFmUI.mSceneId);
        bundle.putInt("app_brand_chatting_from_scene", appBrandServiceConversationFmUI.fromScene);
        bundle.putInt("app_brand_chatting_from_scene_new", 3);
        appBrandServiceConversationFmUI.f194346ui.startChatting(p3Var.l1(), bundle, true);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/AppBrandServiceConversationUI$AppBrandServiceConversationFmUI$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
