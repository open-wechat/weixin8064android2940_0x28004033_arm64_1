package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.st4;

/* loaded from: classes7.dex */
public class ie implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f191487d;

    /* renamed from: e */
    public final /* synthetic */ ge f191488e;

    public ie(ge geVar, nx4.c cVar) {
        this.f191488e = geVar;
        this.f191487d = cVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        gt gtVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgPat$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (((ce3.r) bv4.n0.c(ce3.r.class)).ma() && (gtVar = (gt) view.getTag()) != null && gtVar.f180291a != null) {
            int iIndexOfChild = ((ViewGroup) view.getParent()).indexOfChild(view);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgPat", "long click msg %d, index %d", Long.valueOf(gtVar.f180291a.getMsgId()), Integer.valueOf(iIndexOfChild));
            LinkedList linkedList = v55.s0.e(gtVar.f180291a.j()).f409277e;
            if (iIndexOfChild < linkedList.size()) {
                st4 st4Var = (st4) linkedList.get(iIndexOfChild);
                if (nt0.w1.s().equals(st4Var.f410153d)) {
                    long jC = nt0.kc.c();
                    long j16 = st4Var.f410156g;
                    if (jC - j16 <= 120000) {
                        Pair pairCreate = Pair.create(Long.valueOf(gtVar.f180291a.getMsgId()), Long.valueOf(st4Var.f410156g));
                        String strV0 = gtVar.f180291a.V0();
                        ge geVar = this.f191488e;
                        geVar.getClass();
                        nx4.c cVar = this.f191487d;
                        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cVar.g(), 1, true);
                        i1Var.q(cVar.g().getString(R.string.i2e), 1, is4.a.b(cVar.g(), 14));
                        i1Var.f198461i = new je(geVar, cVar);
                        i1Var.f198469q = new ke(geVar, pairCreate, strV0, cVar);
                        i1Var.f198453d = new le(geVar, strV0, pairCreate);
                        i1Var.u();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgPat", "expire revoke time %d", Long.valueOf(j16));
                    }
                    ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgPat$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                    return true;
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgPat$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
