package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.autogen.events.SnsPostInfoEvent;
import com.tencent.mm.autogen.mmdata.rpt.MMImageExifInfoStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jw;
import java.util.HashMap;
import java.util.Iterator;
import pw3.x0;

/* loaded from: classes4.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsPostInfoEvent f155250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsPostReportLogic$1 f155251e;

    public t(SnsPostReportLogic$1 snsPostReportLogic$1, SnsPostInfoEvent snsPostInfoEvent) {
        this.f155251e = snsPostReportLogic$1;
        this.f155250d = snsPostInfoEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic$1$1");
        v vVar = this.f155251e.f155073d;
        jw jwVar = this.f155250d.f52169g;
        long j16 = jwVar.f213333a;
        HashMap map = jwVar.f213335c;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic");
        vVar.getClass();
        SnsMethodCalculate.markStartTimeMs("reportSnsImageExif", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic");
        if (map != null && !map.isEmpty()) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                u uVar = (u) vVar.f155255a.remove(Integer.valueOf(iIntValue));
                if (uVar != null) {
                    String str = uVar.f155253b;
                    if (!x8.K0(str)) {
                        try {
                            i16 = ((Integer) map.get(Integer.valueOf(iIntValue))).intValue() == 1 ? 1 : 2;
                        } catch (Exception unused) {
                            i16 = 0;
                        }
                        MMImageExifInfoStruct mMImageExifInfoStruct = new MMImageExifInfoStruct(str);
                        mMImageExifInfoStruct.B = mMImageExifInfoStruct.b("publishId", x0.t0(j16), true);
                        mMImageExifInfoStruct.f55971r = i16;
                        mMImageExifInfoStruct.C = uVar.f155252a;
                        mMImageExifInfoStruct.k();
                        m2.j("MicroMsg.SnsPostReportLogic", "report sns image exif [%s]", mMImageExifInfoStruct.n());
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportSnsImageExif", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic$1$1");
    }
}
