package ug3;

import java.util.Map;

/* loaded from: classes6.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f372901a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f372902b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f372903c;

    public n(int i16, Map map, Map map2, p pVar) {
        this.f372901a = i16;
        this.f372902b = map;
        this.f372903c = map2;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Request method:");
        sb6.append(this.f372901a);
        sb6.append(", params:");
        Object obj = this.f372902b;
        if (obj == null) {
            obj = "";
        }
        sb6.append(obj);
        sb6.append(", cookie:");
        Map map = this.f372903c;
        sb6.append(map != null ? map : "");
        return sb6.toString();
    }
}
