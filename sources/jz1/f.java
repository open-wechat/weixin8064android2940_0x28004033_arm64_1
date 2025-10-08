package jz1;

import com.tencent.mm.modelbase.l1;
import tq4.og;
import tq4.pg;

/* loaded from: classes11.dex */
public final class f extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final g f284836a = new g();

    /* renamed from: b, reason: collision with root package name */
    public final h f284837b = new h();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f284836a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f284837b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 733;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/getbioconfigrsa";
    }
}
