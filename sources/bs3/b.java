package bs3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import qs3.l;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f17732a;

    /* renamed from: b, reason: collision with root package name */
    public final l f17733b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f17734c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f17735d;

    /* renamed from: e, reason: collision with root package name */
    public final a f17736e;

    public b(Activity activity, l pageParam, boolean z16, di5.l lVar, a aVar) {
        o.g(pageParam, "pageParam");
        this.f17732a = activity;
        this.f17733b = pageParam;
        this.f17734c = z16;
        this.f17735d = lVar;
        this.f17736e = aVar;
    }

    public final Activity a() {
        SnsMethodCalculate.markStartTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        return this.f17732a;
    }

    public final l b() {
        SnsMethodCalculate.markStartTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        SnsMethodCalculate.markEndTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        return this.f17733b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
            return false;
        }
        b bVar = (b) obj;
        if (!o.b(this.f17732a, bVar.f17732a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
            return false;
        }
        if (!o.b(this.f17733b, bVar.f17733b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
            return false;
        }
        if (this.f17734c != bVar.f17734c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
            return false;
        }
        if (!o.b(this.f17735d, bVar.f17735d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
            return false;
        }
        boolean zB = o.b(this.f17736e, bVar.f17736e);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        Activity activity = this.f17732a;
        int iHashCode = (((((activity == null ? 0 : activity.hashCode()) * 31) + this.f17733b.hashCode()) * 31) + Boolean.hashCode(this.f17734c)) * 31;
        di5.l lVar = this.f17735d;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        a aVar = this.f17736e;
        int iHashCode3 = iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        return iHashCode3;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        String str = "JsApiEnv(activity=" + this.f17732a + ", pageParam=" + this.f17733b + ", async=" + this.f17734c + ", backToJS=" + this.f17735d + ", onEvent=" + this.f17736e + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        return str;
    }
}
