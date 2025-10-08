package tq4;

import wq4.hz;
import wq4.mg0;
import wq4.ng0;
import wq4.nh5;
import wq4.og0;

/* loaded from: classes8.dex */
public class ah extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final ng0 f366570a;

    public ah() {
        ng0 ng0Var = new ng0();
        this.f366570a = ng0Var;
        setUin(0);
        mg0 mg0Var = new mg0();
        ng0Var.f405636e = mg0Var;
        mg0Var.f404885d = new hz();
        ng0Var.f405635d = new og0();
    }

    @Override // tq4.mg
    public int getFuncId() {
        return pf.f366649a ? 784 : 722;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        ng0 ng0Var = this.f366570a;
        ng0Var.f405636e.setBaseRequest(qg.a(this));
        og0 og0Var = ng0Var.f405635d;
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.r0());
        og0Var.f406537d = nh5Var;
        setPassKey(ng0Var.f405635d.f406537d.f405660f.g());
        setReqPackControl(new zg(this, this));
        return ng0Var.toByteArray();
    }
}
