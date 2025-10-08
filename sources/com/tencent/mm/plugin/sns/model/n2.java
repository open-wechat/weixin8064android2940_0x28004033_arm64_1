package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.mmdata.rpt.SnsCommentReportStruct;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import wq4.lv5;
import wq4.mv5;
import wq4.nh5;
import wq4.nv5;
import wq4.oh5;
import wq4.ov5;
import wq4.qz4;
import wq4.tv5;
import wq4.uu5;
import wq4.vu5;
import wq4.yw5;

/* loaded from: classes4.dex */
public class n2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154725d;

    /* renamed from: e, reason: collision with root package name */
    public final String f154726e;

    /* renamed from: f, reason: collision with root package name */
    public final int f154727f;

    /* renamed from: g, reason: collision with root package name */
    public final vu5 f154728g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154729h;

    /* renamed from: i, reason: collision with root package name */
    public SnsInfo f154730i;

    /* renamed from: m, reason: collision with root package name */
    public SnsObject f154731m;

    /* renamed from: n, reason: collision with root package name */
    public final int f154732n;

    /* renamed from: o, reason: collision with root package name */
    public final gx3.u0 f154733o;

    /* renamed from: p, reason: collision with root package name */
    public int f154734p;

    public n2(vu5 vu5Var, String str, int i16) {
        String strReplace;
        int i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nv5();
        lVar.f66575b = new ov5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnscomment";
        lVar.f66577d = 213;
        lVar.f66578e = 100;
        lVar.f66579f = 1000000100;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154725d = oVarA;
        nv5 nv5Var = (nv5) oVarA.f66620a.f66594a;
        nv5Var.f406064d = vu5Var;
        uu5 uu5Var = vu5Var.f412868f;
        SnsMethodCalculate.markStartTimeMs("buildClientCtxReportBuffer", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        try {
            lf0.g gVar = new lf0.g();
            gVar.o("comment_scene", i16 == 0 ? 1 : i16 == 1 ? 2 : 0);
            if (uu5Var != null) {
                int i18 = uu5Var.f411974o;
                if (i18 > 0) {
                    gVar.o("replytoCommentId", i18);
                } else {
                    long j16 = uu5Var.f411977r;
                    if (j16 > 0) {
                        gVar.p("replytoCommentId", j16);
                    }
                }
            }
            strReplace = gVar.toString().replace(",", ";");
            SnsMethodCalculate.markEndTimeMs("buildClientCtxReportBuffer", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        } catch (lf0.f unused) {
            SnsMethodCalculate.markEndTimeMs("buildClientCtxReportBuffer", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            strReplace = "";
        }
        nv5Var.f406069i = strReplace;
        HashMap map = lx3.b.f301288a;
        SnsMethodCalculate.markStartTimeMs("getCurrentState", "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
        HashMap map2 = lx3.b.f301288a;
        lx3.a aVar = (lx3.a) map2.get(2);
        SnsMethodCalculate.markEndTimeMs("getCurrentState", "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
        if (aVar != null) {
            int i19 = aVar.f301286a;
            int i26 = i19 & 4;
            if (i26 == 0 && (i19 & 8) == 0) {
                int i27 = i19 & 16;
                if (i27 == 0 && (i19 & 32) == 0) {
                    i17 = 0;
                } else {
                    i17 = i27 != 0 ? 4 : 5;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsComment", "has paste similar change flag, %d", Integer.valueOf(i17));
                }
            } else {
                i17 = i26 != 0 ? 2 : 3;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsComment", "has paste fully flag, %d", Integer.valueOf(i17));
            }
            nv5Var.f406067g = pw3.x0.i(i17, aVar.f301287b);
            SnsMethodCalculate.markStartTimeMs("resetStateByScene", "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
            map2.remove(2);
            SnsMethodCalculate.markEndTimeMs("resetStateByScene", "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
        }
        int i28 = vu5Var.f412868f.f411970h;
        this.f154727f = i28;
        this.f154728g = vu5Var;
        this.f154732n = i16;
        nv5Var.f406065e = str;
        this.f154726e = str;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.NetSceneSnsComment", "from:" + vu5Var.f412868f.f411966d + " to:" + vu5Var.f412868f.f411967e + " type:" + vu5Var.f412868f.f411970h, new Object[0]);
        this.f154733o = gx3.u0.f256913j.a();
        if (i28 == 1) {
            oz3.b0 b0Var = oz3.b0.f323496a;
            String feedId = pw3.x0.t0(vu5Var.f412866d);
            SnsMethodCalculate.markStartTimeMs("markFeedLike", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            kotlin.jvm.internal.o.g(feedId, "feedId");
            oz3.v vVar = oz3.b0.f323499d;
            if (vVar != null) {
                SnsMethodCalculate.markStartTimeMs("getFeedLikeMap", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
                SnsMethodCalculate.markEndTimeMs("getFeedLikeMap", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
                HashMap map3 = vVar.f323534d;
                if (map3 != null) {
                    Integer num = (Integer) map3.get(feedId);
                    map3.put(feedId, Integer.valueOf((num == null ? 0 : num).intValue() + 1));
                    Objects.toString(map3.get(feedId));
                    SnsMethodCalculate.markEndTimeMs("markFeedLike", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                    return;
                }
            }
            SnsMethodCalculate.markEndTimeMs("markFeedLike", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            return;
        }
        if (i28 == 2) {
            oz3.b0 b0Var2 = oz3.b0.f323496a;
            String feedId2 = pw3.x0.t0(vu5Var.f412866d);
            SnsMethodCalculate.markStartTimeMs("markFeedComment", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            kotlin.jvm.internal.o.g(feedId2, "feedId");
            oz3.v vVar2 = oz3.b0.f323499d;
            if (vVar2 != null) {
                SnsMethodCalculate.markStartTimeMs("getFeedCommentMap", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
                SnsMethodCalculate.markEndTimeMs("getFeedCommentMap", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
                HashMap map4 = vVar2.f323535e;
                if (map4 != null) {
                    Integer num2 = (Integer) map4.get(feedId2);
                    map4.put(feedId2, Integer.valueOf((num2 == null ? 0 : num2).intValue() + 1));
                    Objects.toString(map4.get(feedId2));
                    SnsMethodCalculate.markEndTimeMs("markFeedComment", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                    return;
                }
            }
            SnsMethodCalculate.markEndTimeMs("markFeedComment", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        }
    }

    public final void K(int i16) {
        SnsMethodCalculate.markStartTimeMs("report27790", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        gx3.u0 u0Var = this.f154733o;
        if (u0Var != null) {
            String strValueOf = String.valueOf(i16);
            u0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setCommentId", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
            kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
            u0Var.f256917c = strValueOf;
            SnsMethodCalculate.markEndTimeMs("setCommentId", "com.tencent.mm.plugin.sns.report.SnsInputAreaReporter");
            u0Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("report27790", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        AdSnsInfo adSnsInfoX0;
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        com.tencent.mm.plugin.sns.storage.a2 a2VarIc = l4.ic();
        vu5 vu5Var = this.f154728g;
        SnsInfo snsInfoE1 = a2VarIc.e1(vu5Var.f412866d);
        if (snsInfoE1 == null && (adSnsInfoX0 = l4.Ba().x0(vu5Var.f412866d)) != null) {
            snsInfoE1 = adSnsInfoX0.convertToSnsInfo();
        }
        com.tencent.mm.modelbase.o oVar = this.f154725d;
        if (snsInfoE1 != null) {
            try {
                SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(snsInfoE1.field_attrBuf);
                nh5 nh5Var = snsObject.ObjectOperations;
                if (nh5Var != null && nh5Var.f405661g) {
                    yw5 yw5Var = (yw5) new yw5().parseFrom(snsObject.ObjectOperations.f405660f.f181696a);
                    nv5 nv5Var = (nv5) oVar.f66620a.f66594a;
                    qz4 qz4Var = yw5Var.f415595h;
                    if (qz4Var != null) {
                        String str = String.format(Locale.US, "preloadLayerId=%d&preloadExpId=%d", Integer.valueOf(qz4Var.f408596d), Integer.valueOf(yw5Var.f415595h.f408597e));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsComment", "doScene(sight_autodownload) snsStatExt:%s", str);
                        oh5 oh5Var = new oh5();
                        oh5Var.f406577d = str;
                        oh5Var.f406578e = true;
                        nv5Var.f406066f = oh5Var;
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsComment", e16, "", new Object[0]);
            }
        }
        this.f154730i = snsInfoE1;
        this.f154729h = u0Var;
        int iDispatch = dispatch(sVar, oVar, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        return 213;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19;
        int i26;
        Object next;
        SnsInfo snsInfoE1;
        androidx.lifecycle.c1 c1VarA;
        androidx.lifecycle.c1 c1VarA2;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsComment", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        int i27 = this.f154727f;
        if (i27 == 2 || i27 == 8) {
            if (i17 == 0 && i18 == 0) {
                ov5 resp = (ov5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
                SnsMethodCalculate.markStartTimeMs("reportCommentPostSuccess", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                kotlin.jvm.internal.o.g(resp, "resp");
                SnsObject snsObject = resp.f406841d;
                if (snsObject == null) {
                    SnsMethodCalculate.markEndTimeMs("reportCommentPostSuccess", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                } else {
                    LinkedList<mv5> linkedList = snsObject.CommentUserList;
                    if (linkedList != null && (linkedList.isEmpty() ^ true)) {
                        LinkedList<mv5> CommentUserList = snsObject.CommentUserList;
                        kotlin.jvm.internal.o.f(CommentUserList, "CommentUserList");
                        Iterator<T> it = CommentUserList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (((mv5) next).f405210m == resp.f406843f) {
                                    break;
                                }
                            }
                        }
                        mv5 mv5Var = (mv5) next;
                        if (mv5Var == null) {
                            SnsMethodCalculate.markEndTimeMs("reportCommentPostSuccess", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                        } else {
                            SnsCommentReportStruct snsCommentReportStruct = new SnsCommentReportStruct();
                            snsCommentReportStruct.f57580d = snsCommentReportStruct.b("FeedId", pw3.x0.t0(snsObject.Id), true);
                            SnsMethodCalculate.markStartTimeMs("getCommentType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                            int i28 = mv5Var.f405222y;
                            int i29 = i28 != 1 ? i28 != 2 ? 1 : 3 : 2;
                            SnsMethodCalculate.markEndTimeMs("getCommentType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                            snsCommentReportStruct.f57582f = i29;
                            snsCommentReportStruct.f57583g = 1;
                            snsCommentReportStruct.f57581e = snsCommentReportStruct.b("CommentId", String.valueOf(mv5Var.f405210m), true);
                            LinkedList SnsEmojiInfo = mv5Var.f405218u;
                            kotlin.jvm.internal.o.f(SnsEmojiInfo, "SnsEmojiInfo");
                            if (!SnsEmojiInfo.isEmpty()) {
                                tv5 tv5Var = (tv5) mv5Var.f405218u.getFirst();
                                snsCommentReportStruct.f57585i = snsCommentReportStruct.b("EmojiMd5", tv5Var.f411099d, true);
                                snsCommentReportStruct.f57587k = tv5Var.f411101f;
                                snsCommentReportStruct.f57588l = tv5Var.f411102g;
                            } else {
                                LinkedList SnsCommentImageInfo = mv5Var.A;
                                kotlin.jvm.internal.o.f(SnsCommentImageInfo, "SnsCommentImageInfo");
                                if (!SnsCommentImageInfo.isEmpty()) {
                                    lv5 lv5Var = (lv5) mv5Var.A.getFirst();
                                    snsCommentReportStruct.f57586j = snsCommentReportStruct.b("MediaId", lv5Var.f404465t, true);
                                    snsCommentReportStruct.f57587k = lv5Var.f404454f;
                                    snsCommentReportStruct.f57588l = lv5Var.f404455g;
                                }
                            }
                            snsCommentReportStruct.k();
                            SnsMethodCalculate.markEndTimeMs("reportCommentPostSuccess", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("reportCommentPostSuccess", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
                    }
                }
            } else {
                if (i17 == 4) {
                    i19 = i18;
                    i26 = 3;
                } else {
                    i19 = i17;
                    i26 = 1;
                }
                com.tencent.mm.plugin.sns.ui.widget.o2.f161372a.e(this.f154728g, i19, i26);
            }
        }
        if (i17 == 0 && i18 == 0) {
            l4.Hb().x(this.f154728g.f412866d, this.f154727f, this.f154726e);
            SnsMethodCalculate.markStartTimeMs("mergeToDb", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            uu5 uu5Var = this.f154728g.f412868f;
            int i36 = uu5Var.f411970h;
            if (i36 == 1 || i36 == 2 || i36 == 3 || i36 == 5) {
                mv5 mv5Var2 = new mv5();
                mv5Var2.f405209i = uu5Var.f411972m;
                int i37 = uu5Var.f411970h;
                mv5Var2.f405207g = i37;
                mv5Var2.f405206f = uu5Var.f411971i;
                mv5Var2.f405204d = uu5Var.f411966d;
                mv5Var2.f405205e = uu5Var.f411968f;
                mv5Var2.f405208h = uu5Var.f411973n;
                mv5Var2.f405217t = uu5Var.f411980u;
                try {
                    ov5 ov5Var = (ov5) this.f154725d.f66621b.f66604a;
                    SnsObject snsObject2 = ov5Var.f406841d;
                    this.f154731m = snsObject2;
                    if (i37 == 1 || i37 == 5) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsComment", "snsComment:" + pw3.x0.t0(snsObject2.Id) + " " + yy0.j1.f(snsObject2.ObjectDesc) + " " + snsObject2.LikeUserList.size() + " " + snsObject2.CommentUserList.size(), null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsComment", "snsComment:" + pw3.x0.t0(snsObject2.Id) + " " + snsObject2.LikeUserList.size() + " " + snsObject2.CommentUserList.size(), null);
                    }
                    s5.p(snsObject2);
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA2 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    ((pz3.f) ((pz3.g) c1VarA2).C3(pz3.f.class)).W3(snsObject2.Id, kt4.b.f294021d);
                    K(ov5Var.f406843f);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsComment", e16, "", new Object[0]);
                }
                tw3.m.d(mv5Var2.f405208h);
                SnsMethodCalculate.markEndTimeMs("mergeToDb", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            } else {
                SnsMethodCalculate.markEndTimeMs("mergeToDb", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
            }
            l4.Hb().g();
        } else {
            this.f154734p = (int) x8.i1();
            l4.Hb().x(this.f154728g.f412866d, this.f154727f, this.f154726e);
            l4.Hb().k(this.f154728g.f412866d, this.f154727f, this.f154734p, ((ov5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f406842e);
            if (this.f154728g.f412868f.f411970h == 1 && (snsInfoE1 = l4.ic().e1(this.f154728g.f412866d)) != null) {
                snsInfoE1.setLikeFlag(0);
                l4.ic().s4(snsInfoE1);
                synchronized (ug0.k.f372755i) {
                    rg0.j1.b().c();
                    if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                        throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                    }
                    c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                }
                ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).W3(snsInfoE1.field_snsId, kt4.b.f294021d);
            }
        }
        this.f154729h.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsComment");
    }
}
