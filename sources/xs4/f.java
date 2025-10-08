package xs4;

import java.util.Map;

/* loaded from: classes10.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public int f427511a;

    /* renamed from: b, reason: collision with root package name */
    public Map f427512b;

    /* renamed from: c, reason: collision with root package name */
    public String f427513c;

    public f(int i16, Map map, String str) {
        this.f427511a = i16;
        this.f427512b = map;
        this.f427513c = str;
    }

    public abstract void a();

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Response status:");
        sb6.append(this.f427511a);
        sb6.append(", cookie:");
        Object obj = this.f427512b;
        if (obj == null) {
            obj = "";
        }
        sb6.append(obj);
        sb6.append(", content length :");
        String str = this.f427513c;
        sb6.append(str != null ? str.length() : 0);
        return sb6.toString();
    }
}
