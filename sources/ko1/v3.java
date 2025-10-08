package ko1;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class v3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f292491a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f292492b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f292493c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f292494d;

    /* renamed from: e, reason: collision with root package name */
    public final int f292495e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f292496f;

    /* renamed from: g, reason: collision with root package name */
    public final int f292497g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f292498h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f292499i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f292500j;

    public v3(String str, int[] iArr, int[] iArr2, long[] timeRange, int i16, Boolean bool, int i17, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(timeRange, "timeRange");
        this.f292491a = str;
        this.f292492b = iArr;
        this.f292493c = iArr2;
        this.f292494d = timeRange;
        this.f292495e = i16;
        this.f292496f = bool;
        this.f292497g = i17;
        this.f292498h = z16;
        this.f292499i = z17;
        this.f292500j = z18;
    }

    public boolean equals(Object obj) {
        v3 v3Var = obj instanceof v3 ? (v3) obj : null;
        return v3Var != null && this.f292495e == v3Var.f292495e && kotlin.jvm.internal.o.b(this.f292496f, v3Var.f292496f) && this.f292498h == v3Var.f292498h && this.f292499i == v3Var.f292499i && this.f292500j == v3Var.f292500j && kotlin.jvm.internal.o.b(this.f292491a, v3Var.f292491a) && this.f292497g == v3Var.f292497g && Arrays.equals(this.f292492b, v3Var.f292492b) && Arrays.equals(this.f292493c, v3Var.f292493c) && Arrays.equals(this.f292494d, v3Var.f292494d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return Arrays.deepHashCode(new Serializable[]{this.f292491a, this.f292492b, this.f292493c, this.f292494d, Integer.valueOf(this.f292495e), this.f292496f, Integer.valueOf(this.f292497g), Boolean.valueOf(this.f292498h), Boolean.valueOf(this.f292499i), Boolean.valueOf(this.f292500j)});
    }
}
