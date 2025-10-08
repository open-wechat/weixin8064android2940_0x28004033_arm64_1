package px1;

import wq4.xv5;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public xv5 f331673a;

    /* renamed from: b, reason: collision with root package name */
    public int f331674b;

    /* renamed from: c, reason: collision with root package name */
    public String f331675c;

    /* renamed from: d, reason: collision with root package name */
    public int f331676d;

    /* renamed from: e, reason: collision with root package name */
    public int f331677e;

    /* renamed from: f, reason: collision with root package name */
    public String f331678f;

    /* renamed from: g, reason: collision with root package name */
    public String f331679g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f331680h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f331681i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f331682j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f331683k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f331684l = "";

    public boolean a(int i16) {
        xv5 xv5Var = this.f331673a;
        int i17 = xv5Var.f414672i + xv5Var.f414673m;
        if (i16 != 0 && xv5Var.f414668e == 0 && this.f331674b == 0) {
            i17 = 0;
        }
        int i18 = xv5Var.f414670g - xv5Var.f414671h;
        Math.max(xv5Var.f414668e, i17);
        xv5 xv5Var2 = this.f331673a;
        int i19 = xv5Var2.f414668e + xv5Var2.f414669f;
        Math.min(i19, i18);
        return this.f331673a.f414668e < i18 && i19 > i17;
    }

    public String toString() {
        String str;
        xv5 xv5Var = this.f331673a;
        return (xv5Var == null || (str = xv5Var.f414667d) == null) ? "NULL" : str;
    }
}
