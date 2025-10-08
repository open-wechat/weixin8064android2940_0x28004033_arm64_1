package f9;

import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public int f227405f;

    /* renamed from: h, reason: collision with root package name */
    public int f227407h;

    /* renamed from: a, reason: collision with root package name */
    public String f227400a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f227401b = "";

    /* renamed from: c, reason: collision with root package name */
    public List f227402c = Collections.emptyList();

    /* renamed from: d, reason: collision with root package name */
    public String f227403d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f227404e = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f227406g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f227408i = false;

    /* renamed from: j, reason: collision with root package name */
    public int f227409j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f227410k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f227411l = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f227412m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f227413n = -1;

    public static int a(int i16, String str, String str2, int i17) {
        if (str.isEmpty() || i16 == -1) {
            return i16;
        }
        if (str.equals(str2)) {
            return i16 + i17;
        }
        return -1;
    }
}
