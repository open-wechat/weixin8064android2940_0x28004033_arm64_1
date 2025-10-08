package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;

/* loaded from: classes7.dex */
public class sd implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ss f192385b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192386c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f192387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f192389f;

    public sd(nx4.c cVar, ss ssVar, com.tencent.mm.storage.i8 i8Var, View view, com.tencent.mm.storage.i8 i8Var2, MsgQuoteItem msgQuoteItem) {
        this.f192384a = cVar;
        this.f192385b = ssVar;
        this.f192386c = i8Var;
        this.f192387d = view;
        this.f192388e = i8Var2;
        this.f192389f = msgQuoteItem;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        if (i16 == 1010) {
            nx4.c cVar = this.f192384a;
            com.tencent.mm.storage.i8 i8Var = this.f192388e;
            if (i17 == 100) {
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e.setNeedShowVKBWhenResume(false);
                wd.e(this.f192384a, this.f192385b.f192431a, this.f192386c, this.f192387d, i8Var.getMsgId(), i8Var.V0(), this.f192389f, lw.l0.f301145e);
            } else if (i17 == 101) {
                Object objA = m45.d.a(intent, "kPartialQuoteContent");
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).k0(i8Var, objA instanceof wn4.e ? (wn4.e) objA : null);
            }
        }
    }
}
