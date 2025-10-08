package com.tencent.mm.ui.chatting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class c4 {

    /* renamed from: a */
    public final nx4.c f186878a;

    public c4(nx4.c cVar, long[] jArr) {
        this.f186878a = cVar;
        cVar.f315264l.removeAllOptionMenu();
        cVar.f315264l.addTextOptionMenu(2, cVar.q().getString(R.string.ak4), new a4(this), null, com.tencent.mm.ui.xa.GREEN);
        hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
        ((com.tencent.mm.ui.chatting.adapter.k) wVar).V = new b4(this, wVar);
    }
}
