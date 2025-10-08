package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class va implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ wa f188242d;

    public va(wa waVar) {
        this.f188242d = waVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        wa waVar = this.f188242d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = waVar.f188296e.f187939u;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        waVar.f188296e.n0();
    }
}
