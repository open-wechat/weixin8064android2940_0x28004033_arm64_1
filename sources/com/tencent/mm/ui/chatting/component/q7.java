package com.tencent.mm.ui.chatting.component;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class q7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f187998e;

    public q7(com.tencent.mm.storage.i8 i8Var, nx4.c cVar) {
        this.f187997d = i8Var;
        this.f187998e = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.f187997d);
        nx4.c cVar = this.f187998e;
        com.tencent.mm.ui.chatting.t3.d(cVar.g(), linkedList, ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187076s || cVar.A(), cVar.v(), null);
    }
}
