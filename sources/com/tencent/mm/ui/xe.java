package com.tencent.mm.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class xe implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f199192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTalkRoomPopupNav f199193e;

    public xe(MultiTalkRoomPopupNav multiTalkRoomPopupNav, String str) {
        this.f199193e = multiTalkRoomPopupNav;
        this.f199192d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MultiTalkRoomPopupNav$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "click cancel button..", null);
        MultiTalkRoomPopupNav multiTalkRoomPopupNav = this.f199193e;
        if (multiTalkRoomPopupNav.f185425p == bf.Inviting) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "reject multiTalk!", null);
            ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).getClass();
            h83.b bVarMa = com.tencent.mm.plugin.multitalk.model.e3.ma();
            String str = this.f199192d;
            wv0.j jVarX0 = bVarMa.x0(str);
            if (jVarX0 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "ilink reject call, roomid:" + jVarX0.field_roomId + " wxgroupid:" + str + " ilinkroomid:" + jVarX0.field_ilinkRoomId, null);
                com.tencent.mm.plugin.multitalk.ilinkservice.i4 i4Var = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE;
                i4Var.getClass();
                i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.c1(i4Var, 1));
                com.tencent.mm.plugin.multitalk.model.e3.sa().f(true, false);
                i16 = 1;
            } else {
                i16 = 0;
            }
            ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ga(str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13945, 3, 1, 0, Integer.valueOf(i16 ^ 1), multiTalkRoomPopupNav.f185422m, Integer.valueOf(multiTalkRoomPopupNav.f185430u.field_roomId), Long.valueOf(multiTalkRoomPopupNav.f185430u.field_roomKey));
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13945, 2, 0, 0, 0, multiTalkRoomPopupNav.f185422m, Integer.valueOf(multiTalkRoomPopupNav.f185430u.field_roomId), Long.valueOf(multiTalkRoomPopupNav.f185430u.field_roomKey));
        }
        af.a(multiTalkRoomPopupNav.f185426q);
        multiTalkRoomPopupNav.f185416d.setVisibility(0);
        multiTalkRoomPopupNav.setNavBackgroundResource(R.drawable.b7a);
        multiTalkRoomPopupNav.f185417e.setVisibility(0);
        multiTalkRoomPopupNav.f185427r.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
