package com.tencent.mm.plugin.sns.model;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.kc5;
import wq4.mv5;
import wq4.nh5;
import wq4.oh5;
import wq4.pu5;
import wq4.qu5;
import wq4.ru5;

/* loaded from: classes4.dex */
public class k2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: h, reason: collision with root package name */
    public static final List f154586h = Collections.synchronizedList(new LinkedList());

    /* renamed from: i, reason: collision with root package name */
    public static final List f154587i = Collections.synchronizedList(new LinkedList());

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154588d;

    /* renamed from: e, reason: collision with root package name */
    public final long f154589e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154590f;

    /* renamed from: g, reason: collision with root package name */
    public final String f154591g;

    public k2(long j16, int i16, String str) throws Throwable {
        this.f154589e = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qu5();
        lVar.f66575b = new ru5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsadobjectdetail";
        lVar.f66577d = 683;
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().h());
        sb6.append("ad_detail_session");
        String string = sb6.toString();
        this.f154591g = string;
        int iF = pw3.x0.F();
        byte[] bArrO = com.tencent.mm.vfs.w6.O(string, 0, -1);
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154588d = oVarA;
        com.tencent.mm.modelbase.m mVar = oVarA.f66620a;
        com.tencent.mm.protobuf.f fVar = mVar.f66594a;
        ((qu5) fVar).f408506d = j16;
        ((qu5) fVar).f408508f = yy0.j1.a(bArrO);
        com.tencent.mm.protobuf.f fVar2 = mVar.f66594a;
        ((qu5) fVar2).f408507e = i16;
        ((qu5) fVar2).f408511i = iF;
        if (str != null && str.length() > 0) {
            ((qu5) mVar.f66594a).f408510h = yy0.j1.h(str, true);
        }
        qu5 qu5Var = (qu5) mVar.f66594a;
        if (qu5Var != null) {
            if (nr3.f3.e()) {
                qu5Var.f408515p = nr3.e.b();
            }
            String strF = qs3.j.f();
            if (!x8.K0(strF)) {
                qu5Var.f408516q = strF;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "the snsADObjectDetailRequest vangogh version is " + qu5Var.f408516q, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "SupportCapability is " + qu5Var.f408515p, null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 32);
        StringBuilder sb7 = new StringBuilder("NetSceneSnsAdObjectDetial, snsId=");
        sb7.append(pw3.x0.t0(j16));
        sb7.append(", scene=");
        sb7.append(i16);
        sb7.append(", buf is null?");
        sb7.append(bArrO == null);
        sb7.append(", syncBuf=");
        sb7.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", sb7.toString(), null);
    }

    public static boolean K(long j16) {
        SnsMethodCalculate.markStartTimeMs("addAtDetailReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        Long lValueOf = Long.valueOf(j16);
        List list = f154587i;
        if (list.contains(lValueOf)) {
            SnsMethodCalculate.markEndTimeMs("addAtDetailReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
            return false;
        }
        list.add(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("addAtDetailReq", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        return true;
    }

    public static boolean L(long j16) {
        SnsMethodCalculate.markStartTimeMs("removeAtDetailId", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        f154587i.remove(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("removeAtDetailId", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        return true;
    }

    public static boolean M(long j16) {
        SnsMethodCalculate.markStartTimeMs("removeDetialId", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        f154586h.remove(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("removeDetialId", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        this.f154590f = u0Var;
        int iDispatch = dispatch(sVar, this.f154588d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        return 683;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        byte[] bArrD;
        String str2;
        String str3;
        boolean z16;
        oh5 oh5Var;
        boolean zV;
        oh5 oh5Var2;
        SnsObject snsObject;
        SnsObject snsObject2;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
        String strT0 = pw3.x0.t0(this.f154589e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "onGYNetEnd, errType " + i17 + " errCode " + i18 + ", snsId=" + strT0, null);
        boolean z17 = true;
        if (i17 != 0 || i18 != 0) {
            if (i17 == 4 && i18 == 1 && (bArrD = yy0.j1.d(((ru5) this.f154588d.f66621b.f66604a).f409306e)) != null) {
                com.tencent.mm.vfs.w6.h(this.f154591g);
                com.tencent.mm.vfs.w6.T(this.f154591g, bArrD, 0, bArrD.length);
            }
            z17 = false;
        }
        if (!z17) {
            this.f154590f.onSceneEnd(i17, i18, str, this);
            if (((qu5) this.f154588d.f66620a.f66594a).f408507e == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 0);
            }
            M(this.f154589e);
            L(this.f154589e);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 27);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
            return;
        }
        byte[] bArrD2 = yy0.j1.d(((ru5) this.f154588d.f66621b.f66604a).f409306e);
        if (bArrD2 != null) {
            com.tencent.mm.vfs.w6.h(this.f154591g);
            com.tencent.mm.vfs.w6.T(this.f154591g, bArrD2, 0, bArrD2.length);
        }
        com.tencent.mm.modelbase.o oVar = this.f154588d;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        pu5 pu5Var = ((ru5) fVar).f409305d;
        nh5 nh5Var = ((ru5) fVar).f409308g;
        int i19 = ((qu5) oVar.f66620a.f66594a).f408507e;
        if (pu5Var != null) {
            str2 = "detail, isValid=";
            str3 = "detail, graySwitch=";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "snsdetail scene=" + i19 + ", snsXml=" + yy0.j1.f(pu5Var.f407656d.ObjectDesc), null);
            StringBuilder sb6 = new StringBuilder("adxml=");
            sb6.append(pu5Var.f407657e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", sb6.toString(), null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "dynamicData=" + yy0.j1.f(nh5Var), null);
        } else {
            str2 = "detail, isValid=";
            str3 = "detail, graySwitch=";
        }
        if (pu5Var != null && (snsObject2 = pu5Var.f407656d) != null && snsObject2.DeleteFlag > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", pw3.x0.t0(pu5Var.f407656d.Id) + " will remove by get detail ", null);
            M(this.f154589e);
            L(this.f154589e);
            bv3.n.c(pu5Var.f407656d.Id);
            mt3.u1.b(22, 1, 101);
            this.f154590f.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
            return;
        }
        if (pu5Var != null && (snsObject = pu5Var.f407656d) != null) {
            LinkedList<mv5> linkedList = snsObject.CommentUserList;
            int size = linkedList == null ? 0 : linkedList.size();
            LinkedList<mv5> linkedList2 = pu5Var.f407656d.LikeUserList;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "detail comment.size=" + size + " liked.size=" + (linkedList2 == null ? 0 : linkedList2.size()) + ", likeFlag=" + pu5Var.f407656d.LikeFlag + ", snsId=" + pw3.x0.t0(pu5Var.f407656d.Id), null);
        }
        if (i19 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "get atDetail %s", strT0);
            wq4.x4 x4Var = ((ru5) this.f154588d.f66621b.f66604a).f409309h;
            pu5 pu5Var2 = x4Var != null ? x4Var.f413981d : null;
            synchronized (x.f154994a) {
                try {
                    boolean z18 = x.h() == 1;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "atDetail, graySwitch=" + z18, null);
                    if (!z18 || pu5Var2 == null || (oh5Var2 = pu5Var2.f407659g) == null || TextUtils.isEmpty(yy0.j1.g(oh5Var2))) {
                        zV = false;
                    } else {
                        zV = x.v(x4Var);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "atDetail, isValid=" + zV, null);
                        if (zV) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1802, 4);
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1802, 5);
                        }
                    }
                    if (x4Var != null) {
                        int i26 = (!z18 || zV) ? z18 ? 2 : 0 : 1;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "recv at adInfoXml=" + yy0.j1.g(x4Var.f413982e) + ", replaceMode=" + i26, null);
                        x.q(x4Var, i26);
                        try {
                            AdSnsInfo adSnsInfoX0 = l4.Ba().x0(x4Var.f413981d.f407656d.Id);
                            if (adSnsInfoX0 != null) {
                                ADInfo atAdInfo = adSnsInfoX0.getAtAdInfo();
                                if (atAdInfo == null) {
                                    atAdInfo = adSnsInfoX0.getAdInfo();
                                }
                                qu3.x1.d(adSnsInfoX0.getTimeLine(), adSnsInfoX0.getAdXml(), atAdInfo, 3);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "preDownloadAdLandingPagesForAtMsg, id=" + strT0, null);
                                String str4 = adSnsInfoX0.field_adxml;
                                SnsMethodCalculate.markStartTimeMs("preDownloadAdLandingPagesForAtMsg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
                                if (x8.K0(str4)) {
                                    SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPagesForAtMsg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
                                } else {
                                    ((rd5.t0) rd5.t0.f344539d).g(new mx3.d1(atAdInfo, str4));
                                    SnsMethodCalculate.markEndTimeMs("preDownloadAdLandingPagesForAtMsg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper");
                                }
                            }
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsAdObjectDetial", "TimeLineAdPreloadHelper->checkPreloadAdResource exp=" + th6.toString(), null);
                            pw3.p.c("TimeLineAdPreloadHelper", th6);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsAdObjectDetial", "remindObject == null", null);
                    }
                } finally {
                }
            }
        } else {
            synchronized (x.f154994a) {
                try {
                    boolean z19 = x.h() == 1;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", str3 + z19, null);
                    String str5 = "";
                    if (!z19 || pu5Var == null || (oh5Var = pu5Var.f407659g) == null || TextUtils.isEmpty(yy0.j1.g(oh5Var))) {
                        z16 = false;
                    } else {
                        str5 = pu5Var.f407659g.f406577d;
                        z16 = x.z(pu5Var);
                        if (z16) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1802, 6);
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1802, 7);
                        }
                    }
                    int i27 = z19 ? 2 : 0;
                    if (z19 && !z16) {
                        i27 = 1;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", str2 + z16 + ", replaceMode=" + i27 + ", dynamicAdinfo=" + str5, null);
                    x.t(pu5Var, nh5Var, str5, i27);
                } finally {
                }
            }
        }
        this.f154590f.onSceneEnd(i17, i18, str, this);
        M(this.f154589e);
        L(this.f154589e);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsAdObjectDetial");
    }

    public k2(long j16, int i16, kc5 kc5Var) {
        this(j16, i16, "");
        ((qu5) this.f154588d.f66620a.f66594a).f408512m = kc5Var;
        if (kc5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsAdObjectDetial", "NetSceneSnsAdObjectDetial, remindFriendsInfo==null", null);
            return;
        }
        nh5 nh5Var = kc5Var.f403039h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsAdObjectDetial", "NetSceneSnsAdObjectDetial, scene=" + i16 + ", ADGroupId64=" + kc5Var.f403040i + ", ADGroupId=" + kc5Var.f403035d + ", extInfo=" + (nh5Var != null ? yy0.j1.f(nh5Var) : null), null);
    }
}
