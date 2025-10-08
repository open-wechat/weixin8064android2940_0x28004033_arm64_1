package hr3;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pw3.x0;
import rg0.j1;
import rj1.c1;
import sj1.b0;
import sj1.f0;

/* loaded from: classes4.dex */
public abstract class a {
    public static String a(String str) {
        SnsMethodCalculate.markStartTimeMs("checkUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("checkUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
            return "";
        }
        Uri uri = Uri.parse(str);
        if (uri == null || !"1".equals(uri.getQueryParameter("canPrefetch"))) {
            SnsMethodCalculate.markEndTimeMs("checkUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
            return "";
        }
        String string = uri.buildUpon().appendQueryParameter("prefetch", "1").build().toString();
        SnsMethodCalculate.markEndTimeMs("checkUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        return string;
    }

    public static String b(String str) {
        SnsMethodCalculate.markStartTimeMs("needPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        try {
            String strA = a(str);
            SnsMethodCalculate.markEndTimeMs("needPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
            return strA;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("needPrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
            return "";
        }
    }

    public static void c(List list) {
        SnsMethodCalculate.markStartTimeMs("prefetchCheckedUrls", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            b0 b0Var = new b0();
            b0Var.f356750a = str;
            b0Var.f356752c = 181;
            arrayList.add(b0Var);
        }
        g0.INSTANCE.B(1612L, 44L, arrayList.size());
        f0 f0Var = (f0) j1.s(f0.class);
        if (f0Var != null) {
            ((c1) f0Var).h(arrayList);
        }
        SnsMethodCalculate.markEndTimeMs("prefetchCheckedUrls", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
    }

    public static String[] d(Collection collection, String str, String str2, String str3, String str4) {
        String str5;
        SnsMethodCalculate.markStartTimeMs("processNativeLandingH5PrefetchUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        if (bv3.b0.b(collection)) {
            SnsMethodCalculate.markEndTimeMs("processNativeLandingH5PrefetchUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String strB = (String) it.next();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                strB = ka.b(strB, "traceid=" + str + "&aid=" + str2);
            }
            if (TextUtils.isEmpty(str3)) {
                m2.j("SnsAd.H5PrefetchHelper", "processNativeLandingH5PrefetchUrl, use orig_UxInfo:" + str4, null);
                str5 = str4;
            } else {
                m2.j("SnsAd.H5PrefetchHelper", "processNativeLandingH5PrefetchUrl, use updated_UxInfo:" + str3, null);
                str5 = str3;
            }
            String strB2 = b(x0.b(strB, str5));
            if (!TextUtils.isEmpty(strB2)) {
                linkedList.add(strB2);
            }
        }
        String[] strArr = (String[]) linkedList.toArray(new String[0]);
        SnsMethodCalculate.markEndTimeMs("processNativeLandingH5PrefetchUrl", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        return strArr;
    }

    public static String e(String str) {
        SnsMethodCalculate.markStartTimeMs("usePrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        String strB = b(str);
        if (TextUtils.isEmpty(strB)) {
            SnsMethodCalculate.markEndTimeMs("usePrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
            return str;
        }
        SnsMethodCalculate.markEndTimeMs("usePrefetch", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchHelper");
        return strB;
    }
}
