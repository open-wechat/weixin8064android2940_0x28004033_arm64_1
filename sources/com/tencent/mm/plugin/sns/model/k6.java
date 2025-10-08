package com.tencent.mm.plugin.sns.model;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import com.tencent.mm.autogen.mmdata.rpt.TimelineTrashReEditStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class k6 {

    /* renamed from: f */
    public static long f154594f = -1;

    /* renamed from: g */
    public static long f154595g = -1;

    /* renamed from: h */
    public static int f154596h = 0;

    /* renamed from: i */
    public static long f154597i = 300000;

    /* renamed from: j */
    public static boolean f154598j = false;

    /* renamed from: k */
    public static int f154599k = 60;

    /* renamed from: a */
    public long f154600a = 0;

    /* renamed from: b */
    public String f154601b = "";

    /* renamed from: c */
    public SnsInfo f154602c = null;

    /* renamed from: d */
    public String f154603d = "";

    /* renamed from: e */
    public final Runnable f154604e = new i6(this);

    public boolean a(long j16, int i16, int i17) {
        int i18;
        SnsMethodCalculate.markStartTimeMs("checkRetryTipExpose", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        boolean z16 = false;
        if (!f154598j) {
            SnsMethodCalculate.markEndTimeMs("checkRetryTipExpose", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
            return false;
        }
        long j17 = f154595g;
        if (j17 == -1) {
            long j18 = f154594f;
            if (j18 != -1 && (i18 = f154596h) != 0 && j16 <= j18 && i16 < i18) {
                z16 = true;
            }
            if (z16) {
                f154595g = i17;
            }
        } else if (i17 == j17) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.G().f58378k++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "checkRetryTipExpose: result=%b, snsId=%s, localId=%s", Boolean.valueOf(z16), Long.valueOf(j16), Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("checkRetryTipExpose", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        return z16;
    }

    public void b(Context context) {
        SnsMethodCalculate.markStartTimeMs("goRetryEdit", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        if (!f154598j) {
            SnsMethodCalculate.markEndTimeMs("goRetryEdit", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
            return;
        }
        this.f154602c = null;
        this.f154603d = "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "goRetryEdit draftKey:%s", this.f154601b);
        com.tencent.mm.plugin.sns.storage.w1 w1VarO0 = l4.gc().O0(this.f154601b);
        if (w1VarO0 != null) {
            byte[] bArr = w1VarO0.field_draft;
            if (!x8.M0(bArr)) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                try {
                    Intent intent = (Intent) Intent.CREATOR.createFromParcel(parcelObtain);
                    intent.putExtra("Kis_retry_edit", true);
                    String stringExtra = intent.getStringExtra("K_with_together_stat");
                    if (!x8.K0(stringExtra)) {
                        try {
                            com.tencent.mm.plugin.sns.statistics.c0.f155083a.l(new lf0.g(stringExtra));
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsRetryEditTipManager", e16.toString(), null);
                        }
                    }
                    intent.putExtra("Kis_from_sns_drafg_stg", true);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/model/SnsRetryEditTipManager", "goRetryEdit", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/sns/model/SnsRetryEditTipManager", "goRetryEdit", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    e();
                    com.tencent.mm.sdk.platformtools.x3.l(this.f154604e);
                } catch (Exception unused) {
                    l4.gc().R0(this.f154601b, null, 0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("goRetryEdit", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
    }

    public void c() {
        SnsObject snsObjectE;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "create", null);
        SnsMethodCalculate.markStartTimeMs("updateConfig", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f154597i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_retry_edit_expired_time, 300) * 1000;
        f154598j = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_retry_edit_enable, 1) == 1;
        f154599k = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_retry_edit_interval, 60);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "updateConfig configEnable:%s, configInterval:%s, configExpiredTime:%s", Boolean.valueOf(f154598j), Integer.valueOf(f154599k), Long.valueOf(f154597i));
        SnsMethodCalculate.markEndTimeMs("updateConfig", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        long j16 = this.f154600a;
        if (j16 != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j16;
            long j17 = f154597i;
            Runnable runnable = this.f154604e;
            if (jCurrentTimeMillis >= j17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "already expired, reset directly", null);
                com.tencent.mm.sdk.platformtools.x3.h(runnable);
            } else {
                long jCurrentTimeMillis2 = j17 - (System.currentTimeMillis() - this.f154600a);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "delay %s to reset", Long.valueOf(jCurrentTimeMillis2));
                com.tencent.mm.sdk.platformtools.x3.i(runnable, jCurrentTimeMillis2);
            }
            SnsInfo snsInfo = this.f154602c;
            if (snsInfo != null && (snsObjectE = s5.e(snsInfo)) != null) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                TimelineTrashReEditStruct timelineTrashReEditStructG = l0Var.G();
                timelineTrashReEditStructG.f58375h = timelineTrashReEditStructG.b("Sessionid", this.f154603d, true);
                TimelineTrashReEditStruct timelineTrashReEditStructG2 = l0Var.G();
                timelineTrashReEditStructG2.f58372e = timelineTrashReEditStructG2.b("PublishId", pw3.x0.s0(this.f154602c.field_snsId), true);
                l0Var.G().f58373f = snsObjectE.LikeCount;
                l0Var.G().f58374g = snsObjectE.CommentCount;
                TimelineTrashReEditStruct timelineTrashReEditStructG3 = l0Var.G();
                timelineTrashReEditStructG3.f58376i = timelineTrashReEditStructG3.b("ActionTimeStamp", String.valueOf(System.currentTimeMillis()), true);
                TimelineTrashReEditStruct timelineTrashReEditStructW = l0Var.w();
                timelineTrashReEditStructW.f58375h = timelineTrashReEditStructW.b("Sessionid", this.f154603d, true);
                TimelineTrashReEditStruct timelineTrashReEditStructW2 = l0Var.w();
                timelineTrashReEditStructW2.f58372e = timelineTrashReEditStructW2.b("PublishId", pw3.x0.s0(this.f154602c.field_snsId), true);
                l0Var.w().f58373f = snsObjectE.LikeCount;
                l0Var.w().f58374g = snsObjectE.CommentCount;
                TimelineTrashReEditStruct timelineTrashReEditStructW3 = l0Var.w();
                timelineTrashReEditStructW3.f58376i = timelineTrashReEditStructW3.b("ActionTimeStamp", String.valueOf(System.currentTimeMillis()), true);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
    }

    public void d(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("prepareRetryEditInfo", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        if (!f154598j || snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("prepareRetryEditInfo", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "prepareRetryEditInfo: start", null);
        f154595g = -1L;
        f154594f = snsInfo.field_snsId;
        f154596h = snsInfo.field_createTime;
        boolean z16 = x8.f182599a;
        this.f154600a = System.currentTimeMillis();
        this.f154601b = "draft_retry_edit";
        com.tencent.mm.plugin.sns.storage.x1 x1VarGc = l4.gc();
        int i16 = snsInfo.localid;
        x1VarGc.getClass();
        SnsMethodCalculate.markStartTimeMs("genRetryEditDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        com.tencent.mm.plugin.sns.storage.w1 w1VarO0 = x1VarGc.O0("draft_sent_" + i16);
        if (w1VarO0 != null) {
            x1VarGc.R0("draft_retry_edit", w1VarO0.field_draft, 0);
        }
        SnsMethodCalculate.markEndTimeMs("genRetryEditDraft", "com.tencent.mm.plugin.sns.storage.SnsDraftStorage");
        com.tencent.mm.sdk.platformtools.x3.i(this.f154604e, f154597i);
        SnsObject snsObjectE = s5.e(snsInfo);
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        this.f154603d = l0Var.G().f58375h;
        if (snsObjectE != null) {
            this.f154602c = snsInfo;
            TimelineTrashReEditStruct timelineTrashReEditStructG = l0Var.G();
            timelineTrashReEditStructG.f58372e = timelineTrashReEditStructG.b("PublishId", pw3.x0.s0(snsInfo.field_snsId), true);
            l0Var.G().f58373f = snsObjectE.LikeCount;
            l0Var.G().f58374g = snsObjectE.CommentCount;
            TimelineTrashReEditStruct timelineTrashReEditStructG2 = l0Var.G();
            timelineTrashReEditStructG2.f58376i = timelineTrashReEditStructG2.b("ActionTimeStamp", String.valueOf(System.currentTimeMillis()), true);
            TimelineTrashReEditStruct timelineTrashReEditStructW = l0Var.w();
            timelineTrashReEditStructW.f58372e = timelineTrashReEditStructW.b("PublishId", pw3.x0.s0(snsInfo.field_snsId), true);
            l0Var.w().f58373f = snsObjectE.LikeCount;
            l0Var.w().f58374g = snsObjectE.CommentCount;
            TimelineTrashReEditStruct timelineTrashReEditStructW2 = l0Var.w();
            timelineTrashReEditStructW2.f58376i = timelineTrashReEditStructW2.b("ActionTimeStamp", String.valueOf(System.currentTimeMillis()), true);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "prepareRetryEditInfo draftKey:%s", this.f154601b);
        SnsMethodCalculate.markEndTimeMs("prepareRetryEditInfo", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        f154594f = -1L;
        f154596h = 0;
        f154595g = -1L;
        this.f154601b = "";
        this.f154600a = 0L;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
    }
}
