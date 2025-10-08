package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class vc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f192859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f192860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f192861f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f192862g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wc f192863h;

    public vc(wc wcVar, View view, long j16, String str, MsgQuoteItem msgQuoteItem) {
        this.f192863h = wcVar;
        this.f192859d = view;
        this.f192860e = j16;
        this.f192861f = str;
        this.f192862g = msgQuoteItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wc wcVar = this.f192863h;
        wd.e(wcVar.f192961e, wcVar.f192963g, wcVar.f192962f, this.f192859d, this.f192860e, this.f192861f, this.f192862g, lw.l0.f301144d);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMsgQuote$ChattingItemAppMsgMsgQuoteFrom$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
