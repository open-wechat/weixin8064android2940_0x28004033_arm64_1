package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.bf;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GenFingerPrintRsaKeyEvent f168726d;

    /* renamed from: e */
    public final /* synthetic */ d f168727e;

    public a(d dVar, GenFingerPrintRsaKeyEvent genFingerPrintRsaKeyEvent) {
        this.f168727e = dVar;
        this.f168726d = genFingerPrintRsaKeyEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.RegenFingerPrintRsaKey", "GenFingerPrintRsaKeyEvent callback", null);
        bf bfVar = this.f168726d.f51720h;
        d dVar = this.f168727e;
        if (bfVar != null && bfVar.f212416a) {
            m2.j("MicroMsg.RegenFingerPrintRsaKey", "GenFingerPrintRsaKeyEvent callback, result.isSuccess is true", null);
            dVar.a();
            c cVar = dVar.f168739c;
            if (cVar != null) {
                cVar.R0(bfVar.f212416a, bfVar.f212417b, bfVar.f212418c);
                return;
            }
            return;
        }
        if (bfVar == null || bfVar.f212416a) {
            m2.j("MicroMsg.RegenFingerPrintRsaKey", "GenFingerPrintRsaKeyEvent callback, result == null", null);
            return;
        }
        dVar.a();
        c cVar2 = dVar.f168739c;
        if (cVar2 != null) {
            cVar2.R0(bfVar.f212416a, bfVar.f212417b, bfVar.f212418c);
        }
        m2.e("MicroMsg.RegenFingerPrintRsaKey", "GenFingerPrintRsaKeyEvent callback, result.isSuccess is false", null);
    }
}
