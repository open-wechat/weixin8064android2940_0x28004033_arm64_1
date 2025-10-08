package hr3;

import android.text.TextUtils;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import pw3.p;
import pw3.x0;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final String f264546d;

    /* renamed from: e */
    public final f f264547e;

    /* renamed from: f */
    public final rt3.a f264548f;

    public c(f fVar, String str) {
        this.f264547e = fVar;
        this.f264546d = str;
        rt3.a aVar = new rt3.a();
        this.f264548f = aVar;
        aVar.e(new b(this));
    }

    public final String a(int i16, AdClickActionInfo adClickActionInfo, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("doClickBtnUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
        if (adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClickBtnUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
            return "";
        }
        if (adClickActionInfo.f152821b != 0) {
            SnsMethodCalculate.markEndTimeMs("doClickBtnUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
            return "";
        }
        String strB = adClickActionInfo.f152823c;
        if (TextUtils.isEmpty(strB)) {
            SnsMethodCalculate.markEndTimeMs("doClickBtnUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
            return "";
        }
        ADInfo adInfo = snsInfo.getAdInfo(i16);
        boolean z16 = adClickActionInfo.f152829f;
        if (adInfo != null && !z16) {
            strB = x0.b(strB, adInfo.uxInfo);
        }
        String strB2 = a.b(strB);
        SnsMethodCalculate.markEndTimeMs("doClickBtnUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
        return strB2;
    }

    public final void b(Object obj, SnsInfo snsInfo, int i16, List list) {
        SnsMethodCalculate.markStartTimeMs("doDetectClickInfoUrls", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
        List listB = this.f264548f.b(obj);
        if (listB == null) {
            SnsMethodCalculate.markEndTimeMs("doDetectClickInfoUrls", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
            return;
        }
        StringBuilder sb6 = new StringBuilder("handleClickInfoUrls, clickInfo.size=");
        ArrayList arrayList = (ArrayList) listB;
        sb6.append(arrayList.size());
        sb6.append(", target=");
        sb6.append(obj);
        m2.j("SnsAd.H5PrefetchTask", sb6.toString(), null);
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                rt3.f fVar = (rt3.f) it.next();
                Objects.toString(fVar);
                if (fVar instanceof rt3.c) {
                    String strA = a(i16, ((rt3.c) fVar).c(), snsInfo);
                    if (!TextUtils.isEmpty(strA) && !list.contains(strA)) {
                        m2.j("SnsAd.H5PrefetchTask", "handleClickInfoUrls, addUrl=" + strA, null);
                        g0.INSTANCE.y(1911, 10);
                        list.add(strA);
                    }
                }
            }
        } catch (Throwable th6) {
            p.c("TimelineAdPreloader doDetectClickInfoUrls", th6);
        }
        SnsMethodCalculate.markEndTimeMs("doDetectClickInfoUrls", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask");
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00fd  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hr3.c.run():void");
    }
}
