package jz1;

import com.tencent.mm.sdk.platformtools.x8;
import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.nh5;
import wq4.w13;

/* loaded from: classes11.dex */
public class g extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final w13 f284838a = new w13();

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 733;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.r0());
        w13 w13Var = this.f284838a;
        w13Var.f413062g = nh5Var;
        w13Var.setBaseRequest(qg.a(this));
        setPassKey(w13Var.f413062g.f405660f.g());
        return w13Var.toByteArray();
    }
}
