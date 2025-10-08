package com.tencent.mm.plugin.luckymoney.model;

import wq4.w63;
import wq4.x63;

/* loaded from: classes2.dex */
public final class f extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final String f136601m;

    /* renamed from: n, reason: collision with root package name */
    public final String f136602n;

    public f(String str, String str2) {
        this.f136601m = "";
        this.f136602n = "";
        w63 w63Var = new w63();
        x63 x63Var = new x63();
        this.f136602n = str;
        w63Var.f413187d = str;
        this.f136601m = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.cgiGetLuckymoneyFullCoverInfo", "[param] packet_id\uff1a " + str + " , mSendId: " + str2, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = w63Var;
        lVar.f66575b = x63Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getfullcoverinfo";
        lVar.f66577d = 13952;
        k(lVar.a());
    }
}
