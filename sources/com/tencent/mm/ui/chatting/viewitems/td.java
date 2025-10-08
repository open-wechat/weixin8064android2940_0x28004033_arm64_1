package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;

/* loaded from: classes7.dex */
public class td implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192703a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ss f192704b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192705c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f192706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f192708f;

    public td(nx4.c cVar, ss ssVar, com.tencent.mm.storage.i8 i8Var, View view, com.tencent.mm.storage.i8 i8Var2, MsgQuoteItem msgQuoteItem) {
        this.f192703a = cVar;
        this.f192704b = ssVar;
        this.f192705c = i8Var;
        this.f192706d = view;
        this.f192707e = i8Var2;
        this.f192708f = msgQuoteItem;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        if (i16 == 1010) {
            nx4.c cVar = this.f192703a;
            com.tencent.mm.storage.i8 i8Var = this.f192707e;
            if (i17 == 100) {
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e.setNeedShowVKBWhenResume(false);
                wd.e(this.f192703a, this.f192704b.f192431a, this.f192705c, this.f192706d, i8Var.getMsgId(), i8Var.V0(), this.f192708f, lw.l0.f301145e);
            } else if (i17 == 101) {
                Object objA = m45.d.a(intent, "kPartialQuoteContent");
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).k0(i8Var, objA instanceof wn4.e ? (wn4.e) objA : null);
            }
        }
    }
}
