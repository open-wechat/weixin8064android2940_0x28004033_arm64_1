package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class z6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d7 f68690d;

    public z6(d7 d7Var) {
        this.f68690d = d7Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        wq4.h hVar;
        g4Var.add(0, 1, 1, R.string.hh7);
        d7 d7Var = this.f68690d;
        if (!x8.K0(d7Var.f68424e.f68353J) && d7Var.f68424e.f68353J.equals(nt0.w1.s())) {
            wq4.d0 d0Var = d7Var.f68423d;
            if (d0Var.f396924q == 1 && d0Var.f396922o < d0Var.f396920m) {
                g4Var.d(2, d7Var.f68424e.getContext().getResources().getColor(R.color.f35373ac), d7Var.f68424e.getString(R.string.f45697x));
            }
        }
        int i16 = 4;
        if (!x8.K0(d7Var.f68424e.f68353J) && d7Var.f68424e.f68353J.equals(nt0.w1.s())) {
            wq4.d0 d0Var2 = d7Var.f68423d;
            if (d0Var2.f396924q == 1 && d0Var2.f396918h == 4) {
                g4Var.d(2, d7Var.f68424e.getContext().getResources().getColor(R.color.f35373ac), d7Var.f68424e.getString(R.string.f45697x));
            }
        }
        LinkedList linkedList = d7Var.f68423d.I;
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        for (wq4.h0 h0Var : d7Var.f68423d.I) {
            if (!x8.K0(h0Var.f400429d) && (hVar = h0Var.f400430e) != null && hVar.f400425d != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "add option :%s", h0Var.f400429d);
                g4Var.f(i16, h0Var.f400429d);
            }
            i16++;
        }
    }
}
