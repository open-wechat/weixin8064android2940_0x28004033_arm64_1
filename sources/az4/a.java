package az4;

import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f10475a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10476b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10477c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10478d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f10479e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f10480f;

    public a(String query, boolean z16, long j16, long j17, ArrayList picDataList, ArrayList ocrDataList) {
        o.g(query, "query");
        o.g(picDataList, "picDataList");
        o.g(ocrDataList, "ocrDataList");
        this.f10475a = query;
        this.f10476b = z16;
        this.f10477c = j16;
        this.f10478d = j17;
        this.f10479e = picDataList;
        this.f10480f = ocrDataList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f10475a, aVar.f10475a) && this.f10476b == aVar.f10476b && this.f10477c == aVar.f10477c && this.f10478d == aVar.f10478d && o.b(this.f10479e, aVar.f10479e) && o.b(this.f10480f, aVar.f10480f);
    }

    public int hashCode() {
        return (((((((((this.f10475a.hashCode() * 31) + Boolean.hashCode(this.f10476b)) * 31) + Long.hashCode(this.f10477c)) * 31) + Long.hashCode(this.f10478d)) * 31) + this.f10479e.hashCode()) * 31) + this.f10480f.hashCode();
    }

    public String toString() {
        return "LoadMoreDataBean(query=" + this.f10475a + ", isLastData=" + this.f10476b + ", firstTimeStamp=" + this.f10477c + ", lastTimeStamp=" + this.f10478d + ", picDataList=" + this.f10479e + ", ocrDataList=" + this.f10480f + ')';
    }
}
