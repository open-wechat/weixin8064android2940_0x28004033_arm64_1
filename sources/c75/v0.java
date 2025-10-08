package c75;

import android.util.LongSparseArray;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f20451a;

    /* renamed from: b, reason: collision with root package name */
    public int f20452b;

    /* renamed from: c, reason: collision with root package name */
    public int f20453c;

    /* renamed from: d, reason: collision with root package name */
    public int f20454d;

    /* renamed from: e, reason: collision with root package name */
    public int f20455e;

    /* renamed from: f, reason: collision with root package name */
    public int f20456f;

    /* renamed from: g, reason: collision with root package name */
    public int f20457g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20458h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f20459i;

    /* renamed from: j, reason: collision with root package name */
    public LongSparseArray f20460j;

    /* renamed from: k, reason: collision with root package name */
    public WeakReference f20461k;

    public v0(int i16, int i17, int i18) {
        this.f20451a = i16;
        this.f20452b = i17;
        this.f20453c = i18;
    }

    public final WeakReference a() {
        return this.f20461k;
    }

    public final boolean b() {
        return this.f20459i;
    }

    public final void c(boolean z16) {
        this.f20459i = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f20451a == v0Var.f20451a && this.f20452b == v0Var.f20452b && this.f20453c == v0Var.f20453c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f20451a) * 31) + Integer.hashCode(this.f20452b)) * 31) + Integer.hashCode(this.f20453c);
    }

    public String toString() {
        return "WxItemShowInfo(spanIndex=" + this.f20451a + ", width=" + this.f20452b + ", height=" + this.f20453c + ')';
    }
}
