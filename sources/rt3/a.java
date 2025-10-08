package rt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public l f349552a;

    public final boolean a(int i16) {
        SnsMethodCalculate.markStartTimeMs("acceptResourceType", "com.tencent.mm.plugin.sns.ad.preload.detector.AdPreloadResourceDetector");
        if (i16 == 1) {
            SnsMethodCalculate.markEndTimeMs("acceptResourceType", "com.tencent.mm.plugin.sns.ad.preload.detector.AdPreloadResourceDetector");
            return true;
        }
        l lVar = this.f349552a;
        boolean z16 = false;
        if (lVar != null && !((Boolean) lVar.invoke(Integer.valueOf(i16))).booleanValue()) {
            z16 = true;
        }
        boolean z17 = !z16;
        SnsMethodCalculate.markEndTimeMs("acceptResourceType", "com.tencent.mm.plugin.sns.ad.preload.detector.AdPreloadResourceDetector");
        return z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List b(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rt3.a.b(java.lang.Object):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.Object r25, java.util.List r26, boolean r27, java.lang.String r28) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rt3.a.c(java.lang.Object, java.util.List, boolean, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r9, int r10, java.lang.String r11, java.lang.Object r12, boolean r13, java.lang.String r14, java.util.List r15) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rt3.a.d(int, int, java.lang.String, java.lang.Object, boolean, java.lang.String, java.util.List):void");
    }

    public final void e(l filter) {
        SnsMethodCalculate.markStartTimeMs("setResourceTypeFilter", "com.tencent.mm.plugin.sns.ad.preload.detector.AdPreloadResourceDetector");
        o.g(filter, "filter");
        this.f349552a = filter;
        SnsMethodCalculate.markEndTimeMs("setResourceTypeFilter", "com.tencent.mm.plugin.sns.ad.preload.detector.AdPreloadResourceDetector");
    }
}
