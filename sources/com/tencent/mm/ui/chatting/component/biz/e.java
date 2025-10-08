package com.tencent.mm.ui.chatting.component.biz;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f187097d;

    public e(a aVar) {
        this.f187097d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f187097d;
        nx4.c cVar = aVar.f186947d;
        if (cVar == null) {
            return;
        }
        boolean z16 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).R;
        if (!aVar.f187075r || z16) {
            return;
        }
        cu0.r.j(aVar.f187066f);
    }
}
