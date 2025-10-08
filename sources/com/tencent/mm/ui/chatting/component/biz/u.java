package com.tencent.mm.ui.chatting.component.biz;

/* loaded from: classes7.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f187126d;

    public u(v vVar) {
        this.f187126d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f187126d;
        vVar.f187127a.dismiss();
        vVar.f187128b.f187131f.b();
    }
}
