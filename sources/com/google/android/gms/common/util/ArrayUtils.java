package com.google.android.gms.common.util;

import com.google.android.gms.common.internal.Objects;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class ArrayUtils {

    public static class zza {
        HashMap<Object, com.google.android.gms.common.util.zza> zzzb;

        public zza(int i16) {
            this.zzzb = new HashMap<>(i16);
        }

        private final com.google.android.gms.common.util.zza zzd(Object obj) {
            com.google.android.gms.common.util.zza zzaVar = this.zzzb.get(obj);
            if (zzaVar != null) {
                return zzaVar;
            }
            com.google.android.gms.common.util.zza zzaVar2 = new com.google.android.gms.common.util.zza();
            this.zzzb.put(obj, zzaVar2);
            return zzaVar2;
        }

        public final void zzb(Object obj) {
            zzd(obj).count++;
        }

        public final void zzc(Object obj) {
            com.google.android.gms.common.util.zza zzaVarZzd = zzd(obj);
            zzaVarZzd.count--;
        }
    }

    private ArrayUtils() {
    }

    public static int[] appendToArray(int[] iArr, int i16) {
        int[] iArrCopyOf = (iArr == null || iArr.length == 0) ? new int[1] : Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = i16;
        return iArrCopyOf;
    }

    public static <T> T[] concat(T[]... tArr) {
        if (tArr.length == 0) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass(), 0));
        }
        int length = 0;
        for (T[] tArr2 : tArr) {
            length += tArr2.length;
        }
        T[] tArr3 = (T[]) Arrays.copyOf(tArr[0], length);
        int length2 = tArr[0].length;
        for (int i16 = 1; i16 < tArr.length; i16++) {
            T[] tArr4 = tArr[i16];
            System.arraycopy(tArr4, 0, tArr3, length2, tArr4.length);
            length2 += tArr4.length;
        }
        return tArr3;
    }

    public static byte[] concatByteArrays(byte[]... bArr) {
        if (bArr.length == 0) {
            return new byte[0];
        }
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr[0], length);
        int length2 = bArr[0].length;
        for (int i16 = 1; i16 < bArr.length; i16++) {
            byte[] bArr3 = bArr[i16];
            System.arraycopy(bArr3, 0, bArrCopyOf, length2, bArr3.length);
            length2 += bArr3.length;
        }
        return bArrCopyOf;
    }

    public static boolean contains(byte[] bArr, byte b16) {
        if (bArr == null) {
            return false;
        }
        for (byte b17 : bArr) {
            if (b17 == b16) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsIgnoreCase(String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str2 == str) {
                return true;
            }
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean equalsAnyOrder(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        int length = objArr == null ? 0 : objArr.length;
        int length2 = objArr2 == null ? 0 : objArr2.length;
        if (length == 0 && length2 == 0) {
            return true;
        }
        if (length != length2) {
            return false;
        }
        zza zzaVar = new zza(length);
        for (Object obj : objArr) {
            zzaVar.zzb(obj);
        }
        for (Object obj2 : objArr2) {
            zzaVar.zzc(obj2);
        }
        Iterator<com.google.android.gms.common.util.zza> it = zzaVar.zzzb.values().iterator();
        while (it.hasNext()) {
            if (it.next().count != 0) {
                return false;
            }
        }
        return true;
    }

    public static <T> int indexOf(T[] tArr, T t16) {
        int length = tArr != null ? tArr.length : 0;
        for (int i16 = 0; i16 < length; i16++) {
            if (Objects.equal(tArr[i16], t16)) {
                return i16;
            }
        }
        return -1;
    }

    public static <T> ArrayList<T> newArrayList() {
        return new ArrayList<>();
    }

    public static <T> int rearrange(T[] tArr, Predicate<T> predicate) {
        if (tArr == null || tArr.length == 0) {
            return 0;
        }
        int length = tArr.length;
        int i16 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            if (predicate.apply(tArr[i17])) {
                if (i16 != i17) {
                    T t16 = tArr[i16];
                    tArr[i16] = tArr[i17];
                    tArr[i17] = t16;
                }
                i16++;
            }
        }
        return i16;
    }

    public static int[] removeAll(int[] iArr, int... iArr2) {
        int i16;
        if (iArr == null) {
            return null;
        }
        if (iArr2 == null || iArr2.length == 0) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        int[] iArr3 = new int[iArr.length];
        if (iArr2.length == 1) {
            i16 = 0;
            for (int i17 : iArr) {
                if (iArr2[0] != i17) {
                    iArr3[i16] = i17;
                    i16++;
                }
            }
        } else {
            int i18 = 0;
            for (int i19 : iArr) {
                if (!contains(iArr2, i19)) {
                    iArr3[i18] = i19;
                    i18++;
                }
            }
            i16 = i18;
        }
        return resize(iArr3, i16);
    }

    public static int[] resize(int[] iArr, int i16) {
        if (iArr == null) {
            return null;
        }
        return i16 != iArr.length ? Arrays.copyOf(iArr, i16) : iArr;
    }

    public static <T> ArrayList<T> toArrayList(Collection<T> collection) {
        if (collection == null) {
            return null;
        }
        return new ArrayList<>(collection);
    }

    public static long[] toLongArray(Collection<Long> collection) {
        int i16 = 0;
        if (collection == null || collection.size() == 0) {
            return new long[0];
        }
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        while (it.hasNext()) {
            jArr[i16] = it.next().longValue();
            i16++;
        }
        return jArr;
    }

    public static int[] toPrimitiveArray(Collection<Integer> collection) {
        int i16 = 0;
        if (collection == null || collection.size() == 0) {
            return new int[0];
        }
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            iArr[i16] = it.next().intValue();
            i16++;
        }
        return iArr;
    }

    public static String[] toStringArray(Collection<String> collection) {
        return (collection == null || collection.size() == 0) ? new String[0] : (String[]) collection.toArray(new String[collection.size()]);
    }

    public static Boolean[] toWrapperArray(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        int length = zArr.length;
        Boolean[] boolArr = new Boolean[length];
        for (int i16 = 0; i16 < length; i16++) {
            boolArr[i16] = Boolean.valueOf(zArr[i16]);
        }
        return boolArr;
    }

    public static void writeArray(StringBuilder sb6, double[] dArr) {
        int length = dArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append(Double.toString(dArr[i16]));
        }
    }

    public static void writeStringArray(StringBuilder sb6, String[] strArr) {
        int length = strArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append("\"");
            sb6.append(strArr[i16]);
            sb6.append("\"");
        }
    }

    public static <T> T[] appendToArray(T[] tArr, T t16) {
        if (tArr == null && t16 == null) {
            throw new IllegalArgumentException("Cannot generate array of generic type w/o class info");
        }
        T[] tArr2 = tArr == null ? (T[]) ((Object[]) Array.newInstance(t16.getClass(), 1)) : (T[]) Arrays.copyOf(tArr, tArr.length + 1);
        tArr2[tArr2.length - 1] = t16;
        return tArr2;
    }

    public static boolean contains(char[] cArr, char c16) {
        if (cArr == null) {
            return false;
        }
        for (char c17 : cArr) {
            if (c17 == c16) {
                return true;
            }
        }
        return false;
    }

    public static <T> T[] removeAll(T[] tArr, T... tArr2) {
        int i16;
        if (tArr == null) {
            return null;
        }
        if (tArr2 == null || tArr2.length == 0) {
            return (T[]) Arrays.copyOf(tArr, tArr.length);
        }
        Object[] objArr = (Object[]) Array.newInstance(tArr2.getClass().getComponentType(), tArr.length);
        if (tArr2.length == 1) {
            i16 = 0;
            for (T t16 : tArr) {
                if (!Objects.equal(tArr2[0], t16)) {
                    objArr[i16] = t16;
                    i16++;
                }
            }
        } else {
            int i17 = 0;
            for (T t17 : tArr) {
                if (!contains(tArr2, t17)) {
                    objArr[i17] = t17;
                    i17++;
                }
            }
            i16 = i17;
        }
        return (T[]) resize(objArr, i16);
    }

    public static <T> T[] resize(T[] tArr, int i16) {
        if (tArr == null) {
            return null;
        }
        return i16 != tArr.length ? (T[]) Arrays.copyOf(tArr, i16) : tArr;
    }

    public static <T> ArrayList<T> toArrayList(T[] tArr) {
        ArrayList<T> arrayList = new ArrayList<>(tArr.length);
        for (T t16 : tArr) {
            arrayList.add(t16);
        }
        return arrayList;
    }

    public static long[] toLongArray(Long[] lArr) {
        if (lArr == null) {
            return new long[0];
        }
        long[] jArr = new long[lArr.length];
        for (int i16 = 0; i16 < lArr.length; i16++) {
            jArr[i16] = lArr[i16].longValue();
        }
        return jArr;
    }

    public static int[] toPrimitiveArray(Integer[] numArr) {
        if (numArr == null) {
            return new int[0];
        }
        int[] iArr = new int[numArr.length];
        for (int i16 = 0; i16 < numArr.length; i16++) {
            iArr[i16] = numArr[i16].intValue();
        }
        return iArr;
    }

    public static Byte[] toWrapperArray(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        Byte[] bArr2 = new Byte[length];
        for (int i16 = 0; i16 < length; i16++) {
            bArr2[i16] = Byte.valueOf(bArr[i16]);
        }
        return bArr2;
    }

    public static void writeArray(StringBuilder sb6, float[] fArr) {
        int length = fArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append(Float.toString(fArr[i16]));
        }
    }

    public static boolean contains(double[] dArr, double d16) {
        if (dArr == null) {
            return false;
        }
        for (double d17 : dArr) {
            if (d17 == d16) {
                return true;
            }
        }
        return false;
    }

    public static Character[] toWrapperArray(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        Character[] chArr = new Character[length];
        for (int i16 = 0; i16 < length; i16++) {
            chArr[i16] = Character.valueOf(cArr[i16]);
        }
        return chArr;
    }

    public static void writeArray(StringBuilder sb6, int[] iArr) {
        int length = iArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append(Integer.toString(iArr[i16]));
        }
    }

    public static boolean contains(float[] fArr, float f16, float f17) {
        if (fArr == null) {
            return false;
        }
        float f18 = f16 - f17;
        float f19 = f16 + f17;
        for (float f26 : fArr) {
            if (f18 <= f26 && f26 <= f19) {
                return true;
            }
        }
        return false;
    }

    public static Double[] toWrapperArray(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        int length = dArr.length;
        Double[] dArr2 = new Double[length];
        for (int i16 = 0; i16 < length; i16++) {
            dArr2[i16] = Double.valueOf(dArr[i16]);
        }
        return dArr2;
    }

    public static void writeArray(StringBuilder sb6, long[] jArr) {
        int length = jArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append(Long.toString(jArr[i16]));
        }
    }

    public static boolean contains(int[] iArr, int i16) {
        if (iArr == null) {
            return false;
        }
        for (int i17 : iArr) {
            if (i17 == i16) {
                return true;
            }
        }
        return false;
    }

    public static Float[] toWrapperArray(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        int length = fArr.length;
        Float[] fArr2 = new Float[length];
        for (int i16 = 0; i16 < length; i16++) {
            fArr2[i16] = Float.valueOf(fArr[i16]);
        }
        return fArr2;
    }

    public static <T> void writeArray(StringBuilder sb6, T[] tArr) {
        int length = tArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append(tArr[i16].toString());
        }
    }

    public static <T> boolean contains(T[] tArr, T t16) {
        return indexOf(tArr, t16) >= 0;
    }

    public static Integer[] toWrapperArray(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int length = iArr.length;
        Integer[] numArr = new Integer[length];
        for (int i16 = 0; i16 < length; i16++) {
            numArr[i16] = Integer.valueOf(iArr[i16]);
        }
        return numArr;
    }

    public static void writeArray(StringBuilder sb6, boolean[] zArr) {
        int length = zArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            sb6.append(Boolean.toString(zArr[i16]));
        }
    }

    public static boolean contains(short[] sArr, short s16) {
        if (sArr == null) {
            return false;
        }
        for (short s17 : sArr) {
            if (s17 == s16) {
                return true;
            }
        }
        return false;
    }

    public static Long[] toWrapperArray(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        int length = jArr.length;
        Long[] lArr = new Long[length];
        for (int i16 = 0; i16 < length; i16++) {
            lArr[i16] = Long.valueOf(jArr[i16]);
        }
        return lArr;
    }

    public static boolean contains(boolean[] zArr, boolean z16) {
        if (zArr == null) {
            return false;
        }
        for (boolean z17 : zArr) {
            if (z17 == z16) {
                return true;
            }
        }
        return false;
    }

    public static Short[] toWrapperArray(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        int length = sArr.length;
        Short[] shArr = new Short[length];
        for (int i16 = 0; i16 < length; i16++) {
            shArr[i16] = Short.valueOf(sArr[i16]);
        }
        return shArr;
    }
}
