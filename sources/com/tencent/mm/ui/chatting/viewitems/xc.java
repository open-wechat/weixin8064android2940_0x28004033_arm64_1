package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class xc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rc f193036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f193037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tc f193038f;

    public xc(tc tcVar, rc rcVar, nx4.c cVar) {
        this.f193038f = tcVar;
        this.f193036d = rcVar;
        this.f193037e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        rc rcVar = this.f193036d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            long jLongValue = ((Long) rcVar.f192268b.getTag(R.id.bon)).longValue();
            String str = (String) rcVar.f192268b.getTag(R.id.rfh);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", "sourceTV click msgId:%s", Long.valueOf(jLongValue));
            MsgQuoteItem msgQuoteItem = (MsgQuoteItem) rcVar.f192269c.getTag();
            if (rcVar.f192272f.getVisibility() == 0) {
                view = rcVar.f192272f;
            }
            wd.d(this.f193037e, this.f193036d, this.f193038f, view, jLongValue, str, msgQuoteItem);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgMsgQuoteFrom", "sourceTV click Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
