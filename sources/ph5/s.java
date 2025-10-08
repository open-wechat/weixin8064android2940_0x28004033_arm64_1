package ph5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class s extends r {
    public static final String b(Object[] objArr) {
        if (objArr == null) {
            return "null";
        }
        int length = objArr.length;
        if (length > 429496729) {
            length = 429496729;
        }
        StringBuilder sb6 = new StringBuilder((length * 5) + 2);
        c(objArr, sb6, new ArrayList());
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final void c(Object[] objArr, StringBuilder sb6, List list) {
        if (list.contains(objArr)) {
            sb6.append("[...]");
            return;
        }
        list.add(objArr);
        sb6.append('[');
        int length = objArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(", ");
            }
            Object obj = objArr[i16];
            if (obj == null) {
                sb6.append("null");
            } else if (obj instanceof Object[]) {
                c((Object[]) obj, sb6, list);
            } else if (obj instanceof byte[]) {
                String string = Arrays.toString((byte[]) obj);
                kotlin.jvm.internal.o.f(string, "toString(...)");
                sb6.append(string);
            } else if (obj instanceof short[]) {
                String string2 = Arrays.toString((short[]) obj);
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                sb6.append(string2);
            } else if (obj instanceof int[]) {
                String string3 = Arrays.toString((int[]) obj);
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                sb6.append(string3);
            } else if (obj instanceof long[]) {
                String string4 = Arrays.toString((long[]) obj);
                kotlin.jvm.internal.o.f(string4, "toString(...)");
                sb6.append(string4);
            } else if (obj instanceof float[]) {
                String string5 = Arrays.toString((float[]) obj);
                kotlin.jvm.internal.o.f(string5, "toString(...)");
                sb6.append(string5);
            } else if (obj instanceof double[]) {
                String string6 = Arrays.toString((double[]) obj);
                kotlin.jvm.internal.o.f(string6, "toString(...)");
                sb6.append(string6);
            } else if (obj instanceof char[]) {
                String string7 = Arrays.toString((char[]) obj);
                kotlin.jvm.internal.o.f(string7, "toString(...)");
                sb6.append(string7);
            } else if (obj instanceof boolean[]) {
                String string8 = Arrays.toString((boolean[]) obj);
                kotlin.jvm.internal.o.f(string8, "toString(...)");
                sb6.append(string8);
            } else if (obj instanceof oh5.t) {
                byte[] bArr = ((oh5.t) obj).f319921d;
                sb6.append(bArr != null ? n0.e0(new oh5.t(bArr), ", ", "[", "]", 0, null, null, 56, null) : "null");
            } else if (obj instanceof oh5.d0) {
                short[] sArr = ((oh5.d0) obj).f319894d;
                sb6.append(sArr != null ? n0.e0(new oh5.d0(sArr), ", ", "[", "]", 0, null, null, 56, null) : "null");
            } else if (obj instanceof oh5.w) {
                int[] iArr = ((oh5.w) obj).f319925d;
                sb6.append(iArr != null ? n0.e0(new oh5.w(iArr), ", ", "[", "]", 0, null, null, 56, null) : "null");
            } else if (obj instanceof oh5.z) {
                long[] jArr = ((oh5.z) obj).f319929d;
                sb6.append(jArr != null ? n0.e0(new oh5.z(jArr), ", ", "[", "]", 0, null, null, 56, null) : "null");
            } else {
                sb6.append(obj.toString());
            }
        }
        sb6.append(']');
        list.remove(c0.h(list));
    }
}
