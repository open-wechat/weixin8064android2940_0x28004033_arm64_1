package ph5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes12.dex */
public abstract class z extends v {
    public static final Iterable A(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        return objArr.length == 0 ? p0.f327427d : new w(objArr);
    }

    public static final vk5.l B(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        return objArr.length == 0 ? vk5.e.f384110a : new x(objArr);
    }

    public static final boolean C(byte[] bArr, byte b16) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        int length = bArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i16 = -1;
                break;
            }
            if (b16 == bArr[i16]) {
                break;
            }
            i16++;
        }
        return i16 >= 0;
    }

    public static final boolean D(int[] iArr, int i16) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        return R(iArr, i16) >= 0;
    }

    public static final boolean E(Object[] objArr, Object obj) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        return S(objArr, obj) >= 0;
    }

    public static final List F(Object[] objArr, int i16) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        if (i16 >= 0) {
            int length = objArr.length - i16;
            return o0(objArr, length >= 0 ? length : 0);
        }
        throw new IllegalArgumentException(("Requested element count " + i16 + " is less than zero.").toString());
    }

    public static final List G(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final float H(float[] fArr) {
        kotlin.jvm.internal.o.g(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return fArr[0];
    }

    public static final int I(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return iArr[0];
    }

    public static final Object J(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        if (objArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return objArr[0];
    }

    public static final Integer K(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    public static final Object L(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static final int M(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        return objArr.length - 1;
    }

    public static final Byte N(byte[] bArr, int i16) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < bArr.length) {
            z16 = true;
        }
        if (z16) {
            return Byte.valueOf(bArr[i16]);
        }
        return null;
    }

    public static final Character O(char[] cArr, int i16) {
        kotlin.jvm.internal.o.g(cArr, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < cArr.length) {
            z16 = true;
        }
        if (z16) {
            return Character.valueOf(cArr[i16]);
        }
        return null;
    }

    public static final Integer P(int[] iArr, int i16) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < iArr.length) {
            z16 = true;
        }
        if (z16) {
            return Integer.valueOf(iArr[i16]);
        }
        return null;
    }

    public static final Object Q(Object[] objArr, int i16) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < objArr.length) {
            z16 = true;
        }
        if (z16) {
            return objArr[i16];
        }
        return null;
    }

    public static final int R(int[] iArr, int i16) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        int length = iArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            if (i16 == iArr[i17]) {
                return i17;
            }
        }
        return -1;
    }

    public static final int S(Object[] objArr, Object obj) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        int i16 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i16 < length) {
                if (objArr[i16] == null) {
                    return i16;
                }
                i16++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i16 < length2) {
            if (kotlin.jvm.internal.o.b(obj, objArr[i16])) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    public static final Appendable T(Object[] objArr, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i16, CharSequence truncated, di5.l lVar) throws IOException {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        kotlin.jvm.internal.o.g(buffer, "buffer");
        kotlin.jvm.internal.o.g(separator, "separator");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(postfix, "postfix");
        kotlin.jvm.internal.o.g(truncated, "truncated");
        buffer.append(prefix);
        int i17 = 0;
        for (Object obj : objArr) {
            i17++;
            if (i17 > 1) {
                buffer.append(separator);
            }
            if (i16 >= 0 && i17 > i16) {
                break;
            }
            wk5.y.a(buffer, obj, lVar);
        }
        if (i16 >= 0 && i17 > i16) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static /* synthetic */ Appendable U(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i16, CharSequence charSequence4, di5.l lVar, int i17, Object obj) throws IOException {
        T(objArr, appendable, (i17 & 2) != 0 ? ", " : charSequence, (i17 & 4) != 0 ? "" : charSequence2, (i17 & 8) == 0 ? charSequence3 : "", (i17 & 16) != 0 ? -1 : i16, (i17 & 32) != 0 ? "..." : charSequence4, (i17 & 64) != 0 ? null : lVar);
        return appendable;
    }

    public static String V(byte[] bArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i16, CharSequence truncated, di5.l lVar, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            separator = ", ";
        }
        if ((i17 & 2) != 0) {
            prefix = "";
        }
        if ((i17 & 4) != 0) {
            postfix = "";
        }
        if ((i17 & 8) != 0) {
            i16 = -1;
        }
        if ((i17 & 16) != 0) {
            truncated = "...";
        }
        if ((i17 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.o.g(bArr, "<this>");
        kotlin.jvm.internal.o.g(separator, "separator");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(postfix, "postfix");
        kotlin.jvm.internal.o.g(truncated, "truncated");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(prefix);
        int i18 = 0;
        for (byte b16 : bArr) {
            i18++;
            if (i18 > 1) {
                sb6.append(separator);
            }
            if (i16 >= 0 && i18 > i16) {
                break;
            }
            if (lVar != null) {
                sb6.append((CharSequence) lVar.invoke(Byte.valueOf(b16)));
            } else {
                sb6.append((CharSequence) String.valueOf((int) b16));
            }
        }
        if (i16 >= 0 && i18 > i16) {
            sb6.append(truncated);
        }
        sb6.append(postfix);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static String W(float[] fArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i16, CharSequence truncated, di5.l lVar, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            separator = ", ";
        }
        if ((i17 & 2) != 0) {
            prefix = "";
        }
        if ((i17 & 4) != 0) {
            postfix = "";
        }
        if ((i17 & 8) != 0) {
            i16 = -1;
        }
        if ((i17 & 16) != 0) {
            truncated = "...";
        }
        if ((i17 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.o.g(fArr, "<this>");
        kotlin.jvm.internal.o.g(separator, "separator");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(postfix, "postfix");
        kotlin.jvm.internal.o.g(truncated, "truncated");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(prefix);
        int i18 = 0;
        for (float f16 : fArr) {
            i18++;
            if (i18 > 1) {
                sb6.append(separator);
            }
            if (i16 >= 0 && i18 > i16) {
                break;
            }
            if (lVar != null) {
                sb6.append((CharSequence) lVar.invoke(Float.valueOf(f16)));
            } else {
                sb6.append((CharSequence) String.valueOf(f16));
            }
        }
        if (i16 >= 0 && i18 > i16) {
            sb6.append(truncated);
        }
        sb6.append(postfix);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static String X(int[] iArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i16, CharSequence truncated, di5.l lVar, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            separator = ", ";
        }
        if ((i17 & 2) != 0) {
            prefix = "";
        }
        if ((i17 & 4) != 0) {
            postfix = "";
        }
        if ((i17 & 8) != 0) {
            i16 = -1;
        }
        if ((i17 & 16) != 0) {
            truncated = "...";
        }
        if ((i17 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.o.g(iArr, "<this>");
        kotlin.jvm.internal.o.g(separator, "separator");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(postfix, "postfix");
        kotlin.jvm.internal.o.g(truncated, "truncated");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(prefix);
        int i18 = 0;
        for (int i19 : iArr) {
            i18++;
            if (i18 > 1) {
                sb6.append(separator);
            }
            if (i16 >= 0 && i18 > i16) {
                break;
            }
            if (lVar != null) {
                sb6.append((CharSequence) lVar.invoke(Integer.valueOf(i19)));
            } else {
                sb6.append((CharSequence) String.valueOf(i19));
            }
        }
        if (i16 >= 0 && i18 > i16) {
            sb6.append(truncated);
        }
        sb6.append(postfix);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static String Y(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i16, CharSequence charSequence4, di5.l lVar, int i17, Object obj) throws IOException {
        CharSequence separator = (i17 & 1) != 0 ? ", " : charSequence;
        CharSequence prefix = (i17 & 2) != 0 ? "" : charSequence2;
        CharSequence postfix = (i17 & 4) == 0 ? charSequence3 : "";
        int i18 = (i17 & 8) != 0 ? -1 : i16;
        CharSequence truncated = (i17 & 16) != 0 ? "..." : charSequence4;
        di5.l lVar2 = (i17 & 32) != 0 ? null : lVar;
        kotlin.jvm.internal.o.g(objArr, "<this>");
        kotlin.jvm.internal.o.g(separator, "separator");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(postfix, "postfix");
        kotlin.jvm.internal.o.g(truncated, "truncated");
        StringBuilder sb6 = new StringBuilder();
        T(objArr, sb6, separator, prefix, postfix, i18, truncated, lVar2);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final int Z(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return iArr[iArr.length - 1];
    }

    public static final Object a0(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        if (objArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return objArr[objArr.length - 1];
    }

    public static final Float b0(float[] fArr) {
        kotlin.jvm.internal.o.g(fArr, "<this>");
        int i16 = 1;
        if (fArr.length == 0) {
            return null;
        }
        float fMax = fArr[0];
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMax = Math.max(fMax, fArr[i16]);
                if (i16 == length) {
                    break;
                }
                i16++;
            }
        }
        return Float.valueOf(fMax);
    }

    public static final Integer c0(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        int i16 = 1;
        if (iArr.length == 0) {
            return null;
        }
        int i17 = iArr[0];
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                int i18 = iArr[i16];
                if (i17 < i18) {
                    i17 = i18;
                }
                if (i16 == length) {
                    break;
                }
                i16++;
            }
        }
        return Integer.valueOf(i17);
    }

    public static final Float d0(float[] fArr) {
        kotlin.jvm.internal.o.g(fArr, "<this>");
        int i16 = 1;
        if (fArr.length == 0) {
            return null;
        }
        float fMin = fArr[0];
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMin = Math.min(fMin, fArr[i16]);
                if (i16 == length) {
                    break;
                }
                i16++;
            }
        }
        return Float.valueOf(fMin);
    }

    public static final Integer e0(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        int i16 = 1;
        if (iArr.length == 0) {
            return null;
        }
        int i17 = iArr[0];
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                int i18 = iArr[i16];
                if (i17 > i18) {
                    i17 = i18;
                }
                if (i16 == length) {
                    break;
                }
                i16++;
            }
        }
        return Integer.valueOf(i17);
    }

    public static final char f0(char[] cArr) {
        kotlin.jvm.internal.o.g(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final Object g0(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final List h0(float[] fArr, ji5.k indices) {
        kotlin.jvm.internal.o.g(fArr, "<this>");
        kotlin.jvm.internal.o.g(indices, "indices");
        return indices.isEmpty() ? p0.f327427d : v.d(v.q(fArr, indices.h().intValue(), indices.g().intValue() + 1));
    }

    public static final List i0(Object[] objArr, ji5.k indices) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        kotlin.jvm.internal.o.g(indices, "indices");
        return indices.isEmpty() ? p0.f327427d : v.f(v.r(objArr, indices.h().intValue(), indices.g().intValue() + 1));
    }

    public static final byte[] j0(byte[] bArr, ji5.k indices) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        kotlin.jvm.internal.o.g(indices, "indices");
        return indices.isEmpty() ? new byte[0] : v.p(bArr, indices.h().intValue(), indices.g().intValue() + 1);
    }

    public static final Object[] k0(Object[] objArr, ji5.k indices) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        kotlin.jvm.internal.o.g(indices, "indices");
        return indices.isEmpty() ? v.r(objArr, 0, 0) : v.r(objArr, indices.h().intValue(), indices.g().intValue() + 1);
    }

    public static final List l0(Object[] objArr, Comparator comparator) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        kotlin.jvm.internal.o.g(comparator, "comparator");
        if (!(objArr.length == 0)) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.o.f(objArr, "copyOf(...)");
            v.z(objArr, comparator);
        }
        return v.f(objArr);
    }

    public static final float m0(float[] fArr) {
        kotlin.jvm.internal.o.g(fArr, "<this>");
        float f16 = 0.0f;
        for (float f17 : fArr) {
            f16 += f17;
        }
        return f16;
    }

    public static final List n0(Object[] objArr, int i16) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i16 + " is less than zero.").toString());
        }
        if (i16 == 0) {
            return p0.f327427d;
        }
        if (i16 >= objArr.length) {
            return u0(objArr);
        }
        if (i16 == 1) {
            return b0.c(objArr[0]);
        }
        ArrayList arrayList = new ArrayList(i16);
        int i17 = 0;
        for (Object obj : objArr) {
            arrayList.add(obj);
            i17++;
            if (i17 == i16) {
                break;
            }
        }
        return arrayList;
    }

    public static final List o0(Object[] objArr, int i16) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i16 + " is less than zero.").toString());
        }
        if (i16 == 0) {
            return p0.f327427d;
        }
        int length = objArr.length;
        if (i16 >= length) {
            return u0(objArr);
        }
        if (i16 == 1) {
            return b0.c(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = length - i16; i17 < length; i17++) {
            arrayList.add(objArr[i17]);
        }
        return arrayList;
    }

    public static final Collection p0(Object[] objArr, Collection destination) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        kotlin.jvm.internal.o.g(destination, "destination");
        for (Object obj : objArr) {
            destination.add(obj);
        }
        return destination;
    }

    public static final List q0(byte[] bArr) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return p0.f327427d;
        }
        if (length == 1) {
            return b0.c(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b16 : bArr) {
            arrayList.add(Byte.valueOf(b16));
        }
        return arrayList;
    }

    public static final List r0(float[] fArr) {
        kotlin.jvm.internal.o.g(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? v0(fArr) : b0.c(Float.valueOf(fArr[0])) : p0.f327427d;
    }

    public static final List s0(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? w0(iArr) : b0.c(Integer.valueOf(iArr[0])) : p0.f327427d;
    }

    public static final List t0(long[] jArr) {
        kotlin.jvm.internal.o.g(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return p0.f327427d;
        }
        if (length == 1) {
            return b0.c(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j16 : jArr) {
            arrayList.add(Long.valueOf(j16));
        }
        return arrayList;
    }

    public static final List u0(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? x0(objArr) : b0.c(objArr[0]) : p0.f327427d;
    }

    public static final List v0(float[] fArr) {
        kotlin.jvm.internal.o.g(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f16 : fArr) {
            arrayList.add(Float.valueOf(f16));
        }
        return arrayList;
    }

    public static final List w0(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i16 : iArr) {
            arrayList.add(Integer.valueOf(i16));
        }
        return arrayList;
    }

    public static final List x0(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        return new ArrayList(new p(objArr, false));
    }

    public static final Set y0(Object[] objArr) {
        kotlin.jvm.internal.o.g(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return r0.f327433d;
        }
        if (length == 1) {
            return o1.a(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(b1.c(objArr.length));
        p0(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
