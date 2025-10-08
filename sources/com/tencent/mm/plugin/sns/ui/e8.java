package com.tencent.mm.plugin.sns.ui;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class e8 {

    /* renamed from: l */
    public com.tencent.mm.plugin.sns.ui.improve.component.h0 f158467l;

    /* renamed from: a */
    public long f158456a = 0;

    /* renamed from: b */
    public String f158457b = "";

    /* renamed from: c */
    public String f158458c = "";

    /* renamed from: d */
    public String f158459d = "";

    /* renamed from: e */
    public String f158460e = "";

    /* renamed from: f */
    public String f158461f = "";

    /* renamed from: g */
    public int f158462g = 0;

    /* renamed from: h */
    public int f158463h = 0;

    /* renamed from: i */
    public long f158464i = 0;

    /* renamed from: j */
    public long f158465j = 0;

    /* renamed from: k */
    public boolean f158466k = false;

    /* renamed from: m */
    public HashSet f158468m = new HashSet();

    public void a() {
        SnsMethodCalculate.markStartTimeMs("cleanResume", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        this.f158456a = 0L;
        SnsMethodCalculate.markEndTimeMs("cleanResume", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
    }

    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("getPullDownMode", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        boolean z16 = this.f158466k;
        SnsMethodCalculate.markEndTimeMs("getPullDownMode", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        return z16;
    }

    public boolean c() {
        SnsMethodCalculate.markStartTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        long j16 = this.f158456a;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResumeSnsControl", "resume time %d", Long.valueOf(jElapsedRealtime));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResumeSnsControl", "lastSnsTime %s limitSeq %s respMinSeq %s timeLastId %s position %s topy %s, unreadBottomSeq:%s, unreadTopSeq:%s, timeFirstId:%s, upLimitSeq:%s, isPullDownMode:%s", Long.valueOf(this.f158456a), this.f158457b, this.f158458c, Long.valueOf(this.f158464i), Integer.valueOf(this.f158462g), Integer.valueOf(this.f158463h), this.f158459d, this.f158460e, Long.valueOf(this.f158465j), this.f158461f, Boolean.valueOf(this.f158466k));
        this.f158468m = new HashSet();
        if (com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").getBoolean("SnsMMKVDeleteTable", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResumeSnsControl", "already delete table, need refresh", null);
            SnsMethodCalculate.markEndTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            return false;
        }
        if (this.f158466k) {
            if (jElapsedRealtime < 180000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResumeSnsControl", "timeLastId is %d ", Long.valueOf(this.f158464i));
                if (this.f158465j == 0 || this.f158464i == 0) {
                    SnsMethodCalculate.markEndTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                    return false;
                }
                com.tencent.mm.plugin.sns.model.l4.Jc().u(this.f158464i, -1);
                com.tencent.mm.plugin.sns.model.l4.Jc().t(this.f158465j);
                SnsMethodCalculate.markEndTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                return true;
            }
        } else if (jElapsedRealtime < 180000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResumeSnsControl", "timeLastId is %d ", Long.valueOf(this.f158464i));
            if (this.f158464i == 0) {
                SnsMethodCalculate.markEndTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                return false;
            }
            if (this.f158462g == 0 && !com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().l(68377, null))) {
                SnsMethodCalculate.markEndTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                return false;
            }
            com.tencent.mm.plugin.sns.model.l4.Jc().u(this.f158464i, -1);
            SnsMethodCalculate.markEndTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("resumeEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        return false;
    }
}
