package com.tencent.mm.modelbase;

import tq4.bi;
import tq4.og;
import tq4.pg;
import wq4.lo3;

/* loaded from: classes9.dex */
public class o extends l1 {

    /* renamed from: a */
    public final m f66620a;

    /* renamed from: b */
    public final n f66621b;

    /* renamed from: c */
    public String f66622c;

    /* renamed from: d */
    public int f66623d;

    /* renamed from: e */
    public int f66624e = 0;

    /* renamed from: f */
    public int f66625f;

    /* renamed from: g */
    public final boolean f66626g;

    /* renamed from: h */
    public final boolean f66627h;

    /* renamed from: i */
    public final int f66628i;

    /* renamed from: j */
    public int f66629j;

    /* renamed from: k */
    public byte[] f66630k;

    public o(com.tencent.mm.protobuf.f fVar, com.tencent.mm.protobuf.f fVar2, String str, int i16, int i17, int i18, boolean z16, int i19, int i26, boolean z17, int i27, boolean z18, k kVar) {
        this.f66620a = null;
        this.f66621b = null;
        this.f66620a = new m(fVar, i16, i17, z16 && (fVar instanceof lo3), i26);
        this.f66621b = new n(fVar2, i18, z16);
        this.f66622c = str;
        this.f66623d = i16;
        this.f66625f = i19;
        this.f66626g = z17;
        this.f66628i = i27;
        this.f66629j = 0;
        this.f66630k = null;
        this.f66627h = z18;
    }

    public final com.tencent.mm.protobuf.f a() {
        return this.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public boolean getIsLongPolling() {
        return this.f66626g;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getLongPollingTimeout() {
        return this.f66628i;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getNewExtFlags() {
        return this.f66629j;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return this.f66624e;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f66620a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f66621b;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getTimeOut() {
        return this.f66625f;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public byte[] getTransHeader() {
        return this.f66630k;
    }

    @Override // com.tencent.mm.network.v0
    public final int getType() {
        return this.f66623d;
    }

    @Override // com.tencent.mm.network.v0
    public final String getUri() {
        return this.f66622c;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public boolean keepAlive() {
        return this.f66627h;
    }

    public void setRsaInfo(bi biVar) {
        this.f66620a.setRsaInfo(biVar);
    }
}
