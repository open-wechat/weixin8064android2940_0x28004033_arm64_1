package com.tencent.mm.accessibility;

import com.tencent.mm.accessibility.feature.DisplayReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import di5.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kq1.a;
import lq1.v;
import ph5.c1;
import ph5.d0;
import wk5.n0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0004J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/accessibility/ReportDisplayManager;", "", "Lcom/tencent/mm/accessibility/feature/DisplayReportInfo;", "recordInfo", "Loh5/f0;", "pushPutMMKVData", "onAppForeground", "", "hasData", "clearData", "", "getNeedReportInfo", "", "DISPLAY_EVENT_ADDED", "I", "DISPLAY_EVENT_REMOVED", "Lcom/tencent/mm/sdk/platformtools/r4;", "kotlin.jvm.PlatformType", "mmkv", "Lcom/tencent/mm/sdk/platformtools/r4;", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ReportDisplayManager {
    private static final int DISPLAY_EVENT_ADDED = 1;
    private static final int DISPLAY_EVENT_REMOVED = 2;
    public static final ReportDisplayManager INSTANCE = new ReportDisplayManager();
    private static final r4 mmkv = r4.H("MicroMsg.ReportDisplayManager");

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/feature/DisplayReportInfo;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.ReportDisplayManager$getNeedReportInfo$1, reason: invalid class name */
    public static final class AnonymousClass1 extends q implements l {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // di5.l
        public final CharSequence invoke(DisplayReportInfo it) {
            o.g(it, "it");
            return it.toXml();
        }
    }

    private ReportDisplayManager() {
    }

    public final void clearData() {
        if (hasData()) {
            m2.j("MicroMsg.ReportDisplayManager", "hasData! clearAll", null);
            mmkv.d();
        }
    }

    public final List<DisplayReportInfo> getNeedReportInfo() {
        r4 r4Var = mmkv;
        String[] strArrB = r4Var.b();
        o.f(strArrB, "allKeys(...)");
        if (strArrB.length == 0) {
            m2.j("MicroMsg.ReportDisplayManager", "[getNeedReportInfo] empty", null);
            return new ArrayList();
        }
        String[] strArrB2 = r4Var.b();
        o.f(strArrB2, "allKeys(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : strArrB2) {
            String string = mmkv.getString(str, "");
            if (string != null) {
                arrayList.add(string);
            }
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            o.d((String) obj);
            if (!n0.K(r7)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        for (String str2 : arrayList2) {
            DisplayReportInfo displayReportInfo = new DisplayReportInfo();
            o.d(str2);
            displayReportInfo.fromXml(str2);
            arrayList3.add(displayReportInfo);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            String displayName = ((DisplayReportInfo) obj2).getDisplayName();
            if (!(displayName == null || n0.K(displayName))) {
                arrayList4.add(obj2);
            }
        }
        m2.j("MicroMsg.ReportDisplayManager", "[getNeedReportInfo] success: ".concat(ph5.n0.e0(arrayList4, null, null, null, 0, null, AnonymousClass1.INSTANCE, 31, null)), null);
        return arrayList4;
    }

    public final boolean hasData() {
        return mmkv.g() > 0;
    }

    public final void onAppForeground() {
        if (hasData()) {
            m2.j("MicroMsg.ReportDisplayManager", "hasData! onAppForeground", null);
            for (DisplayReportInfo displayReportInfo : getNeedReportInfo()) {
                String strValueOf = String.valueOf(displayReportInfo.getDisplayId());
                m2.j("MicroMsg.ReportDisplayManager", "realReport[" + displayReportInfo.toXml() + ']', null);
                if (displayReportInfo.getDuration() == 0) {
                    m2.j("MicroMsg.ReportDisplayManager", "realReport[skip]", null);
                    if (System.currentTimeMillis() >= displayReportInfo.getStartTimeMs()) {
                        long j16 = 60;
                        if (System.currentTimeMillis() - displayReportInfo.getStartTimeMs() > 1 * 24 * j16 * 1000 * j16) {
                        }
                    }
                    m2.j("MicroMsg.ReportDisplayManager", "realReport[wrong timeMs], remove key", null);
                    mmkv.remove(strValueOf);
                } else {
                    ((a) ((v) bv4.n0.c(v.class))).lc("screen_record_rpt", c1.j(new oh5.l("displayId", Integer.valueOf(displayReportInfo.getDisplayId())), new oh5.l("displayName", displayReportInfo.getDisplayName()), new oh5.l("displayOwnerPackage", displayReportInfo.getDisplayOwnerPackage()), new oh5.l("displayEventType", Integer.valueOf(displayReportInfo.getDisplayEventType())), new oh5.l("startTimeMs", Long.valueOf(displayReportInfo.getStartTimeMs())), new oh5.l("duration", Long.valueOf(displayReportInfo.getDuration()))), 33811);
                    m2.j("MicroMsg.ReportDisplayManager", "realReport[" + strValueOf + ']', null);
                    mmkv.remove(strValueOf);
                }
            }
        }
    }

    public final void pushPutMMKVData(DisplayReportInfo recordInfo) {
        o.g(recordInfo, "recordInfo");
        m2.j("MicroMsg.ReportDisplayManager", "[pushPutMMKVData]", null);
        String strValueOf = String.valueOf(recordInfo.getDisplayId());
        boolean z16 = true;
        if (recordInfo.getDisplayEventType() == 1) {
            String displayName = recordInfo.getDisplayName();
            if (displayName != null && !n0.K(displayName)) {
                z16 = false;
            }
            if (z16) {
                m2.j("MicroMsg.ReportDisplayManager", "[pushPutMMKVData] add skip", null);
                return;
            }
            recordInfo.setStartTimeMs(System.currentTimeMillis());
            mmkv.putString(strValueOf, recordInfo.toXml());
            m2.j("MicroMsg.ReportDisplayManager", "[pushPutMMKVData] add success: " + recordInfo.toXml(), null);
            return;
        }
        if (recordInfo.getDisplayEventType() == 2) {
            r4 r4Var = mmkv;
            if (!r4Var.f(strValueOf)) {
                m2.j("MicroMsg.ReportDisplayManager", "[pushPutMMKVData] remove skip", null);
                return;
            }
            DisplayReportInfo displayReportInfo = new DisplayReportInfo();
            String string = r4Var.getString(strValueOf, "");
            displayReportInfo.fromXml(string != null ? string : "");
            displayReportInfo.setDuration(System.currentTimeMillis() - displayReportInfo.getStartTimeMs());
            r4Var.putString(strValueOf, displayReportInfo.toXml());
            m2.j("MicroMsg.ReportDisplayManager", "[pushPutMMKVData] remove success: " + recordInfo.toXml(), null);
        }
    }
}
