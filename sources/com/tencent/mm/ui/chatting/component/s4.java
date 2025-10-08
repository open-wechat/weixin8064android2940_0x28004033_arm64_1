package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.feature.openmsg.ui.OpenMsgHalfScreenDialog;
import com.tencent.mm.feature.openmsg.ui.OpenMsgUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes6.dex */
public class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e5 f188068d;

    public s4(e5 e5Var) {
        this.f188068d = e5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long[] jArrR0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/ChattingMoreComponent$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e5 e5Var = this.f188068d;
        hx4.w wVar = (hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class);
        nx4.c chattingContext = e5Var.f186947d;
        String strV = chattingContext.v();
        CopyOnWriteArraySet msgIdSet = ((com.tencent.mm.ui.chatting.adapter.k) wVar).U;
        ff ffVar = hf.f187505f;
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        kotlin.jvm.internal.o.g(msgIdSet, "msgIdSet");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = msgIdSet.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8VarN = sn0.g0.U0.n(strV, ((g73.a) it.next()).f236580a);
            if (i8VarN != null) {
                arrayList2.add(i8VarN);
            }
        }
        if (ffVar.a(chattingContext, arrayList2)) {
            t60.k kVar = (t60.k) bv4.n0.c(t60.k.class);
            Activity context = e5Var.f186947d.g();
            String strV2 = e5Var.f186947d.v();
            CopyOnWriteArraySet copyOnWriteArraySet = ((com.tencent.mm.ui.chatting.adapter.k) wVar).U;
            ((u60.n) kVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            j15.c cVar = new j15.c();
            Intent intent = new Intent();
            if (copyOnWriteArraySet != null) {
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(copyOnWriteArraySet, 10));
                Iterator it5 = copyOnWriteArraySet.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(Long.valueOf(((g73.a) it5.next()).f236580a));
                }
                jArrR0 = ph5.n0.R0(arrayList3);
            } else {
                jArrR0 = null;
            }
            intent.putExtra("key_msg_id_list", jArrR0);
            intent.putExtra("key_talker", strV2);
            intent.putExtra("key_is_multi_select", true);
            intent.putExtra("key_material_origin", "chat");
            d05.j0.a(intent, com.tencent.mm.feature.openmsg.uic.n.class);
            d05.j0.a(intent, com.tencent.mm.feature.openmsg.uic.p0.class);
            d05.j0.a(intent, com.tencent.mm.feature.openmsg.uic.b.class);
            cVar.d(intent);
            cVar.f276078a.f276079a = context;
            cVar.a(OpenMsgUI.class.getName());
            cVar.b(OpenMsgHalfScreenDialog.class);
            cVar.f();
        }
        ix4.f0.f274998a.b(e5Var.k0(), "open", e5Var.f186947d.v());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
