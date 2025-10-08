package com.tencent.mm.plugin.remittance.model;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import nt0.g9;
import wq4.if4;
import wq4.lf4;

/* loaded from: classes9.dex */
public class h {

    /* renamed from: b */
    public static final h f147537b = new h();

    /* renamed from: a */
    public final lf4 f147538a = new lf4();

    public void a(String str, long j16, String str2, String str3, long j17) {
        if4 if4Var = new if4();
        if4Var.f401541h = str;
        if4Var.f401540g = str2;
        if4Var.f401538e = str3;
        if4Var.f401539f = j17;
        if4Var.f401537d = g9.p() + (1000 * j16);
        this.f147538a.f404022d.add(if4Var);
        b();
        new g(j16, if4Var).a();
    }

    public void b() {
        lf4 lf4Var = this.f147538a;
        try {
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2.USERINFO_WALLET_REMITTANCE_MSGCHECKTASKINFO_STRING_SYNC, Base64.encodeToString(lf4Var.toByteArray(), 0));
        } catch (Exception e16) {
            m2.n("MicroMsg.MsgCheckTaskMgr", e16, "", new Object[0]);
            lf4Var.f404022d.clear();
        }
    }
}
