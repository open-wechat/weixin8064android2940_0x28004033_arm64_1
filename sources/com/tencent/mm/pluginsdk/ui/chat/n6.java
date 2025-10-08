package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes3.dex */
public final class n6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180118d;

    public n6(n7 n7Var) {
        this.f180118d = n7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f180118d.f180121c.getSizeAnimController().a(true);
    }
}
