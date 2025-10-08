package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes6.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f132835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f132836e;

    public h1(i1 i1Var, String str) {
        this.f132836e = i1Var;
        this.f132835d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        i1 i1Var = this.f132836e;
        yv2.u uVar = i1Var.f132840e.f132758n;
        if (uVar != null) {
            uVar.getGameTabWidget().e(i1Var.f132840e.f132759o, this.f132835d);
        }
    }
}
