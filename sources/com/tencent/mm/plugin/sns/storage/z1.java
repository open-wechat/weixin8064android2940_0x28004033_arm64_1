package com.tencent.mm.plugin.sns.storage;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.l5;
import com.tencent.mm.plugin.sns.model.m5;
import com.tencent.mm.plugin.sns.model.n5;
import com.tencent.mm.plugin.sns.model.o5;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.ey5;
import wq4.fy5;
import wq4.kw2;

/* loaded from: classes4.dex */
public class z1 extends ht4.l0 implements cw3.f0 {

    /* renamed from: g */
    public static final String[] f156452g = {ht4.l0.getCreateSQLs(y1.f156444p1, "snsExtInfo3")};

    /* renamed from: d */
    public boolean f156453d;

    /* renamed from: e */
    public final ht4.i0 f156454e;

    /* renamed from: f */
    public final d1 f156455f;

    public z1(ht4.i0 i0Var, d1 d1Var) {
        super(i0Var, y1.f156444p1, "snsExtInfo3", null);
        boolean z16 = false;
        this.f156453d = false;
        this.f156455f = null;
        SnsMethodCalculate.markStartTimeMs("tryAddDBCol", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        Cursor cursorA = i0Var.a("PRAGMA table_info( snsExtInfo3 )", null, 2);
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        while (cursorA.moveToNext()) {
            if (columnIndex >= 0) {
                String string = cursorA.getString(columnIndex);
                z16 = "imBGaeskey".equalsIgnoreCase(string) ? true : z16;
                z17 = "imBGauthkey".equalsIgnoreCase(string) ? true : z17;
                z18 = "imBGmd5sum".equalsIgnoreCase(string) ? true : z18;
                if ("imBGfileid".equalsIgnoreCase(string)) {
                    z19 = true;
                }
            }
        }
        cursorA.close();
        long jB = i0Var.b(Thread.currentThread().getId());
        if (!z16) {
            i0Var.i("snsExtInfo3", "Alter table snsExtInfo3 add imBGaeskey STRING");
        }
        if (!z17) {
            i0Var.i("snsExtInfo3", "Alter table snsExtInfo3 add imBGauthkey STRING");
        }
        if (!z18) {
            i0Var.i("snsExtInfo3", "Alter table snsExtInfo3 add imBGmd5sum STRING");
        }
        if (!z19) {
            i0Var.i("snsExtInfo3", "Alter table snsExtInfo3 add imBGfileid STRING");
        }
        i0Var.h(jB);
        SnsMethodCalculate.markEndTimeMs("tryAddDBCol", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        this.f156454e = i0Var;
        this.f156455f = d1Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsExtStorage", "createExtStorage " + i0Var + "  " + Thread.currentThread().getId(), null);
    }

    public void D2(String str, List list) {
        SnsMethodCalculate.markStartTimeMs("updateSnsYearMonthInfo", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsExtStorage", "updateSnsYearMonthInfo info is null", null);
            list = new ArrayList();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsExtStorage", "updateSnsYearMonthInfo size:%s", Integer.valueOf(list.size()));
        y1 y1VarR0 = R0(str);
        ey5 ey5VarE0 = y1VarR0.E0();
        LinkedList linkedList = ey5VarE0.f398629d;
        linkedList.clear();
        linkedList.addAll(list);
        SnsMethodCalculate.markStartTimeMs("setSnsUserDateInfo", "com.tencent.mm.plugin.sns.storage.SnsExt");
        try {
            y1VarR0.field_snsYearMonthInfo = ey5VarE0.toByteArray();
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("setSnsUserDateInfo", "com.tencent.mm.plugin.sns.storage.SnsExt");
        c2(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("updateSnsYearMonthInfo", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
    }

    public void G0(String str) {
        SnsMethodCalculate.markStartTimeMs("delMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        y1VarR0.field_userName = str;
        super.delete(y1VarR0, getPrimaryKey());
        SnsMethodCalculate.markEndTimeMs("delMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
    }

    public int G1(String str, String str2, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("insertMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        y1VarR0.field_md5 = str2;
        y1VarR0.field_adsession = bArr;
        super.replace(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("insertMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return 0;
    }

    public boolean J1(y1 y1Var) {
        d1 d1Var;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        if (!this.f156453d || (d1Var = this.f156455f) == null) {
            boolean zK1 = K1(y1Var);
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            return zK1;
        }
        o5 o5Var = (o5) d1Var;
        o5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        if (y1Var == null || x8.K0(y1Var.field_userName)) {
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsExtCache");
            z16 = false;
        } else {
            l4.xd().post(new n5(o5Var, y1Var));
            SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.model.SnsExtCache");
            z16 = true;
        }
        SnsMethodCalculate.markStartTimeMs(FlattProperty.PROC_PUSH, "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        if (d1Var != null) {
            SnsMethodCalculate.markStartTimeMs(FlattProperty.PROC_PUSH, "com.tencent.mm.plugin.sns.model.SnsExtCache");
            l4.xd().post(new l5((o5) d1Var));
            SnsMethodCalculate.markEndTimeMs(FlattProperty.PROC_PUSH, "com.tencent.mm.plugin.sns.model.SnsExtCache");
        }
        SnsMethodCalculate.markEndTimeMs(FlattProperty.PROC_PUSH, "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return z16;
    }

    public boolean K1(y1 y1Var) {
        SnsMethodCalculate.markStartTimeMs("replaceImp", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        boolean zReplace = super.replace(y1Var);
        SnsMethodCalculate.markEndTimeMs("replaceImp", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return zReplace;
    }

    public boolean M1(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("replaceNewerIds", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        y1VarR0.field_newerIds = str2;
        boolean zReplace = super.replace(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("replaceNewerIds", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return zReplace;
    }

    public void O0() {
        SnsMethodCalculate.markStartTimeMs("detchCache", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        this.f156453d = false;
        o5 o5Var = (o5) this.f156455f;
        o5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pushAll", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        l4.xd().post(new m5(o5Var));
        SnsMethodCalculate.markEndTimeMs("pushAll", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        SnsMethodCalculate.markEndTimeMs("detchCache", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
    }

    public y1 R0(String str) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1Var = new y1();
        d1 d1Var = this.f156455f;
        if (d1Var != null && this.f156453d) {
            o5 o5Var = (o5) d1Var;
            o5Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getExt", "com.tencent.mm.plugin.sns.model.SnsExtCache");
            y1 y1Var2 = (y1) o5Var.f154799a.get(str);
            SnsMethodCalculate.markEndTimeMs("getExt", "com.tencent.mm.plugin.sns.model.SnsExtCache");
            if (y1Var2 != null) {
                SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
                return y1Var2;
            }
            y1Var = new y1();
        }
        y1Var.field_userName = str;
        super.get(y1Var, getPrimaryKey());
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return y1Var;
    }

    public kw2 S0(String str) {
        SnsMethodCalculate.markStartTimeMs("getFault", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        SnsMethodCalculate.markStartTimeMs("markFaultEnter", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        String strT = r4.G().t("Anr.SnsFaultKey", "");
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_fix_fault_oom_error, 1) == 1;
        if (!TextUtils.isEmpty(strT) && z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsExtStorage", "delete username:%s", strT);
            G0(strT);
        }
        r4.G().A("Anr.SnsFaultKey", str);
        SnsMethodCalculate.markEndTimeMs("markFaultEnter", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        kw2 kw2Var = new kw2();
        y1 y1VarR0 = R0(str);
        try {
            if (!x8.M0(y1VarR0.field_faultS)) {
                kw2Var = (kw2) new kw2().parseFrom(y1VarR0.field_faultS);
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsExtStorage", "parser field_faultS error", null);
        }
        if (kw2Var == null) {
            kw2Var = new kw2();
        }
        SnsMethodCalculate.markStartTimeMs("markFaultOut", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        r4.G().A("Anr.SnsFaultKey", "");
        SnsMethodCalculate.markEndTimeMs("markFaultOut", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        SnsMethodCalculate.markEndTimeMs("getFault", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return kw2Var;
    }

    public void X1() {
        SnsMethodCalculate.markStartTimeMs("resetTimeLineMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0("@__weixintimtline");
        y1VarR0.field_md5 = "";
        y1VarR0.field_albumMd5 = "";
        J1(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("resetTimeLineMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
    }

    public boolean c2(y1 y1Var) {
        String str;
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        if (y1Var == null || (str = y1Var.field_userName) == null || str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            return false;
        }
        boolean zReplace = super.replace(y1Var);
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return zReplace;
    }

    public fy5 d1(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getSnsFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        fy5 fy5VarD0 = R0(str).D0();
        if (fy5VarD0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsExtStorage", "userinfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getSnsFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            return null;
        }
        int i16 = fy5VarD0.f399503g;
        fy5VarD0.f399503g = z16 ? i16 | 1 : i16 & (-2);
        SnsMethodCalculate.markEndTimeMs("getSnsFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return fy5VarD0;
    }

    public fy5 e1(String str, boolean z16, boolean z17, boolean z18, boolean z19) {
        SnsMethodCalculate.markStartTimeMs("getSnsRecentFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        fy5 fy5VarD0 = R0(str).D0();
        if (fy5VarD0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsExtStorage", "userinfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getSnsRecentFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            return null;
        }
        int i16 = fy5VarD0.f399503g | 4096;
        int i17 = z16 ? 4320 : -1;
        if (z17) {
            i17 = 72;
        }
        if (z19) {
            i17 = TAVExporter.VIDEO_EXPORT_WIDTH;
        }
        fy5VarD0.f399503g = z18 ? i16 | 2048 : i16 & (-2049);
        fy5VarD0.f399504h = i17;
        SnsMethodCalculate.markEndTimeMs("getSnsRecentFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return fy5VarD0;
    }

    public fy5 g1(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsUserInfo", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        fy5 fy5VarD0 = R0(str).D0();
        SnsMethodCalculate.markEndTimeMs("getSnsUserInfo", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return fy5VarD0;
    }

    public boolean i2(String str, fy5 fy5Var) {
        SnsMethodCalculate.markStartTimeMs("updateBg", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        if (fy5Var == null) {
            SnsMethodCalculate.markEndTimeMs("updateBg", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            return false;
        }
        y1 y1VarR0 = R0(str);
        String strT0 = pw3.x0.t0(fy5Var.f399502f);
        if (!x8.K0(fy5Var.f399501e) && (y1VarR0.field_bgUrl == null || !y1VarR0.field_bgId.equals(strT0))) {
            y1VarR0.field_older_bgId = y1VarR0.field_bgId;
            SnsMethodCalculate.markStartTimeMs("setChnage", "com.tencent.mm.plugin.sns.storage.SnsExt");
            y1VarR0.field_local_flag |= 1;
            y1VarR0.F0();
            SnsMethodCalculate.markEndTimeMs("setChnage", "com.tencent.mm.plugin.sns.storage.SnsExt");
        }
        y1VarR0.field_bgId = strT0;
        String str2 = fy5Var.f399501e;
        y1VarR0.field_bgUrl = str2;
        x0(y1VarR0, str2, str);
        y1VarR0.field_iFlag = fy5Var.f399500d;
        y1VarR0.field_snsBgId = fy5Var.f399502f;
        y1VarR0.field_local_flag |= 4;
        int i16 = fy5Var.f399503g;
        if ((i16 & 4096) == 0) {
            if ((i16 & 512) > 0) {
                fy5Var.f399503g = i16 | 4096;
                fy5Var.f399504h = 4320;
            } else if ((i16 & 1024) > 0) {
                fy5Var.f399503g = i16 | 4096;
                fy5Var.f399504h = 72;
            }
        }
        SnsMethodCalculate.markStartTimeMs("setSnsUser", "com.tencent.mm.plugin.sns.storage.SnsExt");
        try {
            y1VarR0.field_snsuser = fy5Var.toByteArray();
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("setSnsUser", "com.tencent.mm.plugin.sns.storage.SnsExt");
        J1(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("updateBg", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return true;
    }

    public int m1(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("insertAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        y1VarR0.field_albumMd5 = str2;
        y1VarR0.field_lastFirstPageRequestErrType = i16;
        y1VarR0.field_lastFirstPageRequestErrCode = i17;
        super.replace(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("insertAlbumMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return 0;
    }

    public boolean o2(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateSnsFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        int i16 = y1VarR0.field_iFlag;
        y1VarR0.field_iFlag = z16 ? i16 | 1 : i16 & (-2);
        c2(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("updateSnsFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return true;
    }

    public int r1(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("insertMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        y1VarR0.field_md5 = str2;
        super.replace(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("insertMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return 0;
    }

    @Override // ht4.l0
    public /* bridge */ /* synthetic */ boolean replace(ht4.f0 f0Var) {
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        boolean zJ1 = J1((y1) f0Var);
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return zJ1;
    }

    public int v1(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("insertMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        y1VarR0.field_md5 = str2;
        y1VarR0.field_lastFirstPageRequestErrType = i16;
        y1VarR0.field_lastFirstPageRequestErrCode = i17;
        super.replace(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("insertMd5", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return 0;
    }

    public boolean v2(String str, boolean z16, boolean z17, boolean z18, boolean z19) {
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("updateSnsRecentFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        y1 y1VarR0 = R0(str);
        int i18 = y1VarR0.field_iFlag | 4096;
        int i19 = (y1VarR0.D0() != null ? y1VarR0.D0().f399503g : 0) | 4096;
        int i26 = z16 ? 4320 : -1;
        if (z17) {
            i26 = 72;
        }
        if (z19) {
            i26 = TAVExporter.VIDEO_EXPORT_WIDTH;
        }
        if (z18) {
            i16 = i18 | 2048;
            i17 = i19 | 2048;
        } else {
            i16 = i18 & (-2049);
            i17 = i19 & (-2049);
        }
        y1VarR0.field_iFlag = i16;
        fy5 fy5VarD0 = y1VarR0.D0();
        if (fy5VarD0 != null) {
            fy5VarD0.f399503g = i17;
            fy5VarD0.f399504h = i26;
            SnsMethodCalculate.markStartTimeMs("setSnsUser", "com.tencent.mm.plugin.sns.storage.SnsExt");
            try {
                y1VarR0.field_snsuser = fy5VarD0.toByteArray();
            } catch (Exception unused) {
            }
            SnsMethodCalculate.markEndTimeMs("setSnsUser", "com.tencent.mm.plugin.sns.storage.SnsExt");
        }
        c2(y1VarR0);
        SnsMethodCalculate.markEndTimeMs("updateSnsRecentFlag", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        return true;
    }

    public void x0(y1 y1Var, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("clearBackgroundImageIfBanned", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsExtStorage", "clear cached background image as it has been banned: username=%s", str2);
            String strGa = l4.ga();
            w6.h(f6.d(strGa, str2) + (str2 + "tbg_"));
            w6.h(f6.d(strGa, str2) + (str2 + "bg_"));
            y1Var.field_older_bgId = null;
            y1Var.field_bgId = null;
        }
        SnsMethodCalculate.markEndTimeMs("clearBackgroundImageIfBanned", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
    }
}
