package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.l75;

/* loaded from: classes10.dex */
public class o3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f169435d;

    public o3(p3 p3Var) {
        this.f169435d = p3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        l75 l75Var;
        p3 p3Var = this.f169435d;
        if ((x8.K0((String) p3Var.f169440d.getValue()) || x8.K0((String) p3Var.f169443g.getValue()) || (l75Var = (l75) p3Var.f169442f.getValue()) == null || (l75Var.f403826m && x8.K0((String) p3Var.f169456w.getValue())) || ((l75Var.f403822f && x8.K0((String) p3Var.f169445i.getValue()) && x8.K0((String) p3Var.f169446m.getValue()) && x8.K0((String) p3Var.f169447n.getValue()) && x8.K0((String) p3Var.f169449p.getValue())) || ((l75Var.f403821e && p3Var.f169450q.getValue() == null) || ((l75Var.f403824h && p3Var.f169454u.getValue() == null) || ((l75Var.f403823g && x8.K0((String) p3Var.f169453t.getValue())) || ((l75Var.f403827n && x8.K0((String) p3Var.f169452s.getValue())) || ((l75Var.f403825i && x8.K0((String) p3Var.f169455v.getValue())) || (l75Var.f403828o && x8.K0((String) p3Var.f169458y.getValue()))))))))) ? false : true) {
            p3Var.f169451r.setValue(Boolean.TRUE);
        } else {
            p3Var.f169451r.setValue(Boolean.FALSE);
        }
    }
}
