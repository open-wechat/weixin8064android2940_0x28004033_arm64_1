package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class wc implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ rc f192960d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f192961e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192962f;

    /* renamed from: g */
    public final /* synthetic */ tc f192963g;

    public wc(tc tcVar, rc rcVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f192963g = tcVar;
        this.f192960d = rcVar;
        this.f192961e = cVar;
        this.f192962f = i8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        long jLongValue;
        String str;
        rc rcVar = this.f192960d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        try {
            jLongValue = ((Long) rcVar.f192268b.getTag(R.id.bon)).longValue();
            str = (String) rcVar.f192268b.getTag(R.id.rfh);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", "sourceTV long click Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        if (!l73.i.c()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", "sourceTV long click disable:%s", Long.valueOf(jLongValue));
            ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", "sourceTV long click msgId:%s", Long.valueOf(jLongValue));
        ((com.tencent.mm.ui.chatting.component.nf) ((hx4.f1) this.f192961e.f315255c.a(hx4.f1.class))).j0(view, new vc(this, view, jLongValue, str, (MsgQuoteItem) rcVar.f192269c.getTag()));
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
