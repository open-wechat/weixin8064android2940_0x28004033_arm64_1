package jz1;

import com.tencent.mm.sdk.platformtools.x8;
import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.jb5;
import wq4.nh5;

/* loaded from: classes4.dex */
public class i extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final jb5 f284840a = new jb5();

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 931;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.r0());
        jb5 jb5Var = this.f284840a;
        jb5Var.f402254h = nh5Var;
        jb5Var.setBaseRequest(qg.a(this));
        setPassKey(jb5Var.f402254h.f405660f.g());
        return jb5Var.toByteArray();
    }
}
