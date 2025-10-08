package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.config.RCSnsCmtEmoticonAutoLoad;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import tq4.ci;
import wq4.dm3;
import wq4.kc5;
import wq4.mv5;
import wq4.nh5;
import wq4.nx5;
import wq4.ox5;
import wq4.tv5;
import wq4.uu5;
import wq4.vu5;

/* loaded from: classes4.dex */
public class c3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: i */
    public static jx3.i f154327i;

    /* renamed from: d */
    public final String f154329d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f154330e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f154331f;

    /* renamed from: g */
    public final b3 f154332g = new b3(this);

    /* renamed from: h */
    public static final List f154326h = new LinkedList();

    /* renamed from: m */
    public static boolean f154328m = true;

    public c3(int i16) throws Throwable {
        this.f154329d = "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "NetSceneSnsSync %d", Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nx5();
        lVar.f66575b = new ox5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnssync";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX;
        lVar.f66578e = 102;
        lVar.f66579f = 1000000102;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154330e = oVarA;
        ((nx5) oVarA.f66620a.f66594a).f406107d = i16;
        this.f154329d = nt0.w1.s();
        if (f154328m) {
            SnsMethodCalculate.markStartTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.i();
            sb6.append(rg0.j1.u().h());
            sb6.append("ad_1100007");
            String string = sb6.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "filepath to list  " + string, null);
            byte[] bArrO = com.tencent.mm.vfs.w6.O(string, 0, -1);
            if (bArrO == null) {
                SnsMethodCalculate.markEndTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            } else {
                try {
                    f154327i = (jx3.i) new jx3.i().parseFrom(bArrO);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "fileToList " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                    if (f154327i == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "igNoreAbTestId parser error", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "igNoreAbTestId size " + f154327i.f284524d.size(), null);
                    }
                    SnsMethodCalculate.markEndTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e16, "", new Object[0]);
                    com.tencent.mm.vfs.w6.h(string);
                    SnsMethodCalculate.markEndTimeMs("fileToList", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                }
            }
            f154328m = false;
        }
    }

    public static void K(c3 c3Var, SnsObject snsObject) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        c3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("updateSyncDataCache", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        rg0.j1.u().d().w(68377, snsObject.Username);
        rg0.j1.u().d().w(68400, Integer.valueOf(snsObject.CreateTime));
        rg0.j1.u().d().w(68418, pw3.x0.t0(snsObject.Id));
        rg0.j1.u().d().w(68419, 0);
        rg0.j1.u().d().w(68420, 0);
        rg0.j1.u().d().w(68421, Integer.valueOf(snsObject.WeiShangFeedType));
        com.tencent.mm.plugin.sns.statistics.m0.a(1, pw3.x0.t0(snsObject.Id), 0);
        SnsMethodCalculate.markEndTimeMs("updateSyncDataCache", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
    }

    public static void L() {
        SnsMethodCalculate.markStartTimeMs("notifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        for (nt0.h8 h8Var : f154326h) {
            if (h8Var != null) {
                h8Var.i0();
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyListener", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0177 A[Catch: Exception -> 0x0226, TryCatch #3 {Exception -> 0x0226, blocks: (B:133:0x0131, B:135:0x0177, B:139:0x01ab, B:144:0x01d1, B:153:0x020a, B:148:0x01e0, B:150:0x01ea), top: B:181:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0222  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean R(wq4.vu5 r33) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.c3.R(wq4.vu5):boolean");
    }

    public final boolean M(vu5 vu5Var, uu5 uu5Var, long j16, long j17, String str, com.tencent.mm.sdk.platformtools.q3 q3Var) throws Exception {
        SnsMethodCalculate.markStartTimeMs("processAdCommentDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        com.tencent.mm.plugin.sns.storage.q1 q1VarO0 = l4.Qb().O0(j16, uu5Var.f411978s, uu5Var.f411970h);
        if (q1VarO0 == null) {
            SnsMethodCalculate.markEndTimeMs("processAdCommentDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            return true;
        }
        q1VarO0.D0();
        boolean zUpdate = l4.Qb().update(q1VarO0.systemRowid, q1VarO0);
        s5.n(j16, vu5Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", " setdel ad flag  " + zUpdate, null);
        SnsMethodCalculate.markEndTimeMs("processAdCommentDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return true;
    }

    public final boolean N(vu5 vu5Var, uu5 uu5Var, long j16, long j17, String str, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        SnsMethodCalculate.markStartTimeMs("processAdSnsDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = l4.Qb();
        String str2 = uu5Var.f411966d;
        r1VarQb.getClass();
        SnsMethodCalculate.markStartTimeMs("setCommentDeleted", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        StringBuilder sb6 = new StringBuilder(" update SnsComment set commentflag = 1 where snsID = ");
        sb6.append(j16);
        sb6.append(" and talker = '");
        x8.n(str2);
        sb6.append(str2);
        sb6.append("'");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentStorage", "set sns del  by username " + string, null);
        boolean zI = r1VarQb.f156381d.i("SnsComment", string);
        if (zI) {
            r1VarQb.doNotify();
        }
        SnsMethodCalculate.markEndTimeMs("setCommentDeleted", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "processAdSnsDelAction " + zI, null);
        s5.n(j16, vu5Var);
        SnsMethodCalculate.markEndTimeMs("processAdSnsDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return true;
    }

    public final boolean O(vu5 vu5Var, uu5 uu5Var, long j16, long j17, String str, com.tencent.mm.sdk.platformtools.q3 q3Var) throws Exception {
        SnsInfo snsInfoE1;
        SnsMethodCalculate.markStartTimeMs("processCommentDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        com.tencent.mm.plugin.sns.storage.q1 q1VarO0 = l4.Qb().O0(j16, uu5Var.f411975p, uu5Var.f411970h);
        if (q1VarO0 == null) {
            SnsMethodCalculate.markEndTimeMs("processCommentDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            return false;
        }
        q1VarO0.D0();
        boolean zUpdate = l4.Qb().update(q1VarO0.systemRowid, q1VarO0);
        int i16 = s5.f154916d;
        SnsMethodCalculate.markStartTimeMs("deleteComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "deleteComment", null);
        uu5 uu5Var2 = vu5Var.f412868f;
        if (uu5Var2.f411970h == 9 && (snsInfoE1 = l4.ic().e1(j16)) != null) {
            try {
                SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(snsInfoE1.field_attrBuf);
                snsObject.Id = j16;
                Iterator<mv5> it = snsObject.CommentUserList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    mv5 next = it.next();
                    if (next.f405210m == uu5Var2.f411975p && !x8.K0(next.f405204d)) {
                        if (next.f405204d.equals(uu5Var2.f411966d) || !next.f405204d.equals(nt0.w1.s())) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "commentUsername:%s, actionUsername:%s, removeComment:%s", next.f405204d, uu5Var2.f411966d, Integer.valueOf(next.f405210m));
                            snsObject.CommentUserList.remove(next);
                        } else if (next.f405204d.equals(nt0.w1.s())) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "commentUsername:%s, actionUsername:%s, markDeleteFlag:%s", next.f405204d, uu5Var2.f411966d, Integer.valueOf(next.f405210m));
                            next.f405216s = 1;
                        }
                    }
                }
                snsInfoE1.setAttrBuf(snsObject.toByteArray());
                l4.ic().t4(snsObject.Id, snsInfoE1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsInfoStorageLogic", e16, "", new Object[0]);
            }
            SnsMethodCalculate.markEndTimeMs("deleteComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        } else {
            SnsMethodCalculate.markEndTimeMs("deleteComment", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", " setdel flag  " + zUpdate, null);
        SnsMethodCalculate.markEndTimeMs("processCommentDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return true;
    }

    public final boolean P(vu5 vu5Var, uu5 uu5Var, long j16, long j17, String str, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        Object[] objArr;
        SnsMethodCalculate.markStartTimeMs("processGrabHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "processGrabHbAction clientId " + str + " snsId: " + j16 + " " + uu5Var.f411978s + " " + uu5Var.f411975p, null);
            objArr = null;
            try {
                if (l4.Qb().K1(j16, uu5Var.f411966d, uu5Var.f411972m, str)) {
                    SnsMethodCalculate.markEndTimeMs("processGrabHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                    return false;
                }
                uu5 uu5Var2 = vu5Var.f412869g;
                com.tencent.mm.plugin.sns.storage.q1 q1Var = new com.tencent.mm.plugin.sns.storage.q1();
                q1Var.field_snsID = j16;
                q1Var.field_parentID = j17;
                q1Var.field_createTime = uu5Var.f411972m;
                q1Var.field_talker = uu5Var.f411966d;
                q1Var.field_type = uu5Var.f411970h;
                q1Var.field_curActionBuf = uu5Var.toByteArray();
                q1Var.field_refActionBuf = uu5Var2.toByteArray();
                q1Var.field_clientId = str;
                q1Var.field_commentSvrID = uu5Var.f411975p;
                q1Var.field_msgRelevanceType = com.tencent.mm.plugin.sns.ui.widget.q2.f(uu5Var, uu5Var2);
                dm3 dm3Var = new dm3();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "curAction.HBBuffer " + uu5Var.f411979t, null);
                dm3Var.parseFrom(yy0.j1.d(uu5Var.f411979t));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "hbbuffer  " + dm3Var.f397436d, null);
                l4.Qb().insert(q1Var);
                SnsMethodCalculate.markEndTimeMs("processGrabHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                return true;
            } catch (Exception e16) {
                e = e16;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneNewSyncAlbum", "error processHbAction " + e.getMessage(), objArr);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e, "", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("processGrabHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                return false;
            }
        } catch (Exception e17) {
            e = e17;
            objArr = null;
        }
    }

    public final boolean Q(vu5 vu5Var, uu5 uu5Var, long j16, long j17, String str, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        Object[] objArr;
        SnsMethodCalculate.markStartTimeMs("processHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "processHbAction clientId " + str + " snsId: " + j16 + " " + uu5Var.f411978s + " " + uu5Var.f411975p, null);
            if (!uw3.h.c()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "passed because close lucky", null);
                SnsMethodCalculate.markEndTimeMs("processHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                return false;
            }
            objArr = null;
            try {
                if (l4.Qb().K1(j16, uu5Var.f411966d, uu5Var.f411972m, str)) {
                    SnsMethodCalculate.markEndTimeMs("processHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                    return false;
                }
                uu5 uu5Var2 = vu5Var.f412869g;
                com.tencent.mm.plugin.sns.storage.q1 q1Var = new com.tencent.mm.plugin.sns.storage.q1();
                q1Var.field_snsID = j16;
                q1Var.field_parentID = j17;
                q1Var.field_createTime = uu5Var.f411972m;
                q1Var.field_talker = uu5Var.f411966d;
                q1Var.field_type = uu5Var.f411970h;
                q1Var.field_curActionBuf = uu5Var.toByteArray();
                q1Var.field_refActionBuf = uu5Var2.toByteArray();
                q1Var.field_clientId = str;
                q1Var.field_commentSvrID = uu5Var.f411975p;
                q1Var.field_msgRelevanceType = com.tencent.mm.plugin.sns.ui.widget.q2.f(uu5Var, uu5Var2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "curAction.HBBuffer " + uu5Var.f411979t, null);
                s5.t(j16, vu5Var);
                SnsMethodCalculate.markStartTimeMs("notifyHbReward", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                for (nt0.h8 h8Var : f154326h) {
                    if (h8Var != null) {
                        h8Var.g0(j16);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("notifyHbReward", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                l4.Qb().insert(q1Var);
                SnsMethodCalculate.markEndTimeMs("processHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                return true;
            } catch (Exception e16) {
                e = e16;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneNewSyncAlbum", "error processHbAction " + e.getMessage(), objArr);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e, "", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("processHbAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                return false;
            }
        } catch (Exception e17) {
            e = e17;
            objArr = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(long j16, kc5 kc5Var, vu5 vu5Var) {
        String str;
        String str2;
        int i16;
        int i17;
        uu5 uu5Var;
        yp.p pVar;
        com.tencent.mm.plugin.sns.storage.q1 q1Var;
        uu5 uu5Var2;
        Object[] objArr;
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("processSnsAdAtCommentAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        if (k2.K(j16)) {
            k2 k2Var = new k2(j16, 2, kc5Var);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(k2Var);
        }
        try {
            uu5 uu5Var3 = vu5Var.f412868f;
            String str5 = vu5Var.f412870h;
            boolean z16 = x8.f182599a;
            if (str5 == null) {
                str5 = "";
            }
            try {
                long j17 = vu5Var.f412867e;
                int i18 = 0;
                try {
                    int iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsAdNotifyLimit"), 0);
                    i18 = 0;
                    int iO2 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsAdNotifyLikeTimeLimit"), 0);
                    i16 = 0;
                    try {
                        int iO3 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsAdNotifyCommentTimeLimit"), 0);
                        try {
                            if (kc5Var != null) {
                                try {
                                    Object[] objArr2 = new Object[6];
                                    i17 = 0;
                                    objArr2[0] = str5;
                                    objArr2[1] = Long.valueOf(j16);
                                    objArr2[2] = Long.valueOf(kc5Var.f403040i);
                                    objArr2[3] = Integer.valueOf(kc5Var.f403035d);
                                    objArr2[4] = Integer.valueOf(uu5Var3.f411975p);
                                    objArr2[5] = Integer.valueOf(iO);
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "processAdAtAction clientId %s, snsId %s, aid64 %s, aid %s, commentId %s, actionLimit %s", objArr2);
                                    if (kc5Var.f403040i == 0 && kc5Var.f403035d == 0) {
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 4);
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    i17 = 0;
                                    str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
                                    i16 = i17;
                                    str2 = "";
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e, str2, new Object[i16]);
                                    SnsMethodCalculate.markEndTimeMs("processSnsAdAtCommentAction", str);
                                }
                            } else {
                                i17 = 0;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "remindFriendsInfo is null!", null);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 3);
                            }
                            String str6 = str5;
                            if (l4.Qb().K1(j16, uu5Var3.f411966d, uu5Var3.f411972m, str6)) {
                                str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
                            } else {
                                uu5 uu5Var4 = vu5Var.f412869g;
                                com.tencent.mm.plugin.sns.storage.q1 q1Var2 = new com.tencent.mm.plugin.sns.storage.q1();
                                q1Var2.field_snsID = j16;
                                q1Var2.field_parentID = j17;
                                q1Var2.field_createTime = uu5Var3.f411972m;
                                q1Var2.field_talker = uu5Var3.f411966d;
                                q1Var2.field_type = uu5Var3.f411970h;
                                q1Var2.field_curActionBuf = uu5Var3.toByteArray();
                                q1Var2.field_refActionBuf = uu5Var4.toByteArray();
                                q1Var2.field_clientId = str6;
                                q1Var2.field_isSilence = com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var3.f411980u, 2) ? 1 : 0;
                                q1Var2.field_commentSvrID = uu5Var3.f411978s;
                                q1Var2.field_msgRelevanceType = com.tencent.mm.plugin.sns.ui.widget.q2.f(uu5Var3, uu5Var4);
                                if (l4.Ba().d1(j16)) {
                                    if (iO > 0 || iO2 > 0 || iO3 > 0) {
                                        str2 = "";
                                        q1Var = q1Var2;
                                        uu5Var = uu5Var3;
                                        objArr = 0;
                                        str3 = "pass comment ID ";
                                        str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
                                        try {
                                            if (!x.b(j16, vu5Var, iO, iO2, iO3, true)) {
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "check comment fail, pass comment ID " + q1Var.field_snsID + " " + q1Var.field_commentSvrID, null);
                                                SnsMethodCalculate.markEndTimeMs("processSnsAdAtCommentAction", str);
                                                return;
                                            }
                                            str4 = " ";
                                        } catch (Exception e17) {
                                            e = e17;
                                            i16 = 0;
                                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e, str2, new Object[i16]);
                                            SnsMethodCalculate.markEndTimeMs("processSnsAdAtCommentAction", str);
                                        }
                                    } else {
                                        uu5Var = uu5Var3;
                                        str4 = " ";
                                        str2 = "";
                                        objArr = 0;
                                        q1Var = q1Var2;
                                        str3 = "pass comment ID ";
                                        str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
                                    }
                                    pVar = objArr;
                                    if (!x.s(j16, vu5Var)) {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", str3 + q1Var.field_snsID + str4 + q1Var.field_commentSvrID, objArr);
                                        SnsMethodCalculate.markEndTimeMs("processSnsAdAtCommentAction", str);
                                        return;
                                    }
                                } else {
                                    uu5Var = uu5Var3;
                                    str2 = "";
                                    str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
                                    pVar = null;
                                    q1Var = q1Var2;
                                }
                                if (qy1.d.g().c(new RCSnsCmtEmoticonAutoLoad()) == 1) {
                                    uu5Var2 = uu5Var;
                                    if (!x8.L0(uu5Var2.f411982w)) {
                                        i16 = 0;
                                        try {
                                            if (uu5Var2.f411982w.get(0) != null) {
                                                EmojiInfo emojiInfoB = s5.b((tv5) uu5Var2.f411982w.get(0));
                                                if (com.tencent.mm.storage.r4.f().c().X1(emojiInfoB.field_md5) == null) {
                                                    com.tencent.mm.storage.r4.f().c().insert(emojiInfoB);
                                                    up.h.f374649a.e(emojiInfoB, pVar);
                                                }
                                            }
                                        } catch (Exception e18) {
                                            e = e18;
                                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e, str2, new Object[i16]);
                                            SnsMethodCalculate.markEndTimeMs("processSnsAdAtCommentAction", str);
                                        }
                                    }
                                    l4.Qb().insert(q1Var);
                                    l4.Qb().M1(j16, com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var2.f411980u, 2));
                                } else {
                                    uu5Var2 = uu5Var;
                                }
                                i16 = 0;
                                l4.Qb().insert(q1Var);
                                l4.Qb().M1(j16, com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var2.f411980u, 2));
                            }
                        } catch (Exception e19) {
                            e = e19;
                        }
                    } catch (Exception e26) {
                        e = e26;
                        str2 = "";
                        str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e, str2, new Object[i16]);
                        SnsMethodCalculate.markEndTimeMs("processSnsAdAtCommentAction", str);
                    }
                } catch (Exception e27) {
                    e = e27;
                    i16 = i18;
                }
            } catch (Exception e28) {
                e = e28;
                str2 = "";
                str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
            }
        } catch (Exception e29) {
            e = e29;
            str = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync";
            str2 = "";
        }
        SnsMethodCalculate.markEndTimeMs("processSnsAdAtCommentAction", str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:49|51|96|52|94|53|(3:55|92|56)(1:60)|(2:88|61)|(4:86|62|(1:64)|65)|77|90|78|(1:80)|84|85|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0097, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0098, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneNewSyncAlbum", "processSnsAdFeedsForceDelAction report exp=" + r14.toString() + ", snsId=" + r7, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0092 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #2 {all -> 0x0097, blocks: (B:78:0x008d, B:80:0x0092), top: B:90:0x008d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(long r14) {
        /*
            r13 = this;
            java.lang.String r0 = ", snsId="
            java.lang.String r1 = "MicroMsg.NetSceneNewSyncAlbum"
            java.lang.String r2 = "processSnsAdFeedsForceDelAction snsId="
            java.lang.String r3 = "processSnsAdFeedsForceDelAction"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.model.NetSceneSnsSync"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            r5 = 0
            r6 = 0
            java.lang.String r7 = pw3.x0.t0(r14)     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L68
            r8.append(r7)     // Catch: java.lang.Throwable -> L68
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r5)     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.plugin.sns.storage.v0 r8 = com.tencent.mm.plugin.sns.model.l4.Ba()     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.plugin.sns.storage.AdSnsInfo r8 = r8.x0(r14)     // Catch: java.lang.Throwable -> L68
            if (r8 == 0) goto L3a
            com.tencent.mm.plugin.sns.storage.ADInfo r9 = r8.getAdInfo()     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.plugin.sns.storage.ADXml r10 = r8.getAdXml()     // Catch: java.lang.Throwable -> L37
            goto L3c
        L37:
            r2 = move-exception
            r10 = r5
            goto L6f
        L3a:
            r9 = r5
            r10 = r9
        L3c:
            boolean r11 = bv3.n.d(r8)     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r12.<init>(r2)     // Catch: java.lang.Throwable -> L63
            r12.append(r7)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = ", delSucc="
            r12.append(r2)     // Catch: java.lang.Throwable -> L63
            r12.append(r11)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = ", adSnsInfo==null?"
            r12.append(r2)     // Catch: java.lang.Throwable -> L63
            if (r8 != 0) goto L58
            r6 = 1
        L58:
            r12.append(r6)     // Catch: java.lang.Throwable -> L63
            java.lang.String r2 = r12.toString()     // Catch: java.lang.Throwable -> L63
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r5)     // Catch: java.lang.Throwable -> L63
            goto L8c
        L63:
            r2 = move-exception
            r6 = r11
            goto L6f
        L66:
            r2 = move-exception
            goto L6f
        L68:
            r2 = move-exception
            goto L6d
        L6a:
            r2 = move-exception
            java.lang.String r7 = ""
        L6d:
            r9 = r5
            r10 = r9
        L6f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r11 = "processSnsAdFeedsForceDelAction exp="
            r8.<init>(r11)
            java.lang.String r2 = r2.toString()
            r8.append(r2)
            r8.append(r0)
            r8.append(r7)
            java.lang.String r2 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r5)
            r11 = r6
        L8c:
            r2 = 3
            pw3.b0.b(r2, r14, r9, r10)     // Catch: java.lang.Throwable -> L97
            if (r11 == 0) goto Lb4
            r2 = 4
            pw3.b0.b(r2, r14, r9, r10)     // Catch: java.lang.Throwable -> L97
            goto Lb4
        L97:
            r14 = move-exception
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r2 = "processSnsAdFeedsForceDelAction report exp="
            r15.<init>(r2)
            java.lang.String r14 = r14.toString()
            r15.append(r14)
            r15.append(r0)
            r15.append(r7)
            java.lang.String r14 = r15.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r14, r5)
        Lb4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.c3.T(long):void");
    }

    public final boolean U(vu5 vu5Var, uu5 uu5Var, long j16, long j17, String str, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        SnsMethodCalculate.markStartTimeMs("processSnsDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = l4.Qb();
        r1VarQb.getClass();
        SnsMethodCalculate.markStartTimeMs("updateSnsDel", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        String str2 = " update SnsComment set commentflag = 2 where snsID = " + j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentStorage", "set sns del " + str2, null);
        boolean zI = r1VarQb.f156381d.i("SnsComment", str2);
        if (zI) {
            r1VarQb.doNotify();
        }
        SnsMethodCalculate.markEndTimeMs("updateSnsDel", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        zy3.d dVar = ImproveDataUIC.f158985r;
        SnsMethodCalculate.markStartTimeMs("addDelayDeleteFeedId", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_delete_feed_resource, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.DataUIC", "addDelayDeleteFeedId:" + pw3.x0.s0(j16), null);
            SnsMethodCalculate.markStartTimeMs("access$getDelayDeleteFeedList$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            ArrayList arrayList = ImproveDataUIC.f158988u;
            SnsMethodCalculate.markEndTimeMs("access$getDelayDeleteFeedList$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            arrayList.add(Long.valueOf(j16));
            SnsMethodCalculate.markEndTimeMs("addDelayDeleteFeedId", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
        } else {
            SnsMethodCalculate.markEndTimeMs("addDelayDeleteFeedId", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "processSnsDelAction cmtRet:%b snsid:%s", Boolean.valueOf(zI), pw3.x0.t0(j16));
        SnsMethodCalculate.markEndTimeMs("processSnsDelAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        byte[] bArrA = dv0.e2.f216291a.a();
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrA);
        com.tencent.mm.modelbase.o oVar = this.f154330e;
        ((nx5) oVar.f66620a.f66594a).f406108e = nh5Var;
        this.f154331f = u0Var;
        int iDispatch = dispatch(sVar, oVar, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.protobuf.g gVar;
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        if (i17 != 0 || i18 != 0) {
            this.f154331f.onSceneEnd(i17, i18, str, this);
            SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            return;
        }
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        ox5 ox5Var = (ox5) oVar.f66621b.f66604a;
        LinkedList linkedList = ox5Var.f406872d.f396095e;
        if (linkedList == null || linkedList.size() <= 0) {
            nh5 nh5Var = ox5Var.f406874f;
            if (nh5Var != null && (gVar = nh5Var.f405660f) != null) {
                byte[] bArrC = ci.c(((nx5) oVar.f66620a.f66594a).f406108e.f405660f.g(), gVar.g());
                if (bArrC != null && bArrC.length > 0) {
                    dv0.e2.f216291a.d(bArrC, true);
                }
            }
            this.f154331f.onSceneEnd(i17, i18, str, this);
        } else {
            linkedList.size();
            b3 b3Var = this.f154332g;
            b3Var.getClass();
            SnsMethodCalculate.markStartTimeMs("delaWithCmdList", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler");
            b3Var.f154280a = linkedList;
            b3Var.f154281b.sendEmptyMessage(0);
            SnsMethodCalculate.markEndTimeMs("delaWithCmdList", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler");
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        SnsMethodCalculate.markStartTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        SnsMethodCalculate.markEndTimeMs("securityLimitCount", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        com.tencent.mm.modelbase.p1 p1Var = com.tencent.mm.modelbase.p1.EOk;
        SnsMethodCalculate.markEndTimeMs("securityVerificationChecked", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return p1Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        SnsMethodCalculate.markStartTimeMs("uniqueInNetsceneQueue", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        SnsMethodCalculate.markEndTimeMs("uniqueInNetsceneQueue", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        return true;
    }
}
