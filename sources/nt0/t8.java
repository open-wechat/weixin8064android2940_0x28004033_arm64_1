package nt0;

import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.lh3;
import wq4.nh5;

/* loaded from: classes4.dex */
public class t8 extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final lh3 f314474a = new lh3();

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 616;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.r0());
        lh3 lh3Var = this.f314474a;
        lh3Var.f404063f = nh5Var;
        lh3Var.setBaseRequest(qg.a(this));
        return lh3Var.toByteArray();
    }
}
