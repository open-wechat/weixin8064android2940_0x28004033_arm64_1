package kb5;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class e implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    public static final e f288282g;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f288283d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f288284e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f288285f;

    static {
        String[] strArr = l.a.f294774a;
        f288282g = new e(strArr, strArr);
    }

    public e(String[] strArr, String[] strArr2) {
        if (strArr == null) {
            throw new IllegalArgumentException("v4Ips".concat(" can not be null"));
        }
        if (strArr2 == null) {
            throw new IllegalArgumentException("v6Ips".concat(" can not be null"));
        }
        this.f288283d = strArr;
        this.f288284e = strArr2;
        this.f288285f = null;
    }

    public String toString() {
        return "IpSet{v4Ips=" + Arrays.toString(this.f288283d) + ", v6Ips=" + Arrays.toString(this.f288284e) + ", ips=" + Arrays.toString(this.f288285f) + '}';
    }

    public e(String[] strArr) {
        if (strArr != null) {
            this.f288285f = strArr;
            this.f288283d = null;
            this.f288284e = null;
            return;
        }
        throw new IllegalArgumentException("ips".concat(" can not be null"));
    }
}
