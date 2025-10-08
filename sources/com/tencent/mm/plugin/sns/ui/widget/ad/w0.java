package com.tencent.mm.plugin.sns.ui.widget.ad;

import com.tencent.mm.autogen.mmdata.rpt.SnsAdClickCoordinateInfoReportStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f161212e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f161213f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f161214g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f161215h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f161216i;

    public w0(AdRoundedCornerFrameLayout adRoundedCornerFrameLayout, int i16, int i17, int i18, int i19, int i26, SnsInfo snsInfo) {
        this.f161211d = i16;
        this.f161212e = i17;
        this.f161213f = i18;
        this.f161214g = i19;
        this.f161215h = i26;
        this.f161216i = snsInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsInfo snsInfo = this.f161216i;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout$1");
        try {
            SnsAdClickCoordinateInfoReportStruct snsAdClickCoordinateInfoReportStruct = new SnsAdClickCoordinateInfoReportStruct();
            snsAdClickCoordinateInfoReportStruct.f57517d = this.f161211d;
            snsAdClickCoordinateInfoReportStruct.f57518e = this.f161212e;
            snsAdClickCoordinateInfoReportStruct.f57519f = this.f161213f;
            snsAdClickCoordinateInfoReportStruct.f57520g = this.f161214g;
            snsAdClickCoordinateInfoReportStruct.f57521h = this.f161215h;
            snsAdClickCoordinateInfoReportStruct.f57522i = snsAdClickCoordinateInfoReportStruct.b("SnsId", pw3.x0.t0(snsInfo.field_snsId), true);
            snsAdClickCoordinateInfoReportStruct.f57523j = snsAdClickCoordinateInfoReportStruct.b("Uxinfo", snsInfo.getUxinfo(), true);
            snsAdClickCoordinateInfoReportStruct.f57524k = snsAdClickCoordinateInfoReportStruct.b("Extra1", "", true);
            snsAdClickCoordinateInfoReportStruct.f57525l = snsAdClickCoordinateInfoReportStruct.b("Extra2", "", true);
            snsAdClickCoordinateInfoReportStruct.k();
        } catch (Throwable th6) {
            m2.e("AdRoundedCornerFrameLayout", "reportClickCoordinate, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.ad.AdRoundedCornerFrameLayout$1");
    }
}
