package nl2;

import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f312676a;

    /* renamed from: b, reason: collision with root package name */
    public final int f312677b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f312678c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f312679d;

    public a(int i16, int i17, JSONObject resultJson, Map map) {
        o.g(resultJson, "resultJson");
        this.f312676a = i16;
        this.f312677b = i17;
        this.f312678c = resultJson;
        this.f312679d = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f312676a == aVar.f312676a && this.f312677b == aVar.f312677b && o.b(this.f312678c, aVar.f312678c) && o.b(this.f312679d, aVar.f312679d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f312676a) * 31) + Integer.hashCode(this.f312677b)) * 31) + this.f312678c.hashCode()) * 31;
        Map map = this.f312679d;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "CollectorReportStruct(type=" + this.f312676a + ", scene=" + this.f312677b + ", resultJson=" + this.f312678c + ", extraData=" + this.f312679d + ')';
    }
}
