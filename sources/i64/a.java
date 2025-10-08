package i64;

import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f267376a;

    /* renamed from: b, reason: collision with root package name */
    public final int f267377b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f267378c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f267379d;

    /* renamed from: e, reason: collision with root package name */
    public int f267380e;

    /* renamed from: f, reason: collision with root package name */
    public String f267381f;

    /* renamed from: g, reason: collision with root package name */
    public int f267382g;

    public a(String dateStr, int i16, ArrayList iconIdList, ArrayList bgIdList, int i17, String statusId, int i18) {
        o.g(dateStr, "dateStr");
        o.g(iconIdList, "iconIdList");
        o.g(bgIdList, "bgIdList");
        o.g(statusId, "statusId");
        this.f267376a = dateStr;
        this.f267377b = i16;
        this.f267378c = iconIdList;
        this.f267379d = bgIdList;
        this.f267380e = i17;
        this.f267381f = statusId;
        this.f267382g = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f267376a, aVar.f267376a) && this.f267377b == aVar.f267377b && o.b(this.f267378c, aVar.f267378c) && o.b(this.f267379d, aVar.f267379d) && this.f267380e == aVar.f267380e && o.b(this.f267381f, aVar.f267381f) && this.f267382g == aVar.f267382g;
    }

    public int hashCode() {
        return (((((((((((this.f267376a.hashCode() * 31) + Integer.hashCode(this.f267377b)) * 31) + this.f267378c.hashCode()) * 31) + this.f267379d.hashCode()) * 31) + Integer.hashCode(this.f267380e)) * 31) + this.f267381f.hashCode()) * 31) + Integer.hashCode(this.f267382g);
    }

    public String toString() {
        return "SelfIconData(dateStr=" + this.f267376a + ", dayDiff=" + this.f267377b + ", iconIdList=" + this.f267378c + ", bgIdList=" + this.f267379d + ", iconType=" + this.f267380e + ", statusId=" + this.f267381f + ", createTime=" + this.f267382g + ')';
    }
}
