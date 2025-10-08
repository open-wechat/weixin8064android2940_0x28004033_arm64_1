package ls3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import kotlin.jvm.internal.o;
import r90.e4;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f300256a;

    /* renamed from: b, reason: collision with root package name */
    public final String f300257b;

    /* renamed from: c, reason: collision with root package name */
    public final String f300258c;

    /* renamed from: d, reason: collision with root package name */
    public final int f300259d;

    /* renamed from: e, reason: collision with root package name */
    public final String f300260e;

    /* renamed from: f, reason: collision with root package name */
    public final String f300261f;

    /* renamed from: g, reason: collision with root package name */
    public final e4 f300262g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f300263h;

    public a(int i16, String url, String compId, int i17, String str, String str2, e4 e4Var, boolean z16) {
        o.g(url, "url");
        o.g(compId, "compId");
        this.f300256a = i16;
        this.f300257b = url;
        this.f300258c = compId;
        this.f300259d = i17;
        this.f300260e = str;
        this.f300261f = str2;
        this.f300262g = e4Var;
        this.f300263h = z16;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getCompId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        SnsMethodCalculate.markEndTimeMs("getCompId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        return this.f300258c;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        return this.f300257b;
    }

    public final void c(Map params) {
        SnsMethodCalculate.markStartTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        o.g(params, "params");
        e4 e4Var = this.f300262g;
        if (e4Var != null) {
            e4Var.a(params);
        }
        SnsMethodCalculate.markEndTimeMs("onEvent", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        a aVar = (a) obj;
        if (this.f300256a != aVar.f300256a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        if (!o.b(this.f300257b, aVar.f300257b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        if (!o.b(this.f300258c, aVar.f300258c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        if (this.f300259d != aVar.f300259d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        if (!o.b(this.f300260e, aVar.f300260e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        if (!o.b(this.f300261f, aVar.f300261f)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        if (!o.b(this.f300262g, aVar.f300262g)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            return false;
        }
        boolean z16 = this.f300263h;
        boolean z17 = aVar.f300263h;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        return z16 == z17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        int iHashCode = ((((((Integer.hashCode(this.f300256a) * 31) + this.f300257b.hashCode()) * 31) + this.f300258c.hashCode()) * 31) + Integer.hashCode(this.f300259d)) * 31;
        String str = this.f300260e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f300261f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        e4 e4Var = this.f300262g;
        int iHashCode4 = ((iHashCode3 + (e4Var != null ? e4Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.f300263h);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        return iHashCode4;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        String str = "FormData(id=" + this.f300256a + ", url=" + this.f300257b + ", compId=" + this.f300258c + ", subType=" + this.f300259d + ", qrExtInfo=" + this.f300260e + ", canvasKey=" + this.f300261f + ", onEvent=" + this.f300262g + ", isBackgroundTransparent=" + this.f300263h + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
        return str;
    }

    public /* synthetic */ a(int i16, String str, String str2, int i17, String str3, String str4, e4 e4Var, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, str, str2, i17, str3, str4, e4Var, (i18 & 128) != 0 ? false : z16);
    }
}
