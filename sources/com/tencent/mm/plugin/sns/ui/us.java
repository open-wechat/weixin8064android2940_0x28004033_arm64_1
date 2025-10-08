package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class us {

    /* renamed from: a, reason: collision with root package name */
    public boolean f160712a = true;

    /* renamed from: b, reason: collision with root package name */
    public String f160713b = "";

    /* renamed from: c, reason: collision with root package name */
    public int f160714c;

    /* renamed from: d, reason: collision with root package name */
    public long f160715d;

    /* renamed from: e, reason: collision with root package name */
    public int f160716e;

    /* renamed from: f, reason: collision with root package name */
    public int f160717f;

    /* renamed from: g, reason: collision with root package name */
    public long f160718g;

    /* renamed from: h, reason: collision with root package name */
    public long f160719h;

    /* renamed from: i, reason: collision with root package name */
    public int f160720i;

    /* renamed from: j, reason: collision with root package name */
    public long f160721j;

    /* renamed from: k, reason: collision with root package name */
    public int f160722k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160723l;

    public us(SnsTimeLineUI snsTimeLineUI, cq cqVar) {
        this.f160723l = snsTimeLineUI;
    }

    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("entranceFinish", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
        if (!this.f160712a) {
            SnsMethodCalculate.markEndTimeMs("entranceFinish", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
            return;
        }
        this.f160717f = i16;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f160718g = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("entranceFinish", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
    }

    public void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("hitDialog", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
        if (!this.f160712a) {
            SnsMethodCalculate.markEndTimeMs("hitDialog", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
            return;
        }
        d();
        this.f160714c = 3;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f160721j = System.currentTimeMillis();
        this.f160722k = i16;
        SnsMethodCalculate.markEndTimeMs("hitDialog", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
    }

    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("hitEntrance", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
        if (!this.f160712a) {
            SnsMethodCalculate.markEndTimeMs("hitEntrance", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
            return;
        }
        d();
        this.f160714c = 2;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f160719h = System.currentTimeMillis();
        this.f160720i = i16;
        SnsMethodCalculate.markEndTimeMs("hitEntrance", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
        this.f160714c = 0;
        this.f160715d = 0L;
        this.f160716e = -1;
        this.f160717f = 0;
        this.f160718g = 0L;
        this.f160719h = 0L;
        this.f160720i = 0;
        this.f160721j = 0L;
        this.f160722k = 0;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
        String str = this.f160713b + "," + this.f160714c + "," + this.f160715d + "," + this.f160716e + "," + this.f160717f + "," + this.f160718g + "," + this.f160719h + "," + this.f160720i + "," + this.f160721j + "," + this.f160722k + ",0";
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$WeishiReportScene");
        return str;
    }
}
