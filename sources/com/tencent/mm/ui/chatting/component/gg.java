package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import dl.es;

/* loaded from: classes7.dex */
public class gg implements Runnable {

    /* renamed from: d */
    public final long f187438d;

    /* renamed from: e */
    public final String f187439e;

    /* renamed from: f */
    public final String f187440f;

    /* renamed from: g */
    public final /* synthetic */ hg f187441g;

    public gg(hg hgVar) {
        this.f187441g = hgVar;
        this.f187438d = hgVar.f187507a.getMsgId();
        this.f187439e = hgVar.f187507a.V0();
        this.f187440f = hgVar.f187508b;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f187439e;
        long j16 = this.f187438d;
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str, j16);
        com.tencent.mm.modelsimple.d1.L(this.f187441g.f187509c.f186947d.q().getString(R.string.b5s), "", i8VarCh, "");
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
        RevokeNativeMsgEvent revokeNativeMsgEvent = new RevokeNativeMsgEvent();
        es esVar = revokeNativeMsgEvent.f52061g;
        esVar.f212741a = j16;
        esVar.f212743c = str;
        esVar.f212742b = this.f187440f;
        revokeNativeMsgEvent.e();
    }
}
