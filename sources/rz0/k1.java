package rz0;

import com.tencent.wxmm.v2helper;
import tq4.og;
import tq4.pg;

/* loaded from: classes11.dex */
public class k1 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f350949a = new x0();

    /* renamed from: b, reason: collision with root package name */
    public final y0 f350950b = new y0();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f350949a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f350950b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return v2helper.EMethodSetIosMicAbCheckOff;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/getsuggestalias";
    }
}
