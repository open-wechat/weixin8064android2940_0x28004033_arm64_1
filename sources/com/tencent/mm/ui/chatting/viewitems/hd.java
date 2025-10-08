package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class hd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f191389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f191390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f191391f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f191392g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ id f191393h;

    public hd(id idVar, View view, long j16, String str, MsgQuoteItem msgQuoteItem) {
        this.f191393h = idVar;
        this.f191389d = view;
        this.f191390e = j16;
        this.f191391f = str;
        this.f191392g = msgQuoteItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        id idVar = this.f191393h;
        wd.e(idVar.f191484e, idVar.f191486g, idVar.f191485f, this.f191389d, this.f191390e, this.f191391f, this.f191392g, lw.l0.f301144d);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteTo$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
