package ug3;

import java.util.Map;

/* loaded from: classes6.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f372904a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f372905b;

    /* renamed from: c, reason: collision with root package name */
    public final String f372906c;

    public o(int i16, Map map, String str) {
        this.f372904a = 0;
        this.f372904a = i16;
        this.f372905b = map;
        this.f372906c = str;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Response status:");
        sb6.append(this.f372904a);
        sb6.append(", cookie:");
        Object obj = this.f372905b;
        if (obj == null) {
            obj = "";
        }
        sb6.append(obj);
        sb6.append(", content length :");
        String str = this.f372906c;
        sb6.append(str != null ? str.length() : 0);
        return sb6.toString();
    }
}
