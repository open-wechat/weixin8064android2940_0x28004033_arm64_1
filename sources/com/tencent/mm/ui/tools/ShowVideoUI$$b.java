package com.tencent.mm.ui.tools;

/* loaded from: classes3.dex */
public final /* synthetic */ class ShowVideoUI$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f196991d;

    public /* synthetic */ ShowVideoUI$$b(ShowVideoUI showVideoUI) {
        this.f196991d = showVideoUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        um0.r rVar = um0.r.f374280a;
        ShowVideoUI showVideoUI = this.f196991d;
        um0.q qVarA = rVar.a(showVideoUI.f196973g);
        showVideoUI.F.post(new da(showVideoUI, qVarA != null && ((i16 = qVarA.f374278c) == 6 || i16 == 7)));
    }
}
