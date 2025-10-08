package os3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import r90.e4;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f322139a;

    /* renamed from: b, reason: collision with root package name */
    public final String f322140b;

    /* renamed from: c, reason: collision with root package name */
    public final String f322141c;

    /* renamed from: d, reason: collision with root package name */
    public final String f322142d;

    /* renamed from: e, reason: collision with root package name */
    public final e4 f322143e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f322144f;

    public h(int i16, String url, String canvasKey, String compId, e4 e4Var, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(canvasKey, "canvasKey");
        kotlin.jvm.internal.o.g(compId, "compId");
        this.f322139a = i16;
        this.f322140b = url;
        this.f322141c = canvasKey;
        this.f322142d = compId;
        this.f322143e = e4Var;
        this.f322144f = z16;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getCanvasKey", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        SnsMethodCalculate.markEndTimeMs("getCanvasKey", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        return this.f322141c;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getCompId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        SnsMethodCalculate.markEndTimeMs("getCompId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        return this.f322142d;
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        return this.f322139a;
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        return this.f322140b;
    }

    public final void e(Map params) {
        SnsMethodCalculate.markStartTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        kotlin.jvm.internal.o.g(params, "params");
        params.put("componentId", this.f322142d);
        e4 e4Var = this.f322143e;
        if (e4Var != null) {
            e4Var.a(params);
        }
        SnsMethodCalculate.markEndTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
            return true;
        }
        if (!(obj instanceof h)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
            return false;
        }
        h hVar = (h) obj;
        if (this.f322139a != hVar.f322139a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f322140b, hVar.f322140b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f322141c, hVar.f322141c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f322142d, hVar.f322142d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f322143e, hVar.f322143e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
            return false;
        }
        boolean z16 = this.f322144f;
        boolean z17 = hVar.f322144f;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        return z16 == z17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        int iHashCode = ((((((Integer.hashCode(this.f322139a) * 31) + this.f322140b.hashCode()) * 31) + this.f322141c.hashCode()) * 31) + this.f322142d.hashCode()) * 31;
        e4 e4Var = this.f322143e;
        int iHashCode2 = ((iHashCode + (e4Var == null ? 0 : e4Var.hashCode())) * 31) + Boolean.hashCode(this.f322144f);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        String str = "WebViewData(id=" + this.f322139a + ", url=" + this.f322140b + ", canvasKey=" + this.f322141c + ", compId=" + this.f322142d + ", onEvent=" + this.f322143e + ", isBackgroundTransparent=" + this.f322144f + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewData");
        return str;
    }
}
