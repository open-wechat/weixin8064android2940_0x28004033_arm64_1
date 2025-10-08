package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class vg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ wg f188251d;

    public vg(wg wgVar) {
        this.f188251d = wgVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        wg wgVar = this.f188251d;
        int intExtra = wgVar.f188304d.getIntExtra("key_quote_msg_target", 0);
        if (intExtra == 1 || intExtra == 2) {
            ((n8) ((hx4.k0) wgVar.f188309i.f186947d.f315255c.a(hx4.k0.class))).f187816e.T0(false, true);
        }
    }
}
