package pq3;

import com.tencent.mm.autogen.events.GetSnsObjectDetailEvent;
import com.tencent.mm.autogen.events.ReturnSnsObjectDetailEvent;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IEvent;
import dl.bs;

/* loaded from: classes4.dex */
public class i2 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public int f329963d;

    /* renamed from: e, reason: collision with root package name */
    public SnsInfo f329964e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f329965f;

    public i2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        GetSnsObjectDetailEvent getSnsObjectDetailEvent = (GetSnsObjectDetailEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetSnsObjectDetailListener", "GetSnsObjectDetailEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        } else if (getSnsObjectDetailEvent instanceof GetSnsObjectDetailEvent) {
            this.f329963d = getSnsObjectDetailEvent.f51757g.f213588a;
            this.f329964e = com.tencent.mm.plugin.sns.model.l4.ic().G1(this.f329963d);
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(this.f329963d);
            objArr[1] = Boolean.valueOf(this.f329964e == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetSnsObjectDetailListener", "LocalId:%s mSnsInfo is null?[%b]", objArr);
            SnsInfo snsInfo = this.f329964e;
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
            } else {
                SnsObject snsObjectF = s5.f(snsInfo);
                if (this.f329964e.field_snsId == 0) {
                    getSnsObjectDetailEvent.f51758h.f213669a = snsObjectF;
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetSnsObjectDetailListener", "[callback] local SnsObject not enable group, try request SnsObjectDetial", null);
                    com.tencent.mm.plugin.sns.model.p2 p2Var = new com.tencent.mm.plugin.sns.model.p2(this.f329964e.field_snsId);
                    rg0.j1.i();
                    rg0.j1.n().f345592b.a(210, this);
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(p2Var);
                    com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(new h2(this), false);
                    this.f329965f = e4Var;
                    e4Var.c(10000L, 10000L);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
                }
                z16 = true;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.GetSnsObjectDetailListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        return z16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetSnsObjectDetailListener", "dz:[onSceneEnd]errType:%d errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        this.f329965f.d();
        ReturnSnsObjectDetailEvent returnSnsObjectDetailEvent = new ReturnSnsObjectDetailEvent();
        bs bsVar = returnSnsObjectDetailEvent.f52058g;
        if (i16 == 0 && i17 == 0 && (n1Var instanceof com.tencent.mm.plugin.sns.model.p2)) {
            bsVar.f212437a = com.tencent.mm.plugin.sns.model.l4.Hb().t(((com.tencent.mm.plugin.sns.model.p2) n1Var).M());
            returnSnsObjectDetailEvent.e();
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        } else {
            bsVar.f212437a = null;
            returnSnsObjectDetailEvent.e();
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.GetSnsObjectDetailListener");
        }
    }
}
