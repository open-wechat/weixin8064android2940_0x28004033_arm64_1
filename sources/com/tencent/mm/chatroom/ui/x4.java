package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d5 f61616d;

    public x4(d5 d5Var) {
        this.f61616d = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationAdapter$agreeBtnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        im.b bVar = new im.b();
        d5 d5Var = this.f61616d;
        bVar.parseFrom(((gl.o9) d5Var.f61193e.get(iIntValue)).field_data);
        LinkedList linkedList = bVar.f270833f;
        im.a aVar = (im.a) linkedList.get(linkedList.size() - 1);
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(v16.getContext(), v16.getContext().getString(R.string.yv), v16.getContext().getString(R.string.c8), true, false, null);
        boolean zH4 = com.tencent.mm.storage.d3.h4(((gl.o9) d5Var.f61193e.get(iIntValue)).field_chatRoomName);
        LinkedList memberlist = bVar.f270832e;
        if (zH4) {
            o60.y yVar = (o60.y) bv4.n0.c(o60.y.class);
            String str = bVar.f270831d.f270834d;
            String str2 = ((gl.o9) d5Var.f61193e.get(iIntValue)).field_chatRoomName;
            String str3 = aVar.f270828e;
            kotlin.jvm.internal.o.f(memberlist, "memberlist");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(memberlist, 10));
            Iterator it = memberlist.iterator();
            while (it.hasNext()) {
                arrayList2.add(((im.c) it.next()).f270834d);
            }
            ((n60.i) yVar).getClass();
            qx0.a aVar2 = new qx0.a(str, str2, str3, arrayList2);
            aVar2.f66560i = true;
            ma5.g gVarJ = aVar2.j();
            Context context = v16.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context).s(new v4(r3VarP, v16, d5Var, iIntValue));
        } else {
            long j16 = aVar.f270830g;
            String str4 = bVar.f270831d.f270834d;
            String str5 = ((gl.o9) d5Var.f61193e.get(iIntValue)).field_chatRoomName;
            String str6 = aVar.f270828e;
            kotlin.jvm.internal.o.f(memberlist, "memberlist");
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(memberlist, 10));
            Iterator it5 = memberlist.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((im.c) it5.next()).f270834d);
            }
            km.d dVar = new km.d(j16, str4, str5, str6, arrayList3);
            dVar.f66560i = true;
            ma5.g gVarJ2 = dVar.j();
            Context context2 = v16.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ2.m((MMActivity) context2).s(new w4(r3VarP, v16, d5Var, iIntValue));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("base_chatroom_invite_manage_confirm", v16, new HashMap(), 25772);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationAdapter$agreeBtnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
