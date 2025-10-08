package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.BanAction;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i1 f130700d;

    public f1(i1 i1Var) {
        this.f130700d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).getClass();
        int i16 = ut2.c.f375634a;
        boolean z16 = true;
        if (i16 != 1 && i16 != 3) {
            z16 = false;
        }
        if (z16) {
            ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Ba();
            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        i1 i1Var = this.f130700d;
        boolean zL0 = x8.L0(i1Var.f130753q);
        Context context = i1Var.f130892d;
        if (!zL0) {
            for (BanAction banAction : i1Var.f130753q) {
                if (banAction.type == 2) {
                    j1.d(context, banAction.desc);
                    ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
            }
        }
        bu2.y.h(context, i1Var.f130747h);
        com.tencent.mm.game.report.g.f64197a.k(1003L, 2L, 7L, 0L, i1Var.f130751o, i1Var.f130752p, "", "", "");
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
