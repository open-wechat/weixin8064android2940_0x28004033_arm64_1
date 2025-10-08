package gx3;

import com.tencent.mm.autogen.mmdata.rpt.MM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public static final w0 f256930a = new w0();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f256931b = new ArrayList();

    public final void a(int i16, float f16) {
        SnsMethodCalculate.markStartTimeMs("addAction", "com.tencent.mm.plugin.sns.report.SnsScaleReporter");
        m2.j("MicroMsg.SnsScaleReporter", "addAction >> " + i16 + ", " + f16, null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append(';');
        sb6.append(f16);
        f256931b.add(sb6.toString());
        SnsMethodCalculate.markEndTimeMs("addAction", "com.tencent.mm.plugin.sns.report.SnsScaleReporter");
    }

    public final void b(int i16, int i17, String snsId, int i18) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.report.SnsScaleReporter");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        m2.j("MicroMsg.SnsScaleReporter", "report >> " + i16 + ", " + i17 + " snsId:" + snsId + " index:" + i18, null);
        ArrayList arrayList = f256931b;
        if (arrayList.isEmpty()) {
            m2.j("MicroMsg.SnsScaleReporter", "report >> no action", null);
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.report.SnsScaleReporter");
            return;
        }
        MM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct = new MM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct();
        mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56034e = i17;
        mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56033d = i16;
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i19 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i26 = i19 + 1;
            if (i19 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append((String) next);
            if (i19 < arrayList.size() - 1) {
                sb6.append("#");
            }
            i19 = i26;
        }
        arrayList.clear();
        mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56035f = mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.b("ActionAndScales", sb6.toString(), true);
        mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56036g = mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.b("SnsFeedId", snsId, true);
        mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.f56037h = i18;
        mM_SCROLLVIEW_ZOOM_REPORT_LOGIDStruct.k();
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.report.SnsScaleReporter");
    }
}
