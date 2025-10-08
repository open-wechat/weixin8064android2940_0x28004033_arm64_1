package rz0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.af3;
import wq4.nh5;

/* loaded from: classes11.dex */
public class x0 extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final af3 f351051a = new af3();

    @Override // tq4.mg
    public int getFuncId() {
        return v2helper.EMethodSetIosMicAbCheckOff;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.r0());
        af3 af3Var = this.f351051a;
        af3Var.f394733d = nh5Var;
        af3Var.setBaseRequest(qg.a(this));
        return af3Var.toByteArray();
    }
}
