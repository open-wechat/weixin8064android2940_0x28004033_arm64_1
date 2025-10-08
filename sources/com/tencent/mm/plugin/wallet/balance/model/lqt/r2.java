package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.autogen.events.WCPayLqtSaveFetchUIShowDialogEvent;
import wq4.jz4;

/* loaded from: classes10.dex */
public class r2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f167687a;

    public r2(v2 v2Var) {
        this.f167687a = v2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jz4 jz4Var = (jz4) obj;
        v2 v2Var = this.f167687a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "%s pre redeem finish: %s", Integer.valueOf(v2Var.hashCode()), jz4Var);
        v2Var.f167703b.hideLoading();
        e65.b bVarB = e65.u.b();
        v2Var.f167713l = bVarB;
        bVarB.b();
        v2Var.f167708g = jz4Var.f402767f;
        if (jz4Var.f402765d != 0) {
            return null;
        }
        if (jz4Var.f402768g == null) {
            v2Var.a();
            return null;
        }
        WCPayLqtSaveFetchUIShowDialogEvent wCPayLqtSaveFetchUIShowDialogEvent = new WCPayLqtSaveFetchUIShowDialogEvent();
        wCPayLqtSaveFetchUIShowDialogEvent.f52289g.f212271c = jz4Var.f402768g;
        wCPayLqtSaveFetchUIShowDialogEvent.e();
        return null;
    }
}
