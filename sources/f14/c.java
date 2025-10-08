package f14;

import com.tencent.mm.plugin.appbrand.jsapi.y4;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.bi;
import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.nh5;
import wq4.qf6;

/* loaded from: classes4.dex */
public class c extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final qf6 f225671a = new qf6();

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return y4.CTRL_INDEX;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.r0());
        qf6 qf6Var = this.f225671a;
        qf6Var.f408248g = nh5Var;
        qf6Var.setBaseRequest(qg.a(this));
        setPassKey(qf6Var.f408248g.f405660f.g());
        return qf6Var.toByteArray();
    }
}
