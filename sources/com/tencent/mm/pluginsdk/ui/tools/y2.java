package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes10.dex */
public final class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181516d;

    public y2(FileSelectorUI fileSelectorUI) {
        this.f181516d = fileSelectorUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z1 z1Var = this.f181516d.f180935m;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        if (z1Var != null) {
            z1Var.n("");
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }
}
