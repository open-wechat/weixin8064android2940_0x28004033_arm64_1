package a2;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.List;

/* loaded from: classes12.dex */
public final class i0 extends y0 {

    /* renamed from: d, reason: collision with root package name */
    public final List f725d;

    /* renamed from: e, reason: collision with root package name */
    public final List f726e;

    /* renamed from: f, reason: collision with root package name */
    public final long f727f;

    /* renamed from: g, reason: collision with root package name */
    public final long f728g;

    /* renamed from: h, reason: collision with root package name */
    public final int f729h;

    public i0(List list, List list2, long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        this.f725d = list;
        this.f726e = list2;
        this.f727f = j16;
        this.f728g = j17;
        this.f729h = i16;
    }

    @Override // a2.y0
    public Shader b(long j16) {
        int i16;
        int[] iArr;
        int i17;
        char c16;
        float fFloatValue;
        float[] fArrN0;
        long j17 = this.f727f;
        float fD = (z1.e.c(j17) > Float.POSITIVE_INFINITY ? 1 : (z1.e.c(j17) == Float.POSITIVE_INFINITY ? 0 : -1)) == 0 ? z1.k.d(j16) : z1.e.c(j17);
        float fB = (z1.e.d(j17) > Float.POSITIVE_INFINITY ? 1 : (z1.e.d(j17) == Float.POSITIVE_INFINITY ? 0 : -1)) == 0 ? z1.k.b(j16) : z1.e.d(j17);
        long j18 = this.f728g;
        float fD2 = (z1.e.c(j18) > Float.POSITIVE_INFINITY ? 1 : (z1.e.c(j18) == Float.POSITIVE_INFINITY ? 0 : -1)) == 0 ? z1.k.d(j16) : z1.e.c(j18);
        float fB2 = (z1.e.d(j18) > Float.POSITIVE_INFINITY ? 1 : (z1.e.d(j18) == Float.POSITIVE_INFINITY ? 0 : -1)) == 0 ? z1.k.b(j16) : z1.e.d(j18);
        long jA = z1.f.a(fD, fB);
        long jA2 = z1.f.a(fD2, fB2);
        List colors = this.f725d;
        kotlin.jvm.internal.o.g(colors, "colors");
        List list = this.f726e;
        if (list == null) {
            if (colors.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (colors.size() != list.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
        float f16 = 0.0f;
        if (Build.VERSION.SDK_INT >= 26) {
            i16 = 0;
        } else {
            int iH = ph5.c0.h(colors);
            i16 = 0;
            for (int i18 = 1; i18 < iH; i18++) {
                if (y.d(((y) colors.get(i18)).f779a) == 0.0f) {
                    i16++;
                }
            }
        }
        float fC = z1.e.c(jA);
        float fD3 = z1.e.d(jA);
        float fC2 = z1.e.c(jA2);
        float fD4 = z1.e.d(jA2);
        if (Build.VERSION.SDK_INT >= 26) {
            int size = colors.size();
            int[] iArr2 = new int[size];
            for (int i19 = 0; i19 < size; i19++) {
                iArr2[i19] = a0.h(((y) colors.get(i19)).f779a);
            }
            iArr = iArr2;
        } else {
            int[] iArr3 = new int[colors.size() + i16];
            int iH2 = ph5.c0.h(colors);
            int size2 = colors.size();
            int i26 = 0;
            int i27 = 0;
            while (i26 < size2) {
                long j19 = ((y) colors.get(i26)).f779a;
                if (!(y.d(j19) == f16)) {
                    iArr3[i27] = a0.h(j19);
                    i17 = i27 + 1;
                } else if (i26 == 0) {
                    i17 = i27 + 1;
                    iArr3[i27] = a0.h(y.b(((y) colors.get(1)).f779a, 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else if (i26 == iH2) {
                    i17 = i27 + 1;
                    iArr3[i27] = a0.h(y.b(((y) colors.get(i26 - 1)).f779a, 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else {
                    int i28 = i27 + 1;
                    iArr3[i27] = a0.h(y.b(((y) colors.get(i26 - 1)).f779a, 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                    i27 = i28 + 1;
                    iArr3[i28] = a0.h(y.b(((y) colors.get(i26 + 1)).f779a, 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                    i26++;
                    f16 = 0.0f;
                }
                i27 = i17;
                i26++;
                f16 = 0.0f;
            }
            iArr = iArr3;
        }
        if (i16 == 0) {
            fArrN0 = list != null ? ph5.n0.N0(list) : null;
            c16 = 0;
        } else {
            float[] fArr = new float[colors.size() + i16];
            if (list != null) {
                c16 = 0;
                fFloatValue = ((Number) list.get(0)).floatValue();
            } else {
                c16 = 0;
                fFloatValue = 0.0f;
            }
            fArr[c16] = fFloatValue;
            int iH3 = ph5.c0.h(colors);
            int i29 = 1;
            for (int i36 = 1; i36 < iH3; i36++) {
                long j26 = ((y) colors.get(i36)).f779a;
                float fFloatValue2 = list != null ? ((Number) list.get(i36)).floatValue() : i36 / ph5.c0.h(colors);
                int i37 = i29 + 1;
                fArr[i29] = fFloatValue2;
                if ((y.d(j26) == 0.0f ? (char) 1 : c16) != 0) {
                    i29 = i37 + 1;
                    fArr[i37] = fFloatValue2;
                } else {
                    i29 = i37;
                }
            }
            fArr[i29] = list != null ? ((Number) list.get(ph5.c0.h(colors))).floatValue() : 1.0f;
            fArrN0 = fArr;
        }
        int i38 = this.f729h;
        Shader.TileMode tileModeB = (i38 == 0 ? (char) 1 : c16) != 0 ? Shader.TileMode.CLAMP : (i38 == 1 ? (char) 1 : c16) != 0 ? Shader.TileMode.REPEAT : (i38 == 2 ? (char) 1 : c16) != 0 ? Shader.TileMode.MIRROR : ((i38 != 3 ? c16 : (char) 1) == 0 || Build.VERSION.SDK_INT < 31) ? Shader.TileMode.CLAMP : h1.f720a.b();
        return new LinearGradient(fC, fD3, fC2, fD4, iArr, fArrN0, tileModeB);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        if (kotlin.jvm.internal.o.b(this.f725d, i0Var.f725d) && kotlin.jvm.internal.o.b(this.f726e, i0Var.f726e) && z1.e.a(this.f727f, i0Var.f727f) && z1.e.a(this.f728g, i0Var.f728g)) {
            return this.f729h == i0Var.f729h;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f725d.hashCode() * 31;
        List list = this.f726e;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        int i16 = z1.e.f441010e;
        return ((((iHashCode2 + Long.hashCode(this.f727f)) * 31) + Long.hashCode(this.f728g)) * 31) + Integer.hashCode(this.f729h);
    }

    public String toString() {
        String str;
        String str2;
        long j16 = this.f727f;
        String str3 = "";
        if (z1.f.b(j16)) {
            str = "start=" + ((Object) z1.e.h(j16)) + ", ";
        } else {
            str = "";
        }
        long j17 = this.f728g;
        if (z1.f.b(j17)) {
            str3 = "end=" + ((Object) z1.e.h(j17)) + ", ";
        }
        StringBuilder sb6 = new StringBuilder("LinearGradient(colors=");
        sb6.append(this.f725d);
        sb6.append(", stops=");
        sb6.append(this.f726e);
        sb6.append(", ");
        sb6.append(str);
        sb6.append(str3);
        sb6.append("tileMode=");
        int i16 = this.f729h;
        if (i16 == 0) {
            str2 = "Clamp";
        } else {
            if (i16 == 1) {
                str2 = "Repeated";
            } else {
                if (i16 == 2) {
                    str2 = "Mirror";
                } else {
                    str2 = i16 == 3 ? "Decal" : "Unknown";
                }
            }
        }
        sb6.append((Object) str2);
        sb6.append(')');
        return sb6.toString();
    }
}
