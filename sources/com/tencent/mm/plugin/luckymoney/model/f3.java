package com.tencent.mm.plugin.luckymoney.model;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import nt0.g9;
import wq4.ka5;

/* loaded from: classes10.dex */
public class f3 implements Handler.Callback {

    /* renamed from: d */
    public final /* synthetic */ ka5 f136615d;

    /* renamed from: e */
    public final /* synthetic */ rn0.q f136616e;

    /* renamed from: f */
    public final /* synthetic */ h3 f136617f;

    public f3(h3 h3Var, ka5 ka5Var, rn0.q qVar) {
        this.f136617f = h3Var;
        this.f136615d = ka5Var;
        this.f136616e = qVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePreview", "download finish: %s", Integer.valueOf(message.arg1));
        if (message.arg1 == 3) {
            p3.b();
            p3.d();
            ka5 ka5Var = this.f136615d;
            String str = ka5Var.f403004d;
            i8 i8Var = new i8();
            i8Var.g1(str);
            i8Var.C1(2);
            i8Var.G1("1@fackuser");
            i8Var.h1(g9.o("1@fackuser"));
            i8Var.p1(0);
            i8Var.setType(436207665);
            long jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
            rf4.k1 k1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().G0(this.f136616e.f347465p1);
            if (k1VarG0 != null) {
                k1VarG0.field_hbType = 0;
                k1VarG0.field_hbStatus = 0;
                k1VarG0.field_receiveStatus = 0;
                k1VarG0.field_receiveAmount = 0L;
                ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().replace(k1VarG0);
            }
            ((HashMap) i13.g.f266207c).put(Long.valueOf(jKa), ka5Var);
            qm4.e eVar = p3.f136835a;
            if (eVar != null) {
                ((pb0.q2) eVar).f326316a.onCompletion();
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f136617f.f136681a;
            if (r3Var != null) {
                r3Var.dismiss();
            }
        }
        return false;
    }
}
