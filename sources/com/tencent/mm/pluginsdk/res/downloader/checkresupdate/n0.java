package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.modelbase.l1;
import tq4.ah;
import tq4.bh;
import tq4.og;
import tq4.pf;
import tq4.pg;

/* loaded from: classes8.dex */
public class n0 extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final ah f179329a = new ah();

    /* renamed from: b, reason: collision with root package name */
    public final bh f179330b = new bh();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f179329a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f179330b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return pf.f366649a ? 784 : 722;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return pf.f366649a ? "/cgi-bin/micromsg-bin/secencryptcheckresupdate" : "/cgi-bin/micromsg-bin/encryptcheckresupdate";
    }
}
