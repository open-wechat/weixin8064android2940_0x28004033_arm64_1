package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class id implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ rc f191483d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191484e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191485f;

    /* renamed from: g */
    public final /* synthetic */ ed f191486g;

    public id(ed edVar, rc rcVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191486g = edVar;
        this.f191483d = rcVar;
        this.f191484e = cVar;
        this.f191485f = i8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        long jLongValue;
        String str;
        rc rcVar = this.f191483d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        try {
            jLongValue = ((Long) rcVar.f192268b.getTag(R.id.bon)).longValue();
            str = (String) rcVar.f192268b.getTag(R.id.rfh);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgMsgQuoteTo", "sourceTV long click Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        if (!l73.i.c()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteTo", "sourceTV long click disable:%s", Long.valueOf(jLongValue));
            ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        MsgQuoteItem msgQuoteItem = (MsgQuoteItem) rcVar.f192269c.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteTo", "sourceTV long click msgId:%s  referfromscene:%s", Long.valueOf(jLongValue), Integer.valueOf(msgQuoteItem.f140689o));
        if (msgQuoteItem.f140689o == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteTo", "sourceTV msgQuoteItem.referfromscene == 1, long click disable:%s", Long.valueOf(jLongValue));
            ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        ((com.tencent.mm.ui.chatting.component.nf) ((hx4.f1) this.f191484e.f315255c.a(hx4.f1.class))).j0(view, new hd(this, view, jLongValue, str, msgQuoteItem));
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
