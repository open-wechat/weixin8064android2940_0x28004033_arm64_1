package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class n1 extends ns4.e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f187803c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f187804d;

    public n1(g2 g2Var, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f187804d = g2Var;
        this.f187803c = aVar;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        com.tencent.mm.storage.i8 i8Var;
        ns4.e eVar = (ns4.e) bVar;
        g2 g2Var = this.f187804d;
        if (!com.tencent.mm.sdk.platformtools.x8.U0(g2Var.f186947d.g()) || g2Var.r0(g2Var.f186947d.g(), i16, i17, str) || (i8Var = eVar.f314067a) == null) {
            return;
        }
        i8Var.t1(i8Var.F | 128);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).Db(i8Var.P0(), i8Var);
        co.a.makeText(g2Var.f186947d.g(), g2Var.f186947d.q().getString(R.string.f48167g25), 0).show();
        if (this.f187803c.f181768a) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 24L, eVar.f314068b, true);
        }
    }
}
