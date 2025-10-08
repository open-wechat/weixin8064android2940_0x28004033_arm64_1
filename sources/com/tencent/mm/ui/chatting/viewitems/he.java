package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.PatMessageExpandReportStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.rt4;

/* loaded from: classes7.dex */
public class he implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.component.ed f191395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oe f191396f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ge f191397g;

    public he(ge geVar, nx4.c cVar, com.tencent.mm.ui.chatting.component.ed edVar, oe oeVar) {
        this.f191397g = geVar;
        this.f191394d = cVar;
        this.f191395e = edVar;
        this.f191396f = oeVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgPat$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() != null && (view.getTag() instanceof gt) && ((gt) view.getTag()).f180291a != null) {
            nx4.c cVar = this.f191394d;
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(cVar.v(), ((gt) view.getTag()).f180291a.getMsgId());
            com.tencent.mm.ui.chatting.component.ed edVar = this.f191395e;
            if (edVar != null) {
                long msgId = i8VarCh.getMsgId();
                ((HashSet) ((com.tencent.mm.ui.chatting.component.h5) edVar).f187474e).add(Long.valueOf(msgId));
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgPat$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgPat$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            de3.j jVar = (de3.j) bv4.n0.c(de3.j.class);
            String strJ = i8VarCh.j();
            ((ce3.l) jVar).getClass();
            rt4 rt4VarE = v55.s0.e(strJ);
            ge geVar = this.f191397g;
            nx4.c cVar2 = this.f191394d;
            LinkedList linkedList = rt4VarE.f409277e;
            geVar.Z(cVar2, i8VarCh, rt4VarE, linkedList.size(), this.f191396f);
            PatMessageExpandReportStruct patMessageExpandReportStruct = new PatMessageExpandReportStruct();
            patMessageExpandReportStruct.f56923f = patMessageExpandReportStruct.b("ChatUsername", cVar.v(), true);
            patMessageExpandReportStruct.f56922e = patMessageExpandReportStruct.b("Username", cVar.f315263k, true);
            patMessageExpandReportStruct.f56924g = linkedList.size();
            if (com.tencent.mm.storage.d3.A4(cVar.v())) {
                patMessageExpandReportStruct.f56921d = 2;
            } else {
                patMessageExpandReportStruct.f56921d = 1;
            }
            patMessageExpandReportStruct.k();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgPat$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
