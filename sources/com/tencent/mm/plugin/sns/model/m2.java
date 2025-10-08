package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import wq4.dv5;
import wq4.ev5;

/* loaded from: classes4.dex */
public class m2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: i, reason: collision with root package name */
    public static final Vector f154710i = new Vector();

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154711d;

    /* renamed from: e, reason: collision with root package name */
    public final long f154712e;

    /* renamed from: f, reason: collision with root package name */
    public final int f154713f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f154714g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154715h;

    public m2(long j16, String str) {
        this.f154712e = 0L;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dv5();
        lVar.f66575b = new ev5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsclassifytimeline";
        lVar.f66577d = 601;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154711d = oVarA;
        this.f154712e = j16;
        this.f154713f = 2;
        dv5 dv5Var = (dv5) oVarA.f66620a.f66594a;
        dv5Var.f397696d = "";
        dv5Var.f397697e = j16;
        dv5Var.f397698f = str;
        dv5Var.f397699g = 1;
        pw3.x0.t0(j16);
    }

    public static synchronized boolean K(String str) {
        SnsMethodCalculate.markStartTimeMs("addTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        Vector vector = f154710i;
        if (vector.contains(str)) {
            SnsMethodCalculate.markEndTimeMs("addTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
            return false;
        }
        vector.add(str);
        SnsMethodCalculate.markEndTimeMs("addTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        return true;
    }

    public static synchronized boolean L(String str) {
        SnsMethodCalculate.markStartTimeMs("removeTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        f154710i.remove(str);
        SnsMethodCalculate.markEndTimeMs("removeTimeLineReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        this.f154715h = u0Var;
        int iDispatch = dispatch(sVar, this.f154711d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        return 601;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
        ev5 ev5Var = (ev5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (v0Var.getRespObj().getRetCode() != 207 && v0Var.getRespObj().getRetCode() != 0 && v0Var.getRespObj().getRetCode() != 212) {
            L("@__classify_timeline");
            this.f154715h.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
            return;
        }
        v0Var.getRespObj().getRetCode();
        int i19 = ev5Var.f398536g;
        pw3.x0.s0(this.f154712e);
        Iterator it = ev5Var.f398535f.iterator();
        while (it.hasNext()) {
            SnsObject snsObject = (SnsObject) it.next();
            SnsMethodCalculate.markStartTimeMs("objToSnsInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
            SnsInfo snsInfo = new SnsInfo();
            if (snsInfo.setContent(new String(snsObject.ObjectDesc.f405660f.g()))) {
                snsObject.ObjectDesc.d(new byte[0]);
                snsInfo.setUserName(snsObject.Username);
                snsInfo.setCreateTime(snsObject.CreateTime);
                snsInfo.setLikeFlag(snsObject.LikeFlag);
                snsInfo.setSnsId(snsObject.Id);
                snsInfo.setStringSeq(snsObject.Id);
                snsInfo.addSourceFlag(this.f154713f);
                try {
                    snsInfo.setAttrBuf(snsObject.toByteArray());
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsClassifyTimeLine", e16, "", new Object[0]);
                }
                TimeLineObject timeLine = snsInfo.getTimeLine();
                timeLine.UserName = snsObject.Username;
                snsInfo.setPravited(timeLine.Privated);
                snsInfo.setExtFlag();
                snsInfo.setTimeLine(timeLine);
                snsInfo.setTypeFlag(timeLine.ContentObj.f408747e);
                snsInfo.setSubTypeFlag(timeLine.ContentObj.f408751i);
                SnsMethodCalculate.markEndTimeMs("objToSnsInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
            } else {
                SnsMethodCalculate.markEndTimeMs("objToSnsInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
                snsInfo = null;
            }
            if (snsInfo != null) {
                this.f154714g.add(snsInfo);
            }
        }
        L("@__classify_timeline");
        this.f154715h.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsClassifyTimeLine");
    }
}
