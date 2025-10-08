package com.tencent.mm.ui.chatting.component.biz;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f187124d;

    public s(t tVar) {
        this.f187124d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f187124d;
        tVar.f187125d.f187127a.dismiss();
        tVar.f187125d.f187128b.f187131f.b();
    }
}
