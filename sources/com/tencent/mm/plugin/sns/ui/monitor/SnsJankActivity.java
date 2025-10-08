package com.tencent.mm.plugin.sns.ui.monitor;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AbsListView;
import bv4.n0;
import c70.x2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SNSJankReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsFrameJankReportStruct;
import com.tencent.mm.feature.performance.q1;
import com.tencent.mm.plugin.secdata.ui.WxPresenterSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y;
import com.tencent.mm.sdk.platformtools.z;
import gx3.r;
import i04.a;
import i04.b;
import i04.c;
import i04.d;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.g2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.h;
import oh5.n;
import oy1.e;
import ri.m;
import wk5.i0;
import y4.f;
import y4.g;
import y4.i;
import y4.s;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\nB\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/monitor/SnsJankActivity;", "Lcom/tencent/mm/plugin/secdata/ui/WxPresenterSecDataActivity;", "Ly4/g;", "Landroid/widget/AbsListView$OnScrollListener;", "Landroid/view/View;", "root", "Loh5/f0;", "bindJankView", "<init>", "()V", "i04/c", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public abstract class SnsJankActivity extends WxPresenterSecDataActivity implements g, AbsListView.OnScrollListener {

    /* renamed from: t, reason: collision with root package name */
    public static final c f159934t = new c(null);

    /* renamed from: u, reason: collision with root package name */
    public static s f159935u;

    /* renamed from: v, reason: collision with root package name */
    public static int f159936v;

    /* renamed from: n, reason: collision with root package name */
    public i f159942n;

    /* renamed from: q, reason: collision with root package name */
    public long f159945q;

    /* renamed from: r, reason: collision with root package name */
    public long f159946r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f159947s;

    /* renamed from: f, reason: collision with root package name */
    public final int f159937f = hashCode();

    /* renamed from: g, reason: collision with root package name */
    public long f159938g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f159939h = -1;

    /* renamed from: i, reason: collision with root package name */
    public final SNSJankReportStruct f159940i = new SNSJankReportStruct();

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f159941m = h.a(new d(this));

    /* renamed from: o, reason: collision with root package name */
    public final a f159943o = new a(0, 0, 0, 0, 0, 0, 0, 0, 255, null);

    /* renamed from: p, reason: collision with root package name */
    public final b f159944p = new b(0, null, 3, null);

    @Override // y4.g
    public void L3(y4.d frameData) {
        SnsMethodCalculate.markStartTimeMs("onFrame", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        o.g(frameData, "frameData");
        a aVar = this.f159943o;
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        int i16 = aVar.f265995b;
        SnsMethodCalculate.markEndTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        SnsMethodCalculate.markStartTimeMs("setTotalFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        aVar.f265995b = i16 + 1;
        SnsMethodCalculate.markEndTimeMs("setTotalFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        if (this.f159947s) {
            SnsMethodCalculate.markStartTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            int i17 = aVar.f266001h;
            SnsMethodCalculate.markEndTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            SnsMethodCalculate.markStartTimeMs("setScrollFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            aVar.f266001h = i17 + 1;
            SnsMethodCalculate.markEndTimeMs("setScrollFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        }
        if (frameData.f429419c) {
            boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_jank_frame_report, false);
            long j16 = frameData.f429418b;
            if (zNa) {
                SnsFrameJankReportStruct snsFrameJankReportStruct = new SnsFrameJankReportStruct();
                snsFrameJankReportStruct.f57665d = snsFrameJankReportStruct.b("SessionId", String.valueOf(this.f159937f), true);
                e04.b bVar = e04.b.f217659a;
                SnsMethodCalculate.markStartTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
                String str = e04.b.f217661c;
                SnsMethodCalculate.markEndTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
                snsFrameJankReportStruct.f57672k = snsFrameJankReportStruct.b("CpuInfo", str, true);
                snsFrameJankReportStruct.f57666e = frameData.f429417a;
                snsFrameJankReportStruct.f57667f = j16;
                snsFrameJankReportStruct.f57670i = snsFrameJankReportStruct.b("JankState", i0.t(frameData.f429420d.toString(), ",", ";", false, 4, null), true);
                snsFrameJankReportStruct.f57671j = b04.a.f10577a.a() ? 1 : 2;
                if (frameData instanceof y4.e) {
                    snsFrameJankReportStruct.f57668g = ((y4.e) frameData).f429421e;
                }
                if (frameData instanceof f) {
                    snsFrameJankReportStruct.f57669h = ((f) frameData).f429423g;
                }
                snsFrameJankReportStruct.k();
            }
            SnsMethodCalculate.markStartTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            int i18 = aVar.f265998e;
            SnsMethodCalculate.markEndTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            SnsMethodCalculate.markStartTimeMs("setJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            aVar.f265998e = i18 + 1;
            SnsMethodCalculate.markEndTimeMs("setJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            SnsMethodCalculate.markStartTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            long j17 = aVar.f265999f;
            SnsMethodCalculate.markEndTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            long j18 = j16 / 1000000;
            SnsMethodCalculate.markStartTimeMs("setJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            aVar.f265999f = j17 + j18;
            SnsMethodCalculate.markEndTimeMs("setJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            if (this.f159947s) {
                SnsMethodCalculate.markStartTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                int i19 = aVar.f266000g;
                SnsMethodCalculate.markEndTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                SnsMethodCalculate.markStartTimeMs("setScrollJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                aVar.f266000g = i19 + 1;
                SnsMethodCalculate.markEndTimeMs("setScrollJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                SnsMethodCalculate.markStartTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                long j19 = aVar.f265997d;
                SnsMethodCalculate.markEndTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                SnsMethodCalculate.markStartTimeMs("setPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                aVar.f265997d = j19 + j18;
                SnsMethodCalculate.markEndTimeMs("setPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            }
            m2.j("MicroMsg.SnsJankActivity", "jank frame:" + frameData, null);
        }
        SnsMethodCalculate.frameClear();
        SnsMethodCalculate.markEndTimeMs("onFrame", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    public final float L6() {
        SnsMethodCalculate.markStartTimeMs("getRefreshRate", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        float fFloatValue = ((Number) ((n) this.f159941m).getValue()).floatValue();
        SnsMethodCalculate.markEndTimeMs("getRefreshRate", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        return fFloatValue;
    }

    public final void bindJankView(View root) {
        SnsMethodCalculate.markStartTimeMs("bindJankView", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        o.g(root, "root");
        m2.j("MicroMsg.SnsJankActivity", "bindJankView", null);
        if (((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_jank_global_report, false)) {
            ViewParent parent = root.getParent();
            while (parent instanceof View) {
                root = parent;
                parent = root.getParent();
            }
            Object tag = root.getTag(R.id.jid);
            if (tag == null) {
                tag = new s();
                root.setTag(R.id.jid, tag);
            }
            f159935u = (s) tag;
            Window window = getWindow();
            o.f(window, "getWindow(...)");
            o0 o0Var = p1.f293214a;
            this.f159942n = new i(window, g2.a(b0.f293133a), this, null);
        }
        SnsMethodCalculate.markEndTimeMs("bindJankView", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    @Override // com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        yz3.a.f440687a = y0.b();
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        this.f159938g = getIntent().getLongExtra("sns_jump_timestamp", -1L);
        int iL6 = (int) L6();
        SNSJankReportStruct sNSJankReportStruct = this.f159940i;
        sNSJankReportStruct.f57219m = iL6;
        sNSJankReportStruct.f57221o = System.currentTimeMillis();
        sNSJankReportStruct.f57228v = 2;
        sNSJankReportStruct.f57230x = sNSJankReportStruct.b("UniqueKey", y.a(z.f182616a, vj0.a.f383346f) + '|' + z.f182620e, true);
        e04.b bVar = e04.b.f217659a;
        int iL62 = (int) L6();
        SnsMethodCalculate.markStartTimeMs("setRefreshRate", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        e04.b.f217662d = iL62;
        SnsMethodCalculate.markEndTimeMs("setRefreshRate", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        if (!r.f256899b) {
            ((q1) ((x2) n0.c(x2.class))).aa(r.f256898a);
            r.f256899b = true;
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        m2.j("MicroMsg.SnsJankActivity", "[" + hashCode() + "]onCreate clickJumpToPageTimeMs:" + this.f159938g, null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    @Override // com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        if (r.f256899b) {
            x2 x2Var = (x2) n0.c(x2.class);
            r rVar = r.f256898a;
            q1 q1Var = (q1) x2Var;
            m mVar = q1Var.f63688d;
            if (mVar == null || !mVar.f346037d) {
                Object[] objArr = new Object[1];
                m mVar2 = q1Var.f63688d;
                objArr[0] = mVar2 == null ? "null" : Boolean.valueOf(mVar2.f346037d);
                m2.s("FrameTraceService", "unregister failed, frameTrace=%s", objArr);
            } else {
                q1Var.f63688d.l(rVar, false);
            }
            r.f256899b = false;
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.report.SnsDropFrameReporter");
        m2.j("MicroMsg.SnsJankActivity", "onDestroy PageEnterCount:" + f159936v + " jank info:\n\u7cfb\u7edf\u5237\u65b0\u7387:" + L6() + '\n' + this.f159943o, null);
        super.onDestroy();
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        x0 x0Var = yz3.a.f440687a;
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        yz3.a.f440687a = null;
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineCoroutines");
        this.f159942n = null;
        if (((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_jank_global_report, false)) {
            SNSJankReportStruct sNSJankReportStruct = this.f159940i;
            sNSJankReportStruct.f57224r = sNSJankReportStruct.b("SessionId", String.valueOf(this.f159937f), true);
            SNSJankReportStruct sNSJankReportStruct2 = this.f159940i;
            e04.b bVar = e04.b.f217659a;
            SnsMethodCalculate.markStartTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
            String str = e04.b.f217661c;
            SnsMethodCalculate.markEndTimeMs("getCpuName", "com.tencent.mm.plugin.sns.ui.item.improve.report.SnsMethodReport");
            sNSJankReportStruct2.f57227u = sNSJankReportStruct2.b("CpuInfo", str, true);
            this.f159940i.f57222p = System.currentTimeMillis();
            SNSJankReportStruct sNSJankReportStruct3 = this.f159940i;
            a aVar = this.f159943o;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            long j16 = aVar.f265996c;
            SnsMethodCalculate.markEndTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct3.f57212f = (int) j16;
            SNSJankReportStruct sNSJankReportStruct4 = this.f159940i;
            a aVar2 = this.f159943o;
            aVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            long j17 = aVar2.f265999f;
            SnsMethodCalculate.markEndTimeMs("getJankFrameTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct4.f57213g = (int) j17;
            SNSJankReportStruct sNSJankReportStruct5 = this.f159940i;
            a aVar3 = this.f159943o;
            aVar3.getClass();
            SnsMethodCalculate.markStartTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            long j18 = aVar3.f265997d;
            SnsMethodCalculate.markEndTimeMs("getPageScrollJankTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct5.f57214h = (int) j18;
            SNSJankReportStruct sNSJankReportStruct6 = this.f159940i;
            a aVar4 = this.f159943o;
            aVar4.getClass();
            SnsMethodCalculate.markStartTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            int i16 = aVar4.f265995b;
            SnsMethodCalculate.markEndTimeMs("getTotalFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct6.f57215i = i16;
            SNSJankReportStruct sNSJankReportStruct7 = this.f159940i;
            a aVar5 = this.f159943o;
            aVar5.getClass();
            SnsMethodCalculate.markStartTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            int i17 = aVar5.f265998e;
            SnsMethodCalculate.markEndTimeMs("getJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct7.f57216j = i17;
            SNSJankReportStruct sNSJankReportStruct8 = this.f159940i;
            a aVar6 = this.f159943o;
            aVar6.getClass();
            SnsMethodCalculate.markStartTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            int i18 = aVar6.f266001h;
            SnsMethodCalculate.markEndTimeMs("getScrollFrameCount", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct8.f57217k = i18;
            SNSJankReportStruct sNSJankReportStruct9 = this.f159940i;
            a aVar7 = this.f159943o;
            aVar7.getClass();
            SnsMethodCalculate.markStartTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            int i19 = aVar7.f266000g;
            SnsMethodCalculate.markEndTimeMs("getScrollJankFrame", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct9.f57218l = i19;
            SNSJankReportStruct sNSJankReportStruct10 = this.f159940i;
            a aVar8 = this.f159943o;
            aVar8.getClass();
            SnsMethodCalculate.markStartTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            long j19 = aVar8.f265994a;
            SnsMethodCalculate.markEndTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            sNSJankReportStruct10.f57220n = (int) j19;
            SNSJankReportStruct sNSJankReportStruct11 = this.f159940i;
            int i26 = f159936v;
            f159936v = i26 + 1;
            sNSJankReportStruct11.f57225s = i26;
            sNSJankReportStruct11.f57226t = b04.a.f10577a.a() ? 1 : 2;
            this.f159940i.k();
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    @Override // com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        m2.j("MicroMsg.SnsJankActivity", "[" + hashCode() + "]onPause", null);
        super.onPause();
        i iVar = this.f159942n;
        if (iVar != null) {
            iVar.a(false);
        }
        a aVar = this.f159943o;
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        long j16 = aVar.f265994a;
        SnsMethodCalculate.markEndTimeMs("getPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        long jCurrentTimeMillis = j16 + (System.currentTimeMillis() - this.f159945q);
        SnsMethodCalculate.markStartTimeMs("setPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        aVar.f265994a = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("setPageTotalTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    @Override // com.tencent.mm.kiss.WxPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        m2.j("MicroMsg.SnsJankActivity", "[" + hashCode() + "]onResume", null);
        super.onResume();
        i iVar = this.f159942n;
        if (iVar != null) {
            iVar.a(true);
        }
        this.f159945q = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/monitor/SnsJankActivity", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/monitor/SnsJankActivity", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/monitor/SnsJankActivity", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        b bVar = this.f159944p;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        SnsMethodCalculate.markEndTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        if (bVar.f266002a != i16) {
            c cVar = f159934t;
            SnsMethodCalculate.markStartTimeMs("getScrollWord", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
            String str2 = bVar.f266003b;
            SnsMethodCalculate.markEndTimeMs("getScrollWord", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
            cVar.b(str2);
            if (i16 == 1) {
                str = "onScrollStateChanged";
                bVar.a("scroll");
                SnsMethodCalculate.markStartTimeMs("startScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
                if (!this.f159947s) {
                    this.f159947s = true;
                    this.f159946r = System.currentTimeMillis();
                }
                SnsMethodCalculate.markEndTimeMs("startScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
            } else if (i16 != 2) {
                bVar.a("idle");
                SnsMethodCalculate.markStartTimeMs("stopScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
                if (this.f159947s) {
                    this.f159947s = false;
                    a aVar = this.f159943o;
                    aVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                    long j16 = aVar.f265996c;
                    SnsMethodCalculate.markEndTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                    str = "onScrollStateChanged";
                    long jCurrentTimeMillis = j16 + (System.currentTimeMillis() - this.f159946r);
                    SnsMethodCalculate.markStartTimeMs("setPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                    aVar.f265996c = jCurrentTimeMillis;
                    SnsMethodCalculate.markEndTimeMs("setPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
                } else {
                    str = "onScrollStateChanged";
                }
                SnsMethodCalculate.markEndTimeMs("stopScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
            } else {
                str = "onScrollStateChanged";
                bVar.a("fling");
                SnsMethodCalculate.markStartTimeMs("startScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
                if (!this.f159947s) {
                    this.f159947s = true;
                    this.f159946r = System.currentTimeMillis();
                }
                SnsMethodCalculate.markEndTimeMs("startScroll", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
            }
            SnsMethodCalculate.markStartTimeMs("getScrollWord", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
            String str3 = bVar.f266003b;
            SnsMethodCalculate.markEndTimeMs("getScrollWord", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
            SnsMethodCalculate.markStartTimeMs("addState$default", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
            cVar.a(str3, "");
            SnsMethodCalculate.markEndTimeMs("addState$default", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity$Companion");
        } else {
            str = "onScrollStateChanged";
        }
        String str4 = str;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/monitor/SnsJankActivity", "android/widget/AbsListView$OnScrollListener", str4, "(Landroid/widget/AbsListView;I)V");
        SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
        super.onWindowFocusChanged(z16);
        if (this.f159939h < 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f159939h = jCurrentTimeMillis;
            long j16 = this.f159938g;
            if (j16 > 0) {
                int i16 = (int) (jCurrentTimeMillis - j16);
                SNSJankReportStruct sNSJankReportStruct = this.f159940i;
                sNSJankReportStruct.f57223q = i16;
                m2.j("MicroMsg.SnsJankActivity", "[" + hashCode() + "]enter page cost:" + sNSJankReportStruct.f57223q, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.monitor.SnsJankActivity");
    }
}
