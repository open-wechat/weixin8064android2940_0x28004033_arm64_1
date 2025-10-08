package nx3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class n0 {

    /* renamed from: a */
    public int f315172a;

    /* renamed from: b */
    public int f315173b;

    /* renamed from: c */
    public boolean f315174c;

    /* renamed from: d */
    public String f315175d;

    /* renamed from: e */
    public String f315176e;

    /* renamed from: f */
    public String f315177f;

    /* renamed from: g */
    public int f315178g;

    /* renamed from: h */
    public String f315179h;

    /* renamed from: i */
    public String f315180i;

    /* renamed from: j */
    public String f315181j;

    /* renamed from: l */
    public String f315183l;

    /* renamed from: m */
    public String f315184m;

    /* renamed from: n */
    public String f315185n;

    /* renamed from: o */
    public String f315186o;

    /* renamed from: p */
    public String f315187p;

    /* renamed from: q */
    public String f315188q;

    /* renamed from: u */
    public String f315192u;

    /* renamed from: w */
    public boolean f315194w;

    /* renamed from: x */
    public boolean f315195x;

    /* renamed from: y */
    public String f315196y;

    /* renamed from: k */
    public boolean f315182k = false;

    /* renamed from: r */
    public long f315189r = 0;

    /* renamed from: s */
    public String f315190s = "";

    /* renamed from: t */
    public String f315191t = "";

    /* renamed from: v */
    public final Map f315193v = new HashMap();

    /* renamed from: z */
    public String f315197z = "";
    public boolean A = false;
    public int B = 0;

    public void A(String str) {
        SnsMethodCalculate.markStartTimeMs("setViewId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        this.f315185n = str;
        SnsMethodCalculate.markEndTimeMs("setViewId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
    }

    public String a() {
        SnsMethodCalculate.markStartTimeMs("getAdExtInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315188q;
        SnsMethodCalculate.markEndTimeMs("getAdExtInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String b() {
        SnsMethodCalculate.markStartTimeMs("getAdRewardParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315187p;
        SnsMethodCalculate.markEndTimeMs("getAdRewardParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String c() {
        SnsMethodCalculate.markStartTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315179h;
        SnsMethodCalculate.markEndTimeMs("getAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public int d() {
        SnsMethodCalculate.markStartTimeMs("getBizId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        int i16 = this.f315178g;
        SnsMethodCalculate.markEndTimeMs("getBizId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return i16;
    }

    public String e() {
        SnsMethodCalculate.markStartTimeMs("getCanvasId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315181j;
        SnsMethodCalculate.markEndTimeMs("getCanvasId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String f() {
        SnsMethodCalculate.markStartTimeMs("getCommInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        if (x8.K0(this.f315186o)) {
            SnsMethodCalculate.markEndTimeMs("getCommInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            return "";
        }
        String str = this.f315186o;
        SnsMethodCalculate.markEndTimeMs("getCommInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public int g() {
        SnsMethodCalculate.markStartTimeMs("getOriginScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        int i16 = this.f315172a;
        SnsMethodCalculate.markEndTimeMs("getOriginScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return i16;
    }

    public String h() {
        SnsMethodCalculate.markStartTimeMs("getOutExtraParam", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315190s;
        SnsMethodCalculate.markEndTimeMs("getOutExtraParam", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String i() {
        SnsMethodCalculate.markStartTimeMs("getPageId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315192u;
        SnsMethodCalculate.markEndTimeMs("getPageId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String j() {
        SnsMethodCalculate.markStartTimeMs("getRawSnsId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315184m;
        SnsMethodCalculate.markEndTimeMs("getRawSnsId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String k() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315183l;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            return "";
        }
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public int l() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        int i16 = this.f315173b;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return i16;
    }

    public String m() {
        SnsMethodCalculate.markStartTimeMs("getTraceId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315180i;
        SnsMethodCalculate.markEndTimeMs("getTraceId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String n() {
        SnsMethodCalculate.markStartTimeMs("getUpdatedUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        if (pt3.a.c(l())) {
            if (TextUtils.isEmpty(this.f315176e)) {
                m2.e("AdLandingPageData", "getUpdatedUxInfo is empty", null);
                pt3.a.d(h(), 10);
            } else {
                pt3.a.d(h(), 9);
            }
        }
        String str = this.f315176e;
        SnsMethodCalculate.markEndTimeMs("getUpdatedUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String o() {
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315175d;
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String p() {
        SnsMethodCalculate.markStartTimeMs("getViewId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        if (x8.K0(this.f315185n)) {
            SnsMethodCalculate.markEndTimeMs("getViewId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            return "";
        }
        String str = this.f315185n;
        SnsMethodCalculate.markEndTimeMs("getViewId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public String q() {
        SnsMethodCalculate.markStartTimeMs("getpId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String str = this.f315191t;
        SnsMethodCalculate.markEndTimeMs("getpId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return str;
    }

    public boolean r() {
        SnsMethodCalculate.markStartTimeMs("isHalfScreenForbidSlideToTop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        boolean z16 = this.A;
        SnsMethodCalculate.markEndTimeMs("isHalfScreenForbidSlideToTop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return z16;
    }

    public boolean s() {
        SnsMethodCalculate.markStartTimeMs("isHalfScreenMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        boolean z16 = this.f315194w;
        SnsMethodCalculate.markEndTimeMs("isHalfScreenMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return z16;
    }

    public boolean t() {
        SnsMethodCalculate.markStartTimeMs("isNativeAd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        boolean z16 = this.f315174c;
        SnsMethodCalculate.markEndTimeMs("isNativeAd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return z16;
    }

    public boolean u() {
        SnsMethodCalculate.markStartTimeMs("isOpenFromHalfScreenMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        boolean z16 = this.f315195x;
        SnsMethodCalculate.markEndTimeMs("isOpenFromHalfScreenMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        return z16;
    }

    public void v(String str) {
        SnsMethodCalculate.markStartTimeMs("setAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        this.f315179h = str;
        SnsMethodCalculate.markEndTimeMs("setAid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
    }

    public void w(String str) {
        SnsMethodCalculate.markStartTimeMs("setPageId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        this.f315192u = str;
        SnsMethodCalculate.markEndTimeMs("setPageId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
    }

    public void x(String str) {
        SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        this.f315183l = str;
        try {
            if (TextUtils.isEmpty(str) || !str.startsWith("-")) {
                this.f315184m = str;
            } else {
                this.f315184m = pw3.x0.t0(x8.E1(str));
            }
            m2.j("AdLandingPageData", "setSnsId, snsId=" + str + ", rawSnsId=" + this.f315184m, null);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
    }

    public void y(String str) {
        SnsMethodCalculate.markStartTimeMs("setTraceId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        this.f315180i = str;
        SnsMethodCalculate.markEndTimeMs("setTraceId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
    }

    public void z(String str) {
        SnsMethodCalculate.markStartTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        this.f315175d = str;
        SnsMethodCalculate.markEndTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
    }
}
