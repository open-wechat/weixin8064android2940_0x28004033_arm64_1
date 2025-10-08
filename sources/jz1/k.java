package jz1;

import com.tencent.mm.sdk.platformtools.x8;
import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.f74;
import wq4.jd;
import wq4.nh5;

/* loaded from: classes11.dex */
public class k extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final f74 f284842a = new f74();

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 12106;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.r0());
        jd jdVarA = qg.a(this);
        f74 f74Var = this.f284842a;
        f74Var.setBaseRequest(jdVarA);
        setPassKey(nh5Var.f405660f.g());
        return f74Var.toByteArray();
    }
}
