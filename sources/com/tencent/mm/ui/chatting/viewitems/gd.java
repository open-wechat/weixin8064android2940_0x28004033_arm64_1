package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class gd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rc f191087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191088e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ed f191089f;

    public gd(ed edVar, rc rcVar, nx4.c cVar) {
        this.f191089f = edVar;
        this.f191087d = rcVar;
        this.f191088e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        rc rcVar = this.f191087d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            long jLongValue = ((Long) rcVar.f192268b.getTag(R.id.bon)).longValue();
            String str = (String) rcVar.f192268b.getTag(R.id.rfh);
            MsgQuoteItem msgQuoteItem = (MsgQuoteItem) rcVar.f192269c.getTag();
            if (msgQuoteItem != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteTo", "sourceTV click msgId:%s  referfromscene:%s", Long.valueOf(jLongValue), Integer.valueOf(msgQuoteItem.f140689o));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteTo", "sourceTV click msgId:%s  msgQuoteItem == null", Long.valueOf(jLongValue));
            }
            if (rcVar.f192272f.getVisibility() == 0) {
                view = rcVar.f192272f;
            }
            wd.d(this.f191088e, this.f191087d, this.f191089f, view, jLongValue, str, msgQuoteItem);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgMsgQuoteTo", "sourceTV click Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
