package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.w6;
import r90.l4;

/* loaded from: classes4.dex */
public final class v1 extends ht4.l0 implements cw3.e0, l4 {

    /* renamed from: g */
    public static final t1 f156413g = new t1(null);

    /* renamed from: h */
    public static final String[] f156414h = {ht4.l0.getCreateSQLs(s1.S, "SnsCover")};

    /* renamed from: d */
    public final ht4.i0 f156415d;

    /* renamed from: e */
    public final rj.l f156416e;

    /* renamed from: f */
    public final ay3.m f156417f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(ht4.i0 db6) {
        super(db6, s1.S, "SnsCover", null);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f156415d = db6;
        this.f156416e = new rj.l(5);
        this.f156417f = new ay3.m();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "createSnsCoverStorage " + db6 + "  " + Thread.currentThread().getId(), null);
    }

    public final void G0(s1 s1Var) {
        SnsMethodCalculate.markStartTimeMs("clearCoverResource", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "clearCoverResource", null);
        s1Var.field_snsBgId = -1L;
        s1Var.field_imageBgUrl = "";
        s1Var.field_thumbUrl = "";
        s1Var.field_videoBgUrl = "";
        s1Var.field_finderObject = null;
        s1Var.field_success = false;
        s1Var.field_isLike = false;
        SnsMethodCalculate.markEndTimeMs("clearCoverResource", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
    }

    public final void O0(s1 s1Var) {
        SnsMethodCalculate.markStartTimeMs("clearDBData", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        s1Var.field_imageBgUrl = "";
        s1Var.field_thumbUrl = "";
        s1Var.field_videoBgUrl = "";
        ((rd5.t0) rd5.t0.f344539d).a(new u1(s1Var.field_localThumb, s1Var.field_localImage, s1Var.field_localVideo));
        s1Var.field_localVideo = "";
        s1Var.field_localImage = "";
        s1Var.field_localThumb = "";
        e1(s1Var, false);
        SnsMethodCalculate.markEndTimeMs("clearDBData", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
    }

    public final boolean R0(String userName, long j16, String path) {
        SnsMethodCalculate.markStartTimeMs("downloadBitmap", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(path, "path");
        s1 s1VarS0 = S0(userName);
        boolean zE1 = false;
        if (s1VarS0.getType() == 1 || s1VarS0.getType() == 6 || s1VarS0.getType() == 0) {
            SnsMethodCalculate.markStartTimeMs("downloadPhoto", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "downloadPhoto user:" + userName + " id:" + j16 + " path:" + path + " size:" + w6.l(path), null);
            s1 s1VarS02 = S0(userName);
            Long lD0 = s1VarS02.D0();
            if ((lD0 != null && lD0.longValue() == j16) && s1VarS02.field_success) {
                s1VarS02.field_localImage = path;
                zE1 = e1(s1VarS02, false);
                SnsMethodCalculate.markEndTimeMs("downloadPhoto", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            } else {
                SnsMethodCalculate.markEndTimeMs("downloadPhoto", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            }
        } else {
            SnsMethodCalculate.markStartTimeMs("downloadThumb", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "downloadThumb user:" + userName + " id:" + j16 + " path:" + path + " size:" + w6.l(path), null);
            s1 s1VarS03 = S0(userName);
            Long lD02 = s1VarS03.D0();
            if ((lD02 != null && lD02.longValue() == j16) && s1VarS03.field_success) {
                s1VarS03.field_localThumb = path;
                zE1 = e1(s1VarS03, false);
                SnsMethodCalculate.markEndTimeMs("downloadThumb", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            } else {
                SnsMethodCalculate.markEndTimeMs("downloadThumb", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            }
        }
        SnsMethodCalculate.markEndTimeMs("downloadBitmap", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        return zE1;
    }

    public final s1 S0(String userName) {
        SnsMethodCalculate.markStartTimeMs("getCoverInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        kotlin.jvm.internal.o.g(userName, "userName");
        rj.l lVar = this.f156416e;
        if (lVar.get(userName) != null) {
            Object obj = lVar.get(userName);
            kotlin.jvm.internal.o.f(obj, "getAndUptime(...)");
            s1 s1Var = (s1) obj;
            SnsMethodCalculate.markEndTimeMs("getCoverInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            return s1Var;
        }
        StringBuilder sb6 = new StringBuilder("select *, rowid from SnsCover where userName=\"");
        SnsMethodCalculate.markStartTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        SnsMethodCalculate.markEndTimeMs("getSelectBegin", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        x8.n(userName);
        sb6.append(userName);
        sb6.append('\"');
        Cursor cursorA = this.f156415d.a(sb6.toString(), null, 2);
        s1 s1Var2 = new s1();
        if (cursorA.moveToFirst()) {
            s1Var2.convertFrom(cursorA);
            lVar.put(userName, s1Var2);
        } else {
            if (d3.d4(userName)) {
                y1 y1VarR0 = com.tencent.mm.plugin.sns.model.l4.hc().R0(userName);
                if ((((wx0.j) ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).aa()).G0(userName) & 2) == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCoverStorage", "openIM bg flag false, do not show bg", null);
                    s1Var2.field_type = 5;
                } else {
                    s1Var2.field_type = 6;
                }
                s1Var2.field_userName = userName;
                SnsMethodCalculate.markStartTimeMs("hasLike", "com.tencent.mm.plugin.sns.storage.SnsExt");
                boolean z16 = (y1VarR0.field_local_flag & 2) > 0;
                SnsMethodCalculate.markEndTimeMs("hasLike", "com.tencent.mm.plugin.sns.storage.SnsExt");
                s1Var2.field_isLike = z16;
                s1Var2.field_snsBgId = y1VarR0.field_snsBgId;
                s1Var2.R = y1VarR0.field_bgId;
            } else {
                String strA = f156413g.a(userName);
                y1 y1VarR02 = com.tencent.mm.plugin.sns.model.l4.hc().R0(userName);
                s1Var2.field_userName = userName;
                long j16 = y1VarR02.field_snsBgId;
                s1Var2.field_snsBgId = j16;
                s1Var2.field_type = j16 == 0 ? 0 : 1;
                s1Var2.field_success = false;
                s1Var2.field_thumbUrl = y1VarR02.field_bgUrl;
                SnsMethodCalculate.markStartTimeMs("hasLike", "com.tencent.mm.plugin.sns.storage.SnsExt");
                boolean z17 = (y1VarR02.field_local_flag & 2) > 0;
                SnsMethodCalculate.markEndTimeMs("hasLike", "com.tencent.mm.plugin.sns.storage.SnsExt");
                s1Var2.field_isLike = z17;
                s1Var2.Q = "data from extra db,maybe not friend";
                if (w6.k(strA)) {
                    s1Var2.field_localThumb = strA;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "snscover not value,load from ext info:" + y1VarR02.field_snsBgId, null);
                this.f156417f.C3(y1VarR02.field_snsBgId);
            }
        }
        cursorA.close();
        SnsMethodCalculate.markEndTimeMs("getCoverInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        return s1Var2;
    }

    public final boolean d1(String userName, String thumb, String cover) {
        SnsMethodCalculate.markStartTimeMs("updateCoverImageInfoLocal", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(thumb, "thumb");
        kotlin.jvm.internal.o.g(cover, "cover");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "updateCoverImageInfoLocal :" + userName + " thumb:" + thumb, null);
        s1 s1VarS0 = S0(userName);
        s1VarS0.field_userName = userName;
        s1VarS0.field_type = 1;
        G0(s1VarS0);
        if (!kotlin.jvm.internal.o.b(thumb, s1VarS0.field_localThumb)) {
            ((rd5.t0) rd5.t0.f344539d).a(new u1(s1VarS0.field_localThumb));
            s1VarS0.field_localThumb = thumb;
        }
        if (!kotlin.jvm.internal.o.b(cover, s1VarS0.field_localImage) && !kotlin.jvm.internal.o.b(thumb, s1VarS0.field_localImage)) {
            ((rd5.t0) rd5.t0.f344539d).a(new u1(s1VarS0.field_localImage));
            s1VarS0.field_localImage = cover;
        }
        boolean zE1 = e1(s1VarS0, false);
        SnsMethodCalculate.markEndTimeMs("updateCoverImageInfoLocal", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        return zE1;
    }

    public final boolean e1(s1 s1Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateCoverInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "updateCoverInfo:" + s1Var + " post:" + z16, null);
        if ((s1Var != null ? s1Var.field_userName : null) == null || kotlin.jvm.internal.o.b(s1Var.field_userName, "")) {
            SnsMethodCalculate.markEndTimeMs("updateCoverInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            return false;
        }
        boolean zReplace = super.replace(s1Var);
        if (zReplace) {
            this.f156416e.put(s1Var.field_userName, s1Var);
        }
        if (z16) {
            ay3.m mVar = this.f156417f;
            mVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getUserCover", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
            androidx.lifecycle.j0 j0Var = mVar.f10356e;
            SnsMethodCalculate.markEndTimeMs("getUserCover", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel");
            j0Var.postValue(s1Var);
        }
        SnsMethodCalculate.markEndTimeMs("updateCoverInfo", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        return zReplace;
    }

    public boolean g1(String userName, long j16, FinderObject finderObject) {
        SnsMethodCalculate.markStartTimeMs("updateFinderInfoFromDetail", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "updateFinderInfoFromDetail :".concat(userName), null);
        if ((finderObject != null ? finderObject.getObjectDesc() : null) == null) {
            SnsMethodCalculate.markEndTimeMs("updateFinderInfoFromDetail", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            return false;
        }
        s1 s1VarS0 = S0(userName);
        Long lD0 = s1VarS0.D0();
        if (lD0 == null || lD0.longValue() != j16 || !s1VarS0.field_success) {
            SnsMethodCalculate.markEndTimeMs("updateFinderInfoFromDetail", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
            return false;
        }
        try {
            s1VarS0.field_finderObject = finderObject.toByteArray();
            s1VarS0.field_finderCheckTime = System.currentTimeMillis();
        } catch (Exception unused) {
        }
        boolean zE1 = e1(s1VarS0, false);
        SnsMethodCalculate.markEndTimeMs("updateFinderInfoFromDetail", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        return zE1;
    }

    public void x0(String userName) {
        SnsMethodCalculate.markStartTimeMs("blockCover", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "blockCover:".concat(userName), null);
        s1 s1VarS0 = com.tencent.mm.plugin.sns.model.l4.Rb().S0(userName);
        s1VarS0.field_type = 5;
        SnsMethodCalculate.markStartTimeMs("reportCoverBlock", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        SnsCoverReportStruct snsCoverReportStruct = new SnsCoverReportStruct();
        snsCoverReportStruct.f57601f = snsCoverReportStruct.b("UserName", s1VarS0.getUserName(), true);
        snsCoverReportStruct.f57599d = 5;
        String string = s1VarS0.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        snsCoverReportStruct.p(wk5.i0.r(string, ",", ";", false));
        snsCoverReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("reportCoverBlock", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        SnsMethodCalculate.markStartTimeMs("updateCoverInfo$default", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        e1(s1VarS0, true);
        SnsMethodCalculate.markEndTimeMs("updateCoverInfo$default", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        SnsMethodCalculate.markEndTimeMs("blockCover", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
    }
}
