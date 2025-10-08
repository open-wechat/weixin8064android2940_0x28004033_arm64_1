package com.tencent.mm.ui.chatting.adapter;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import qr.s0;
import rd5.t0;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f186804d;

    /* renamed from: e */
    public final /* synthetic */ int f186805e;

    /* renamed from: f */
    public final /* synthetic */ a0 f186806f;

    public s(a0 a0Var, w wVar, int i16) {
        this.f186806f = a0Var;
        this.f186804d = wVar;
        this.f186805e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f186804d.f186810a.endsWith("hd")) {
            return;
        }
        boolean z16 = true;
        if (!((t30.b) ((s0) n0.c(s0.class))).Ra(this.f186804d.f186811b, null)) {
            ((c30.i) ((d30.c0) n0.c(d30.c0.class))).getClass();
            if (c2.ya().N2(this.f186804d.f186811b.V0(), this.f186804d.f186811b.P0()).f66896u != 1) {
                z16 = false;
            }
        }
        if (z16) {
            ((c30.i) ((d30.c0) n0.c(d30.c0.class))).getClass();
            if (c2.ya().x0(this.f186804d.f186811b, R.drawable.bzt, 0, -1)) {
                vl1.x.f384279a.p(this.f186804d.f186811b.getMsgId());
                ((t0) t0.f344539d).B(new r(this));
            }
        }
    }
}
