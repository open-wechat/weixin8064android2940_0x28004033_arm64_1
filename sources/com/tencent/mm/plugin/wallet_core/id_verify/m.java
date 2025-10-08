package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f169396d;

    public m(o oVar) {
        this.f169396d = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "NetSceneTenpayBindBankcard dialog lOk", null);
        o oVar = this.f169396d;
        oVar.f390011b.d(new if4.a(oVar.f169429c, "1", oVar.f169430d.f200444c.getString("key_realname_sessionid")), true);
        rf4.y0.a(1);
    }
}
