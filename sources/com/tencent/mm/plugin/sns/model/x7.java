package com.tencent.mm.plugin.sns.model;

import android.util.Pair;
import com.tencent.mm.autogen.events.SnsPostFailEvent;
import com.tencent.mm.autogen.events.SnsRemuxTaskEvent;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import dl.nw;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import wq4.e74;
import wq4.j14;
import wq4.q84;
import wq4.r84;
import wq4.t84;

/* loaded from: classes4.dex */
public class x7 implements cw3.n0 {

    /* renamed from: h */
    public static int f155010h;

    /* renamed from: i */
    public static final String f155011i;

    /* renamed from: a */
    public String f155012a = "";

    /* renamed from: b */
    public r2 f155013b = null;

    /* renamed from: c */
    public boolean f155014c = false;

    /* renamed from: d */
    public LinkedList f155015d;

    /* renamed from: e */
    public final Set f155016e;

    /* renamed from: f */
    public jx3.v f155017f;

    /* renamed from: g */
    public final y3 f155018g;

    static {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().h());
        sb6.append("rangeCache.data");
        f155011i = sb6.toString();
    }

    public x7() throws Throwable {
        HashSet hashSet = new HashSet();
        this.f155016e = hashSet;
        hashSet.add(new y7(this));
        this.f155017f = new jx3.v();
        this.f155018g = new d8(this);
        SnsMethodCalculate.markStartTimeMs("restoreRangeCache", "com.tencent.mm.plugin.sns.model.UploadManager");
        String str = f155011i;
        byte[] bArrO = com.tencent.mm.vfs.w6.O(str, 0, -1);
        if (bArrO == null) {
            SnsMethodCalculate.markEndTimeMs("restoreRangeCache", "com.tencent.mm.plugin.sns.model.UploadManager");
            return;
        }
        try {
            this.f155017f = (jx3.v) new jx3.v().parseFrom(bArrO);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UploadManager", e16, "", new Object[0]);
            com.tencent.mm.vfs.w6.h(str);
        }
        SnsMethodCalculate.markEndTimeMs("restoreRangeCache", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0be5  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0a3d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0427 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.tencent.mm.plugin.sns.model.x7 r48, com.tencent.mm.plugin.sns.storage.SnsInfo r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3136
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.x7.a(com.tencent.mm.plugin.sns.model.x7, com.tencent.mm.plugin.sns.storage.SnsInfo):boolean");
    }

    public void b(e8 e8Var) {
        SnsMethodCalculate.markStartTimeMs("addUploadEndListener", "com.tencent.mm.plugin.sns.model.UploadManager");
        ((HashSet) this.f155016e).add(e8Var);
        int i16 = f155010h + 1;
        f155010h = i16;
        if (i16 > 1) {
            SnsMethodCalculate.markEndTimeMs("addUploadEndListener", "com.tencent.mm.plugin.sns.model.UploadManager");
        } else {
            SnsMethodCalculate.markEndTimeMs("addUploadEndListener", "com.tencent.mm.plugin.sns.model.UploadManager");
        }
    }

    public void c(SnsInfo snsInfo) {
        r84 r84Var;
        LinkedList linkedList;
        int iIntValue;
        SnsMethodCalculate.markStartTimeMs("cancelPost", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("cancelPost", "com.tencent.mm.plugin.sns.model.UploadManager");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "cancel snsinfo " + snsInfo.getLocalid(), null);
        try {
            r84Var = (r84) new r84().parseFrom(snsInfo.getPostBuf());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "error to parser postinfo in canPost " + snsInfo.getLocalid(), null);
            m(snsInfo, 2, "mediaPostInfo parser error " + e16.getMessage());
            r84Var = null;
        }
        if (r84Var != null && (linkedList = r84Var.f408859h) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                j14 j14Var = (j14) it.next();
                i4 i4VarHb = l4.Hb();
                int i16 = j14Var.f402033d;
                synchronized (i4VarHb) {
                    SnsMethodCalculate.markStartTimeMs("getSceneHashCodeByUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                    if (((HashMap) i4VarHb.f154536g).containsKey(Integer.valueOf(i16))) {
                        iIntValue = ((Integer) ((HashMap) i4VarHb.f154536g).get(Integer.valueOf(i16))).intValue();
                        SnsMethodCalculate.markEndTimeMs("getSceneHashCodeByUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("getSceneHashCodeByUploadId", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                        iIntValue = -1;
                    }
                }
                i4 i4VarHb2 = l4.Hb();
                int i17 = j14Var.f402033d;
                synchronized (i4VarHb2) {
                    SnsMethodCalculate.markStartTimeMs("removeReleationUploadScene", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                    ((HashMap) i4VarHb2.f154536g).remove(Integer.valueOf(i17));
                    SnsMethodCalculate.markEndTimeMs("removeReleationUploadScene", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "cancel upload %d", Integer.valueOf(iIntValue));
                if (snsInfo.field_type != 15 && iIntValue >= 0) {
                    rg0.j1.i();
                    rg0.j1.n().f345592b.c(iIntValue);
                    l4.Hb().C(j14Var.f402033d);
                }
            }
        }
        if (l4.Hb().r(snsInfo.localid) && this.f155013b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "cancel post", null);
            r2 r2Var = this.f155013b;
            r2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setDel", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
            r2Var.f154872m = true;
            SnsMethodCalculate.markEndTimeMs("setDel", "com.tencent.mm.plugin.sns.model.NetSceneSnsPost");
            rg0.j1.i();
            rg0.j1.n().f345592b.d(this.f155013b);
            l4.Hb().B(snsInfo.localid);
        }
        SnsInfo snsInfoG1 = l4.ic().G1(snsInfo.localid);
        if (snsInfoG1 != null && snsInfoG1.field_snsId != 0) {
            l4.Hb().c(snsInfoG1.field_snsId);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new q2(snsInfoG1.field_snsId, 1));
        }
        l4.ic().S0(snsInfo.localid);
        if (snsInfo.getTypeFlag() == 21) {
            uw3.h.a().d();
        }
        snsInfo.getLocalid();
        SnsPostFailEvent snsPostFailEvent = new SnsPostFailEvent();
        snsPostFailEvent.f52168g.f213194a = snsInfo.localid;
        snsPostFailEvent.e();
        SnsMethodCalculate.markEndTimeMs("cancelPost", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("checkPostInUI", "com.tencent.mm.plugin.sns.model.UploadManager");
        StringBuilder sb6 = new StringBuilder("checkPostInUI: stack=");
        boolean z16 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", sb6.toString(), null);
        l4.sd().postDelayed(new z7(this), 1000L);
        SnsMethodCalculate.markEndTimeMs("checkPostInUI", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public int e(int i16) {
        SnsMethodCalculate.markStartTimeMs("convertTypeToMedia", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (i16 == 1) {
            SnsMethodCalculate.markEndTimeMs("convertTypeToMedia", "com.tencent.mm.plugin.sns.model.UploadManager");
            return 1;
        }
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("convertTypeToMedia", "com.tencent.mm.plugin.sns.model.UploadManager");
            return 2;
        }
        if (i16 == 3) {
            SnsMethodCalculate.markEndTimeMs("convertTypeToMedia", "com.tencent.mm.plugin.sns.model.UploadManager");
            return 3;
        }
        if (i16 == 4) {
            SnsMethodCalculate.markEndTimeMs("convertTypeToMedia", "com.tencent.mm.plugin.sns.model.UploadManager");
            return 4;
        }
        if (i16 == 76 || i16 == 92) {
            SnsMethodCalculate.markEndTimeMs("convertTypeToMedia", "com.tencent.mm.plugin.sns.model.UploadManager");
            return 5;
        }
        SnsMethodCalculate.markEndTimeMs("convertTypeToMedia", "com.tencent.mm.plugin.sns.model.UploadManager");
        return -1;
    }

    public final g8 f(String str, int i16, boolean z16) throws Throwable {
        String str2;
        String str3;
        int iN;
        SnsMethodCalculate.markStartTimeMs("doUploadSight", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "uploading depend localMediaId can not get the media doUploadSight", null);
            g8 g8Var = g8.STATE_ERROR;
            SnsMethodCalculate.markEndTimeMs("doUploadSight", "com.tencent.mm.plugin.sns.model.UploadManager");
            return g8Var;
        }
        com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = l4.mc().J1(i16);
        try {
            t84 t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "state " + t84Var.f410560n + " doUploadSight, serverErr:" + t84Var.f410565s, null);
            if (pw3.x0.F0(t84Var)) {
                g8 g8Var2 = g8.STATE_ERROR;
                SnsMethodCalculate.markEndTimeMs("doUploadSight", "com.tencent.mm.plugin.sns.model.UploadManager");
                return g8Var2;
            }
            if (com.tencent.mm.vfs.w6.l(t84Var.f410566t) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "path not fileexist  " + t84Var.f410566t, null);
                g8 g8Var3 = g8.STATE_ERROR;
                SnsMethodCalculate.markEndTimeMs("doUploadSight", "com.tencent.mm.plugin.sns.model.UploadManager");
                return g8Var3;
            }
            if (com.tencent.mm.vfs.w6.l(t84Var.f410567u) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "thumbpath not fileexist  " + t84Var.f410567u, null);
                String[] strArrSplit = t84Var.f410567u.split("/");
                String str4 = z04.c.f440988a.a() + strArrSplit[strArrSplit.length - 1];
                long jL = com.tencent.mm.vfs.w6.l(str4);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "fixPath:" + str4 + " size:" + jL, null);
                if (jL <= 0) {
                    g8 g8Var4 = g8.STATE_ERROR;
                    SnsMethodCalculate.markEndTimeMs("doUploadSight", "com.tencent.mm.plugin.sns.model.UploadManager");
                    return g8Var4;
                }
                t84Var.f410567u = str4;
            }
            if (pw3.x0.G0(t84Var)) {
                g8 g8Var5 = g8.STATE_OK;
                SnsMethodCalculate.markEndTimeMs("doUploadSight", "com.tencent.mm.plugin.sns.model.UploadManager");
                return g8Var5;
            }
            if (l4.Hb().e(i16)) {
                l4.mc().X3(i16, g2VarJ1);
                z3 z3Var = new z3(str, i16, g2VarJ1, t84Var.f410566t, t84Var.f410567u, this.f155018g);
                String str5 = t84Var.f410570x;
                SnsMethodCalculate.markStartTimeMs("checkUpload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
                String str6 = z3Var.f155047a;
                String strQ = com.tencent.mm.vfs.w6.q(str6);
                boolean zK0 = x8.K0(z3Var.f155054h);
                y3 y3Var = z3Var.f155051e;
                if (zK0 || z3Var.f155054h.equals(strQ)) {
                    e74 e74Var = z3Var.f155055i.B;
                    if (e74Var == null) {
                        e74Var = new e74();
                    }
                    if (!x8.K0(str5) && e74Var.f397998n) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "from skip compress, set local capture to true, appId:%s", str5);
                        e74Var.f397992e = true;
                        e74Var.f397999o = str5;
                        if (!((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca() && aw0.s2.b(str6)) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SightCdnUpload", "checkUpload: from skip compress share h265 video, but user do not allow to export h265", null);
                            e74Var.f397998n = false;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "check upload %s %d %s %s", str6, Integer.valueOf(e74Var.f397993f), Boolean.valueOf(e74Var.f397992e), str5);
                    com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str6, true);
                    if (bVarC != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "mediaInfo: %s", bVarC);
                        if (!x8.K0(str5)) {
                            iN = com.tencent.mm.sdk.platformtools.r4.M("OpenSdkVideoTime").n(str5, mu0.r.Ka().Ra().f66757h);
                        } else if (e74Var.f398000p) {
                            iN = mu0.r.Ka().cb().f66757h;
                        } else {
                            iN = (e74Var.f397992e ? mu0.r.Ka().Ta() : mu0.r.Ka().Ra()).f66757h;
                        }
                        long j16 = iN;
                        if (j16 <= 0) {
                            j16 = 10;
                        }
                        long j17 = (j16 * 1000) + 3000;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "maxVideoLen: %s", Long.valueOf(j17));
                        int i17 = bVarC.f152630a;
                        str3 = "doUploadSight";
                        str2 = "com.tencent.mm.plugin.sns.model.UploadManager";
                        if (i17 >= j17) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "checkUpload isNotSafeSightVideo videoDuration: %s ", Integer.valueOf(i17));
                            z3Var.h(-2);
                            ((d8) y3Var).a(false, z3Var);
                            SnsMethodCalculate.markEndTimeMs("checkUpload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
                        }
                        g8 g8Var6 = g8.STATE_FALSE;
                        SnsMethodCalculate.markEndTimeMs(str3, str2);
                        return g8Var6;
                    }
                    str3 = "doUploadSight";
                    str2 = "com.tencent.mm.plugin.sns.model.UploadManager";
                    if (!e74Var.f397992e) {
                        z3Var.f(e74Var, str5);
                        SnsMethodCalculate.markEndTimeMs("checkUpload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
                    } else if (e74Var.f397993f >= 3) {
                        z3Var.g();
                        SnsMethodCalculate.markEndTimeMs("checkUpload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "try need remux %d %s", 1, str6);
                        SnsRemuxTaskEvent snsRemuxTaskEvent = new SnsRemuxTaskEvent();
                        snsRemuxTaskEvent.f181874d = new u3(z3Var, snsRemuxTaskEvent, e74Var, str5);
                        v3 v3Var = new v3(z3Var);
                        nw nwVar = snsRemuxTaskEvent.f52173g;
                        nwVar.f213721d = v3Var;
                        nwVar.f213718a = str6;
                        nwVar.f213719b = e74Var;
                        nwVar.f213720c = new w3(z3Var, e74Var);
                        snsRemuxTaskEvent.d(l4.rd());
                        SnsMethodCalculate.markEndTimeMs("checkUpload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
                    }
                    g8 g8Var62 = g8.STATE_FALSE;
                    SnsMethodCalculate.markEndTimeMs(str3, str2);
                    return g8Var62;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCdnUpload", "checkUpload isNotSafeSightVideo old srcmd5 %s newmd5 %s ", z3Var.f155054h, strQ);
                z3Var.h(-2);
                ((d8) y3Var).a(false, z3Var);
                SnsMethodCalculate.markEndTimeMs("checkUpload", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            }
            str3 = "doUploadSight";
            str2 = "com.tencent.mm.plugin.sns.model.UploadManager";
            g8 g8Var622 = g8.STATE_FALSE;
            SnsMethodCalculate.markEndTimeMs(str3, str2);
            return g8Var622;
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "parse uploadInfo error doUploadSight", null);
            g8 g8Var7 = g8.STATE_ERROR;
            SnsMethodCalculate.markEndTimeMs("doUploadSight", "com.tencent.mm.plugin.sns.model.UploadManager");
            return g8Var7;
        }
    }

    public jx3.v g() {
        SnsMethodCalculate.markStartTimeMs("getRangeCache", "com.tencent.mm.plugin.sns.model.UploadManager");
        jx3.v vVar = this.f155017f;
        SnsMethodCalculate.markEndTimeMs("getRangeCache", "com.tencent.mm.plugin.sns.model.UploadManager");
        return vVar;
    }

    public LinkedList h() {
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("getRecentUploadUrl", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (this.f155015d == null) {
            String string = com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").getString("SnsMMKVUploadUrl", "");
            if (x8.K0(string)) {
                this.f155015d = new LinkedList();
            } else {
                String[] strArrSplit = string.split(" ");
                if (strArrSplit == null || strArrSplit.length == 0) {
                    linkedList = null;
                } else {
                    linkedList = new LinkedList();
                    for (int i16 = 1; i16 < strArrSplit.length; i16 += 2) {
                        linkedList.add(new Pair(strArrSplit[i16 - 1], strArrSplit[i16]));
                    }
                }
                this.f155015d = linkedList;
                if (linkedList == null) {
                    this.f155015d = new LinkedList();
                }
            }
        }
        LinkedList linkedList2 = this.f155015d;
        SnsMethodCalculate.markEndTimeMs("getRecentUploadUrl", "com.tencent.mm.plugin.sns.model.UploadManager");
        return linkedList2;
    }

    public final String i() {
        SnsMethodCalculate.markStartTimeMs("getSelfName", "com.tencent.mm.plugin.sns.model.UploadManager");
        String str = this.f155012a;
        if (str == null || str.equals("")) {
            rg0.j1.i();
            this.f155012a = (String) rg0.j1.u().d().l(2, null);
        }
        String str2 = this.f155012a;
        SnsMethodCalculate.markEndTimeMs("getSelfName", "com.tencent.mm.plugin.sns.model.UploadManager");
        return str2;
    }

    public final void j() {
        SnsMethodCalculate.markStartTimeMs("notifyChangedBg", "com.tencent.mm.plugin.sns.model.UploadManager");
        com.tencent.mm.plugin.sns.storage.s1 s1VarS0 = l4.Rb().S0(i());
        Iterator it = ((HashSet) this.f155016e).iterator();
        while (it.hasNext()) {
            e8 e8Var = (e8) it.next();
            if (e8Var != null) {
                e8Var.updateBackView(s1VarS0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyChangedBg", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public void k(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("notifyEventUI", "com.tencent.mm.plugin.sns.model.UploadManager");
        l4.sd().post(new b8(this, i16, z16));
        SnsMethodCalculate.markEndTimeMs("notifyEventUI", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public void l(SnsInfo snsInfo, int i16, int i17, String str) {
        SnsMethodCalculate.markStartTimeMs("processError", "com.tencent.mm.plugin.sns.model.UploadManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "localId " + snsInfo.getLocalid() + "processError " + i17 + " errMsg: " + str, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(22L, 129L, 1L, true);
        if (i17 == 7) {
            try {
                r84 postInfo = snsInfo.getPostInfo();
                if (postInfo != null) {
                    postInfo.f408867s = 7;
                    snsInfo.setPostBuf(postInfo.toByteArray());
                }
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "parse uploadInfo error", null);
            }
        } else if (i16 != 0) {
            try {
                int i18 = ((t84) new t84().parseFrom(l4.mc().J1(i16).h())).f410565s;
                r84 postInfo2 = snsInfo.getPostInfo();
                if (postInfo2 != null) {
                    postInfo2.f408867s = i18;
                    snsInfo.setPostBuf(postInfo2.toByteArray());
                }
            } catch (Exception unused2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "parse uploadInfo error", null);
            }
        } else {
            snsInfo.getPostInfo();
        }
        snsInfo.setItemDie();
        l4.ic().Q4(snsInfo.localid, snsInfo);
        if (i17 != 7) {
            SnsPostFailEvent snsPostFailEvent = new SnsPostFailEvent();
            snsPostFailEvent.f52168g.f213194a = snsInfo.localid;
            snsPostFailEvent.e();
        }
        switch (i17) {
            case 1:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "upload find timeLine is null delete this item", null);
                break;
            case 2:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "parser protobuf error", null);
                break;
            case 3:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "local id is not in db", null);
                break;
            case 4:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "arg is error", null);
                break;
            case 5:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "pullTimeLineXml  error", null);
                break;
            case 6:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "errtle  error", null);
                break;
            case 7:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "ERR_BACKGROUND_VIDEO_REMUX_FAIED", null);
                break;
        }
        k(snsInfo.localid, false);
        SnsMethodCalculate.markEndTimeMs("processError", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public void m(SnsInfo snsInfo, int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("processError", "com.tencent.mm.plugin.sns.model.UploadManager");
        l(snsInfo, 0, i16, str);
        SnsMethodCalculate.markEndTimeMs("processError", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public void n(e8 e8Var) {
        SnsMethodCalculate.markStartTimeMs("removeUploadEndListener", "com.tencent.mm.plugin.sns.model.UploadManager");
        ((HashSet) this.f155016e).remove(e8Var);
        int i16 = f155010h - 1;
        f155010h = i16;
        if (i16 > 0) {
            SnsMethodCalculate.markEndTimeMs("removeUploadEndListener", "com.tencent.mm.plugin.sns.model.UploadManager");
        } else {
            SnsMethodCalculate.markEndTimeMs("removeUploadEndListener", "com.tencent.mm.plugin.sns.model.UploadManager");
        }
    }

    public final void o(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("replaceFile", "com.tencent.mm.plugin.sns.model.UploadManager");
        com.tencent.mm.vfs.w6.h(str2);
        com.tencent.mm.vfs.w6.c(str, str2);
        SnsMethodCalculate.markEndTimeMs("replaceFile", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public boolean p(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("setSnsBg", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (i() != null && !i().equals("")) {
            String str = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.L(q84Var);
            String strD = f6.d(l4.ga(), i());
            String str2 = strD + i() + "bg_";
            if (com.tencent.mm.vfs.w6.k(str)) {
                com.tencent.mm.vfs.w6.v(strD);
                com.tencent.mm.vfs.w6.h(str2);
                com.tencent.mm.vfs.w6.h(strD + i() + "tbg_");
                com.tencent.mm.vfs.w6.c(str, str2);
            } else {
                com.tencent.mm.vfs.w6.h(str2);
                com.tencent.mm.vfs.w6.h(strD + i() + "tbg_");
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "bg file is not exist! wait to down it", null);
            }
            l4.Rb().d1(i(), strD + i() + "bg_", "");
        }
        j();
        h8 h8Var = new h8(7, null);
        SnsMethodCalculate.markStartTimeMs("addMedia", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84Var.f408118t = 1;
        h8Var.f154464f.ContentObj.f408750h.add(q84Var);
        SnsMethodCalculate.markEndTimeMs("addMedia", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        h8Var.F(2);
        int i16 = h8Var.i();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X = i16;
        boolean z16 = i16 > 0;
        SnsMethodCalculate.markEndTimeMs("setSnsBg", "com.tencent.mm.plugin.sns.model.UploadManager");
        return z16;
    }

    public void q(FinderObject finderObject) {
        LinkedList<FinderMedia> media;
        FinderMedia first;
        SnsMethodCalculate.markStartTimeMs("setSnsCoverByFinder", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (i() != null && !i().equals("")) {
            String strD = f6.d(l4.ga(), i());
            com.tencent.mm.vfs.w6.v(strD);
            com.tencent.mm.vfs.w6.h(strD + i() + "bg_");
            com.tencent.mm.plugin.sns.storage.v1 v1VarRb = l4.Rb();
            String userName = i();
            v1VarRb.getClass();
            SnsMethodCalculate.markStartTimeMs("updateCoverFinderInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            kotlin.jvm.internal.o.g(userName, "userName");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "updateCoverFinderInfo :".concat(userName), null);
            if ((finderObject != null ? finderObject.getObjectDesc() : null) == null) {
                SnsMethodCalculate.markEndTimeMs("updateCoverFinderInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            } else {
                com.tencent.mm.plugin.sns.storage.s1 s1VarS0 = v1VarRb.S0(userName);
                v1VarRb.G0(s1VarS0);
                ((rd5.t0) rd5.t0.f344539d).a(new com.tencent.mm.plugin.sns.storage.u1(s1VarS0.field_localVideo, s1VarS0.field_localThumb, s1VarS0.field_localImage));
                s1VarS0.field_localVideo = "";
                s1VarS0.field_localThumb = "";
                s1VarS0.field_localImage = "";
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                Integer numValueOf = objectDesc != null ? Integer.valueOf(objectDesc.getMediaType()) : null;
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    s1VarS0.field_type = 4;
                } else if (numValueOf != null && numValueOf.intValue() == 4) {
                    s1VarS0.field_type = 3;
                } else {
                    s1VarS0.field_type = 0;
                }
                try {
                    s1VarS0.field_success = false;
                    s1VarS0.field_finderCheckTime = System.currentTimeMillis();
                    s1VarS0.field_finderObject = finderObject.toByteArray();
                    FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
                    if (objectDesc2 != null && (media = objectDesc2.getMedia()) != null && (first = media.getFirst()) != null) {
                        s1VarS0.field_thumbUrl = first.getThumbUrl() + first.getThumb_url_token();
                    }
                } catch (IOException unused) {
                }
                v1VarRb.e1(s1VarS0, false);
                SnsMethodCalculate.markEndTimeMs("updateCoverFinderInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            }
        }
        j();
        String userName2 = i();
        SnsMethodCalculate.markStartTimeMs("uploadFinderVideoCover", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
        kotlin.jvm.internal.o.g(userName2, "userName");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        ((rd5.t0) rd5.t0.f344539d).a(new bx3.b(finderObject, userName2));
        SnsMethodCalculate.markEndTimeMs("uploadFinderVideoCover", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
        SnsMethodCalculate.markEndTimeMs("setSnsCoverByFinder", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public void r(ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("setSnsCoverByPhoto", "com.tencent.mm.plugin.sns.model.UploadManager");
        Iterator it = arrayList.iterator();
        String str = "";
        String str2 = str;
        while (it.hasNext()) {
            MediaSingleInfo mediaSingleInfo = (MediaSingleInfo) it.next();
            l53.a aVar = mediaSingleInfo.f139835d;
            l53.a aVar2 = l53.a.f296027e;
            String str3 = mediaSingleInfo.f139836e;
            if (aVar == aVar2) {
                str = str3;
            }
            if (aVar == l53.a.f296028f) {
                str2 = str3;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "coverPath:%s thumbPath:%s", str, str2);
        if (i() != null && !i().equals("")) {
            String strD = f6.d(l4.ga(), i());
            com.tencent.mm.vfs.w6.v(strD);
            com.tencent.mm.vfs.w6.h(strD + i() + "bg_");
            String strI = i();
            SnsMethodCalculate.markStartTimeMs("getThumbPath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
            String strD2 = f6.d(l4.ga(), strI);
            com.tencent.mm.vfs.w6.v(strD2);
            String str4 = strD2 + strI + "thumb_bg_";
            SnsMethodCalculate.markEndTimeMs("getThumbPath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
            String strC = f6.c(i());
            o(str, strC);
            o(str2, str4);
            l4.Rb().d1(i(), str4, strC);
        }
        j();
        SnsMethodCalculate.markStartTimeMs("uploadSnsImageCover", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
        h8 h8Var = new h8(7, null);
        if (com.tencent.mm.vfs.w6.k(str2)) {
            h8Var.a(str2, "");
        }
        if (com.tencent.mm.vfs.w6.k(str)) {
            h8Var.a(str, "");
        }
        h8Var.F(1);
        int i16 = h8Var.i();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X = i16;
        SnsMethodCalculate.markStartTimeMs("setLocalId", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        ow3.b.f322762c = i16;
        ow3.b.f322761b = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("setLocalId", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverUploadHelper", "uploadSnsImageCover source:" + str + "  thumb:" + str2, null);
        SnsMethodCalculate.markEndTimeMs("uploadSnsImageCover", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
        SnsMethodCalculate.markEndTimeMs("setSnsCoverByPhoto", "com.tencent.mm.plugin.sns.model.UploadManager");
    }

    public h8 s(WXMediaMessage wXMediaMessage, String str, String str2, String str3) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
        String str4 = wXMediaMessage.description;
        WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage.mediaObject;
        int iType = iMediaObject.type();
        SnsMethodCalculate.markStartTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (iType == 76) {
            SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
            i16 = 42;
        } else if (iType == 92) {
            SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
            i16 = 47;
        } else if (iType != 93) {
            switch (iType) {
                case 1:
                    SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
                    i16 = 2;
                    break;
                case 2:
                    SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
                    i16 = 1;
                    break;
                case 3:
                    SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
                    i16 = 4;
                    break;
                case 4:
                    SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
                    i16 = 5;
                    break;
                case 5:
                case 6:
                    SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
                    i16 = 3;
                    break;
                case 7:
                    SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
                    i16 = 3;
                    break;
                default:
                    SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
                    i16 = -1;
                    break;
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("ConvertTypeToTimeLine", "com.tencent.mm.plugin.sns.model.UploadManager");
            i16 = 48;
        }
        h8 h8Var = new h8(i16, null);
        boolean z16 = x8.f182599a;
        h8Var.J(str2 == null ? "" : str2);
        h8Var.I(str3 == null ? "" : str3);
        h8Var.N(5);
        if (i16 == -1) {
            SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
            return null;
        }
        if (!x8.K0(str)) {
            h8Var.s(str);
        }
        String str5 = wXMediaMessage.title;
        if (str5 == null) {
            str5 = "";
        }
        h8Var.C(str5);
        String str6 = wXMediaMessage.description;
        if (str6 == null) {
            str6 = "";
        }
        h8Var.B(str6);
        switch (iMediaObject.type()) {
            case 1:
                h8Var.B("");
                h8Var.s(((WXTextObject) iMediaObject).text);
                break;
            case 2:
                WXImageObject wXImageObject = (WXImageObject) iMediaObject;
                if (x8.M0(wXImageObject.imageData)) {
                    if (x8.K0(wXImageObject.imagePath)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "share img but no res is exist!", null);
                        SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                        return null;
                    }
                    if (!h8Var.a(wXImageObject.imagePath, "")) {
                        SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                        return null;
                    }
                } else if (!h8Var.c(wXImageObject.imageData, "", "")) {
                    SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                    return null;
                }
                break;
            case 3:
                WXMusicObject wXMusicObject = (WXMusicObject) iMediaObject;
                String str7 = !x8.K0(wXMusicObject.musicUrl) ? wXMusicObject.musicUrl : wXMusicObject.musicLowBandUrl;
                String str8 = str7 == null ? "" : str7;
                String str9 = !x8.K0(wXMusicObject.musicDataUrl) ? wXMusicObject.musicDataUrl : wXMusicObject.musicUrl;
                String str10 = str9 == null ? "" : str9;
                h8Var.C("");
                h8Var.B("");
                int iE = e(3);
                if (iE == -1) {
                    SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                    return null;
                }
                String str11 = !x8.K0(wXMusicObject.musicLowBandDataUrl) ? wXMusicObject.musicLowBandDataUrl : wXMusicObject.musicLowBandUrl;
                String str12 = str11 == null ? "" : str11;
                byte[] bArr = wXMediaMessage.thumbData;
                String str13 = wXMediaMessage.title;
                String str14 = str13 == null ? "" : str13;
                String str15 = wXMediaMessage.description;
                if (!h8Var.e(bArr, str8, str12, str10, iE, str14, str15 == null ? "" : str15, wXMusicObject.songAlbumUrl, wXMusicObject.songLyric, "")) {
                    SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                    return null;
                }
                break;
            case 4:
                WXVideoObject wXVideoObject = (WXVideoObject) iMediaObject;
                h8Var.C("");
                h8Var.B("");
                int iE2 = e(4);
                if (iE2 == -1) {
                    SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                    return null;
                }
                String str16 = !x8.K0(wXVideoObject.videoUrl) ? wXVideoObject.videoUrl : wXVideoObject.videoLowBandUrl;
                String str17 = str16 == null ? "" : str16;
                byte[] bArr2 = wXMediaMessage.thumbData;
                String str18 = wXVideoObject.videoLowBandUrl;
                String str19 = wXVideoObject.videoUrl;
                String str20 = wXMediaMessage.title;
                String str21 = str20 == null ? "" : str20;
                String str22 = wXMediaMessage.description;
                if (!h8Var.e(bArr2, str17, str18, str19, iE2, str21, str22 == null ? "" : str22, "", "", "")) {
                    SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                    return null;
                }
                break;
            case 5:
                WXWebpageObject wXWebpageObject = (WXWebpageObject) iMediaObject;
                if (!x8.M0(wXMediaMessage.thumbData)) {
                    byte[] bArr3 = wXMediaMessage.thumbData;
                    String str23 = wXMediaMessage.description;
                    if (str23 == null) {
                        str23 = "";
                    }
                    String str24 = wXMediaMessage.title;
                    h8Var.c(bArr3, str23, str24 != null ? str24 : "");
                }
                h8Var.B(wXWebpageObject.webpageUrl);
                h8Var.D(wXWebpageObject.webpageUrl);
                String str25 = wXWebpageObject.webpageUrl;
                SnsMethodCalculate.markStartTimeMs("setContentUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                h8Var.f154464f.ContentObj.f408749g = str25;
                SnsMethodCalculate.markEndTimeMs("setContentUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                h8Var.r(wXWebpageObject.canvasPageXml);
                break;
            case 6:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "file is not support!", null);
                SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                return null;
            case 7:
                WXAppExtendObject wXAppExtendObject = (WXAppExtendObject) iMediaObject;
                if (!x8.K0(wXAppExtendObject.filePath) && wXAppExtendObject.filePath.startsWith("http")) {
                    h8Var.C(wXAppExtendObject.filePath);
                    h8Var.B(wXAppExtendObject.filePath);
                    break;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "appdata is not support!", null);
                    SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                    return null;
                }
                break;
            default:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadManager", "none type not support!", null);
                SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
                return null;
        }
        SnsMethodCalculate.markEndTimeMs("shareAppMsgImp", "com.tencent.mm.plugin.sns.model.UploadManager");
        return h8Var;
    }
}
