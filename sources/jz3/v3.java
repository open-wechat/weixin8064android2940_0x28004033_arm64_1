package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v3 {

    /* renamed from: a, reason: collision with root package name */
    public String f285138a;

    /* renamed from: b, reason: collision with root package name */
    public String f285139b;

    public v3(String url, String uniqueKey, int i16, kotlin.jvm.internal.i iVar) {
        url = (i16 & 1) != 0 ? "" : url;
        uniqueKey = (i16 & 2) != 0 ? "" : uniqueKey;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(uniqueKey, "uniqueKey");
        this.f285138a = url;
        this.f285139b = uniqueKey;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        String str = this.f285139b;
        SnsMethodCalculate.markEndTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        String str = this.f285138a;
        SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        return str;
    }

    public final void c(String str) {
        SnsMethodCalculate.markStartTimeMs("setUniqueKey", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f285139b = str;
        SnsMethodCalculate.markEndTimeMs("setUniqueKey", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
    }

    public final void d(String str) {
        SnsMethodCalculate.markStartTimeMs("setUrl", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f285138a = str;
        SnsMethodCalculate.markEndTimeMs("setUrl", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
            return true;
        }
        if (!(obj instanceof v3)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
            return false;
        }
        v3 v3Var = (v3) obj;
        if (!kotlin.jvm.internal.o.b(this.f285138a, v3Var.f285138a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f285139b, v3Var.f285139b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        int iHashCode = (this.f285138a.hashCode() * 31) + this.f285139b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        String str = "UrlAndToken(url=" + this.f285138a + ", uniqueKey=" + this.f285139b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.item.UrlAndToken");
        return str;
    }
}
