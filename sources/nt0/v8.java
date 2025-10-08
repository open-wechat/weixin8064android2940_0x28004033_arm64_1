package nt0;

import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.nh5;
import wq4.rh3;

/* loaded from: classes4.dex */
public class v8 extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final rh3 f314510a = new rh3();

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return com.tencent.mm.plugin.appbrand.jsapi.y9.CTRL_INDEX;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.r0());
        rh3 rh3Var = this.f314510a;
        rh3Var.f409055f = nh5Var;
        rh3Var.setBaseRequest(qg.a(this));
        return rh3Var.toByteArray();
    }
}
