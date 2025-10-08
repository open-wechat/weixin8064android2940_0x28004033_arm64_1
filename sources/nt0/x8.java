package nt0;

import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.kl6;
import wq4.nh5;

/* loaded from: classes8.dex */
public class x8 extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final kl6 f314544a = new kl6();

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 617;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.r0());
        kl6 kl6Var = this.f314544a;
        kl6Var.f403239h = nh5Var;
        kl6Var.setBaseRequest(qg.a(this));
        return kl6Var.toByteArray();
    }
}
