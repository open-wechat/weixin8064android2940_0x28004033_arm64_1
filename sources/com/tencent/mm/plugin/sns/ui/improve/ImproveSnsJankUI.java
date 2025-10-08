package com.tencent.mm.plugin.sns.ui.improve;

import b04.a;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SNSJankReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsFrameJankReportStruct;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import oz3.s;
import vy3.b;
import vy3.c;
import vy3.e;
import wk5.i0;
import y4.d;
import y4.f;
import y4.g;
import y4.i;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/ImproveSnsJankUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Ly4/g;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public abstract class ImproveSnsJankUI extends MMSecDataActivity implements g {

    /* renamed from: s, reason: collision with root package name */
    public static int f158840s;

    /* renamed from: m, reason: collision with root package name */
    public i f158846m;

    /* renamed from: o, reason: collision with root package name */
    public long f158848o;

    /* renamed from: p, reason: collision with root package name */
    public long f158849p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f158850q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f158851r;

    /* renamed from: e, reason: collision with root package name */
    public final int f158841e = hashCode();

    /* renamed from: f, reason: collision with root package name */
    public long f158842f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f158843g = -1;

    /* renamed from: h, reason: collision with root package name */
    public final SNSJankReportStruct f158844h = new SNSJankReportStruct();

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f158845i = h.a(new c(this));

    /* renamed from: n, reason: collision with root package name */
    public final e f158847n = new e(0, 0, 0, 0, 0, 0, 0, 0, 255, null);

    public ImproveSnsJankUI() {
        String scrollWord = (3 & 2) != 0 ? "idle" : null;
        o.g(scrollWord, "scrollWord");
        this.f158851r = h.a(new b(this));
    }

    @Override // y4.g
    public void L3(d frameData) {
        SnsMethodCalculate.markStartTimeMs("onFrame", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        o.g(frameData, "frameData");
        e eVar = this.f158847n;
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        int i16 = eVar.f387209b;
        SnsMethodCalculate.markEndTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        SnsMethodCalculate.markStartTimeMs("setTotalFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        eVar.f387209b = i16 + 1;
        SnsMethodCalculate.markEndTimeMs("setTotalFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        if (this.f158850q) {
            SnsMethodCalculate.markStartTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            int i17 = eVar.f387215h;
            SnsMethodCalculate.markEndTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            SnsMethodCalculate.markStartTimeMs("setScrollFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            eVar.f387215h = i17 + 1;
            SnsMethodCalculate.markEndTimeMs("setScrollFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        }
        if (frameData.f429419c) {
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_jank_frame_report, false);
            long j16 = frameData.f429418b;
            if (zNa) {
                SnsFrameJankReportStruct snsFrameJankReportStruct = new SnsFrameJankReportStruct();
                snsFrameJankReportStruct.f57665d = snsFrameJankReportStruct.b("SessionId", String.valueOf(this.f158841e), true);
                s sVar = s.f323521a;
                SnsMethodCalculate.markStartTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
                String str = s.f323523c;
                SnsMethodCalculate.markEndTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
                snsFrameJankReportStruct.f57672k = snsFrameJankReportStruct.b("CpuInfo", str, true);
                snsFrameJankReportStruct.f57666e = frameData.f429417a;
                snsFrameJankReportStruct.f57667f = j16;
                snsFrameJankReportStruct.f57670i = snsFrameJankReportStruct.b("JankState", i0.t(frameData.f429420d.toString(), ",", ";", false, 4, null), true);
                snsFrameJankReportStruct.f57671j = a.f10577a.a() ? 1 : 2;
                if (frameData instanceof y4.e) {
                    snsFrameJankReportStruct.f57668g = ((y4.e) frameData).f429421e;
                }
                if (frameData instanceof f) {
                    snsFrameJankReportStruct.f57669h = ((f) frameData).f429423g;
                }
                snsFrameJankReportStruct.k();
            }
            SnsMethodCalculate.markStartTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            int i18 = eVar.f387212e;
            SnsMethodCalculate.markEndTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            SnsMethodCalculate.markStartTimeMs("setJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            eVar.f387212e = i18 + 1;
            SnsMethodCalculate.markEndTimeMs("setJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            SnsMethodCalculate.markStartTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            long j17 = eVar.f387213f;
            SnsMethodCalculate.markEndTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            long j18 = j16 / 1000000;
            SnsMethodCalculate.markStartTimeMs("setJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            eVar.f387213f = j17 + j18;
            SnsMethodCalculate.markEndTimeMs("setJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            if (this.f158850q) {
                SnsMethodCalculate.markStartTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
                int i19 = eVar.f387214g;
                SnsMethodCalculate.markEndTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
                SnsMethodCalculate.markStartTimeMs("setScrollJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
                eVar.f387214g = i19 + 1;
                SnsMethodCalculate.markEndTimeMs("setScrollJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
                SnsMethodCalculate.markStartTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
                long j19 = eVar.f387211d;
                SnsMethodCalculate.markEndTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
                SnsMethodCalculate.markStartTimeMs("setPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
                eVar.f387211d = j19 + j18;
                SnsMethodCalculate.markEndTimeMs("setPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            }
            m2.j("MicroMsg.SnsJankActivity", "jank frame:" + frameData, null);
        }
        SnsMethodCalculate.frameClear();
        SnsMethodCalculate.markEndTimeMs("onFrame", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
    }

    public final float L6() {
        SnsMethodCalculate.markStartTimeMs("getRefreshRate", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        float fFloatValue = ((Number) ((n) this.f158845i).getValue()).floatValue();
        SnsMethodCalculate.markEndTimeMs("getRefreshRate", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        return fFloatValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0150  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        super.onDestroy();
        StringBuilder sb6 = new StringBuilder("onDestroy PageEnterCount:");
        sb6.append(f158840s);
        sb6.append(" jank info:\nfreshRate:");
        sb6.append(L6());
        sb6.append('\n');
        e eVar = this.f158847n;
        sb6.append(eVar);
        m2.j("MicroMsg.SnsJankActivity", sb6.toString(), null);
        this.f158846m = null;
        String strValueOf = String.valueOf(this.f158841e);
        SNSJankReportStruct sNSJankReportStruct = this.f158844h;
        sNSJankReportStruct.f57224r = sNSJankReportStruct.b("SessionId", strValueOf, true);
        s sVar = s.f323521a;
        SnsMethodCalculate.markStartTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        String str = s.f323523c;
        SnsMethodCalculate.markEndTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.improve.report.ImproveSnsMethodReport");
        sNSJankReportStruct.f57227u = sNSJankReportStruct.b("CpuInfo", str, true);
        sNSJankReportStruct.f57222p = System.currentTimeMillis();
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        long j16 = eVar.f387210c;
        SnsMethodCalculate.markEndTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57212f = (int) j16;
        SnsMethodCalculate.markStartTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        long j17 = eVar.f387213f;
        SnsMethodCalculate.markEndTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57213g = (int) j17;
        SnsMethodCalculate.markStartTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        long j18 = eVar.f387211d;
        SnsMethodCalculate.markEndTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57214h = (int) j18;
        SnsMethodCalculate.markStartTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        int i16 = eVar.f387209b;
        SnsMethodCalculate.markEndTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57215i = i16;
        SnsMethodCalculate.markStartTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        int i17 = eVar.f387212e;
        SnsMethodCalculate.markEndTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57216j = i17;
        SnsMethodCalculate.markStartTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        int i18 = eVar.f387215h;
        SnsMethodCalculate.markEndTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57217k = i18;
        SnsMethodCalculate.markStartTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        int i19 = eVar.f387214g;
        SnsMethodCalculate.markEndTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57218l = i19;
        SnsMethodCalculate.markStartTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        long j19 = eVar.f387208a;
        SnsMethodCalculate.markEndTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        sNSJankReportStruct.f57220n = (int) j19;
        int i26 = f158840s;
        f158840s = i26 + 1;
        sNSJankReportStruct.f57225s = i26;
        sNSJankReportStruct.f57226t = a.f10577a.a() ? 1 : 2;
        sNSJankReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        m2.j("MicroMsg.SnsJankActivity", "[" + hashCode() + "]onPause", null);
        super.onPause();
        i iVar = this.f158846m;
        if (iVar != null) {
            iVar.a(false);
        }
        e eVar = this.f158847n;
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        long j16 = eVar.f387208a;
        SnsMethodCalculate.markEndTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        long jCurrentTimeMillis = j16 + (System.currentTimeMillis() - this.f158848o);
        SnsMethodCalculate.markStartTimeMs("setPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        eVar.f387208a = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("setPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        m2.j("MicroMsg.SnsJankActivity", "[" + hashCode() + "]onResume", null);
        super.onResume();
        i iVar = this.f158846m;
        if (iVar != null) {
            iVar.a(true);
        }
        this.f158848o = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        super.onWindowFocusChanged(z16);
        if (this.f158843g < 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f158843g = jCurrentTimeMillis;
            long j16 = this.f158842f;
            if (j16 > 0) {
                int i16 = (int) (jCurrentTimeMillis - j16);
                SNSJankReportStruct sNSJankReportStruct = this.f158844h;
                sNSJankReportStruct.f57223q = i16;
                m2.j("MicroMsg.SnsJankActivity", "[" + hashCode() + "]enter page cost:" + sNSJankReportStruct.f57223q, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
    }
}
