package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f190030d;

    public v(w wVar) {
        this.f190030d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f190030d;
        c0 c0Var = wVar.f190035e;
        ox4.f fVar = c0Var.f189997f;
        if (fVar != null) {
            fVar.A(wVar.f190034d, c0Var.f190000i.size());
        }
    }
}
