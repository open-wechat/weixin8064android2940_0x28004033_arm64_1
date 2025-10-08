package dv0;

import tq4.og;
import tq4.pg;
import wq4.nh5;
import wq4.wb;

/* loaded from: classes11.dex */
public class a0 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final y f216235a;

    /* renamed from: b, reason: collision with root package name */
    public final z f216236b;

    /* renamed from: c, reason: collision with root package name */
    public final int f216237c;

    /* renamed from: d, reason: collision with root package name */
    public final String f216238d;

    public a0(int i16, String str, int i17, nh5 nh5Var, byte[] bArr) {
        y yVar = new y();
        this.f216235a = yVar;
        this.f216236b = new z();
        this.f216237c = i16;
        this.f216238d = str;
        yVar.f216457b = i16;
        yVar.f216458c = bArr;
        wb wbVar = yVar.f216456a;
        wbVar.f413258d = i17;
        wbVar.f413259e = nh5Var;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public boolean getIsUserCmd() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f216235a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f216236b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return this.f216237c;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return this.f216238d;
    }
}
