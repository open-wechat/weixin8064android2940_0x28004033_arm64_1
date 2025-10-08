package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import wq4.mv5;
import wq4.qw5;
import wq4.rw5;

/* loaded from: classes4.dex */
public class p2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: m */
    public static final List f154806m = new Vector();

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154807d;

    /* renamed from: e */
    public final long f154808e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f154809f;

    /* renamed from: g */
    public boolean f154810g = false;

    /* renamed from: h */
    public com.tencent.mm.plugin.sns.storage.q1 f154811h = null;

    /* renamed from: i */
    public boolean f154812i = false;

    public p2(long j16) {
        this.f154808e = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qw5();
        lVar.f66575b = new rw5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsobjectdetail";
        lVar.f66577d = 210;
        lVar.f66578e = 101;
        lVar.f66579f = 1000000101;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154807d = oVarA;
        com.tencent.mm.modelbase.m mVar = oVarA.f66620a;
        ((qw5) mVar.f66594a).f408564d = j16;
        SnsMethodCalculate.markStartTimeMs("doGetNameList", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        ((qw5) mVar.f66594a).f408565e = 1;
        SnsMethodCalculate.markEndTimeMs("doGetNameList", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
    }

    public static boolean K(long j16) {
        SnsMethodCalculate.markStartTimeMs("addDetailReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        List list = f154806m;
        if (((Vector) list).contains(Long.valueOf(j16))) {
            SnsMethodCalculate.markEndTimeMs("addDetailReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
            return false;
        }
        ((Vector) list).add(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("addDetailReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        return true;
    }

    public boolean L(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkFeedForbidAccessWithResp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        boolean z16 = true;
        boolean z17 = i16 == 0 && i17 == 0;
        rw5 rw5Var = (rw5) this.f154807d.f66621b.f66604a;
        SnsObject snsObject = rw5Var.f409367d;
        int i18 = rw5Var.f409368e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectDetial", "checkFeedForbidAccessWithResp errType=%s, errCode=%s, CanNotSeeReason=%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        if ((!z17 && i18 == 0) || (snsObject != null && snsObject.Id != 0)) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("checkFeedForbidAccessWithResp", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        return z16;
    }

    public SnsObject M() {
        SnsMethodCalculate.markStartTimeMs("getRespSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        SnsObject snsObject = ((rw5) this.f154807d.f66621b.f66604a).f409367d;
        SnsMethodCalculate.markEndTimeMs("getRespSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        return snsObject;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        this.f154809f = u0Var;
        int iDispatch = dispatch(sVar, this.f154807d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        return 210;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        if (i17 != 0 || i18 != 0) {
            this.f154809f.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
            return;
        }
        rw5 rw5Var = (rw5) this.f154807d.f66621b.f66604a;
        SnsObject snsObject = rw5Var.f409367d;
        if (snsObject != null) {
            pw3.d1.f331405a.i("MicroMsg.NetSceneSnsObjectDetial", snsObject, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsObjectDetial", "snsdetail xml " + yy0.j1.f(snsObject.ObjectDesc), null);
            SnsObject snsObject2 = new SnsObject();
            try {
                snsObject2.parseFrom(snsObject.toByteArray());
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsObjectDetial", e16, "SnsObject parseFrom error", new Object[0]);
            }
            s5.p(snsObject2);
            Iterator<mv5> it = snsObject.CommentUserList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.j(snsObject.Id, it.next());
            }
        }
        this.f154809f.onSceneEnd(i17, i18, str, this);
        if (rw5Var.f409368e == 0) {
            SnsMethodCalculate.markStartTimeMs("removeDetailId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
            ((Vector) f154806m).remove(Long.valueOf(this.f154808e));
            SnsMethodCalculate.markEndTimeMs("removeDetailId", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectDetial");
    }
}
