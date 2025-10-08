package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* loaded from: classes11.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(Parcel parcel) {
        return zza(parcel, 20293);
    }

    public static void finishObjectHeader(Parcel parcel, int i16) {
        zzb(parcel, i16);
    }

    public static void writeBigDecimal(Parcel parcel, int i16, BigDecimal bigDecimal, boolean z16) {
        if (bigDecimal == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigDecimalArray(Parcel parcel, int i16, BigDecimal[] bigDecimalArr, boolean z16) {
        if (bigDecimalArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int length = bigDecimalArr.length;
        parcel.writeInt(length);
        for (int i17 = 0; i17 < length; i17++) {
            parcel.writeByteArray(bigDecimalArr[i17].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i17].scale());
        }
        zzb(parcel, iZza);
    }

    public static void writeBigInteger(Parcel parcel, int i16, BigInteger bigInteger, boolean z16) {
        if (bigInteger == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeByteArray(bigInteger.toByteArray());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigIntegerArray(Parcel parcel, int i16, BigInteger[] bigIntegerArr, boolean z16) {
        if (bigIntegerArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        parcel.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            parcel.writeByteArray(bigInteger.toByteArray());
        }
        zzb(parcel, iZza);
    }

    public static void writeBoolean(Parcel parcel, int i16, boolean z16) {
        zzb(parcel, i16, 4);
        parcel.writeInt(z16 ? 1 : 0);
    }

    public static void writeBooleanArray(Parcel parcel, int i16, boolean[] zArr, boolean z16) {
        if (zArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeBooleanArray(zArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeBooleanList(Parcel parcel, int i16, List<Boolean> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(list.get(i17).booleanValue() ? 1 : 0);
        }
        zzb(parcel, iZza);
    }

    public static void writeBooleanObject(Parcel parcel, int i16, Boolean bool, boolean z16) {
        if (bool != null) {
            zzb(parcel, i16, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z16) {
            zzb(parcel, i16, 0);
        }
    }

    public static void writeBundle(Parcel parcel, int i16, Bundle bundle, boolean z16) {
        if (bundle == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeBundle(bundle);
            zzb(parcel, iZza);
        }
    }

    public static void writeByte(Parcel parcel, int i16, byte b16) {
        zzb(parcel, i16, 4);
        parcel.writeInt(b16);
    }

    public static void writeByteArray(Parcel parcel, int i16, byte[] bArr, boolean z16) {
        if (bArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeByteArray(bArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeByteArrayArray(Parcel parcel, int i16, byte[][] bArr, boolean z16) {
        if (bArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        zzb(parcel, iZza);
    }

    public static void writeByteArraySparseArray(Parcel parcel, int i16, SparseArray<byte[]> sparseArray, boolean z16) {
        if (sparseArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseArray.keyAt(i17));
            parcel.writeByteArray(sparseArray.valueAt(i17));
        }
        zzb(parcel, iZza);
    }

    public static void writeChar(Parcel parcel, int i16, char c16) {
        zzb(parcel, i16, 4);
        parcel.writeInt(c16);
    }

    public static void writeCharArray(Parcel parcel, int i16, char[] cArr, boolean z16) {
        if (cArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeCharArray(cArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDouble(Parcel parcel, int i16, double d16) {
        zzb(parcel, i16, 8);
        parcel.writeDouble(d16);
    }

    public static void writeDoubleArray(Parcel parcel, int i16, double[] dArr, boolean z16) {
        if (dArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeDoubleArray(dArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDoubleList(Parcel parcel, int i16, List<Double> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeDouble(list.get(i17).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeDoubleObject(Parcel parcel, int i16, Double d16, boolean z16) {
        if (d16 != null) {
            zzb(parcel, i16, 8);
            parcel.writeDouble(d16.doubleValue());
        } else if (z16) {
            zzb(parcel, i16, 0);
        }
    }

    public static void writeDoubleSparseArray(Parcel parcel, int i16, SparseArray<Double> sparseArray, boolean z16) {
        if (sparseArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseArray.keyAt(i17));
            parcel.writeDouble(sparseArray.valueAt(i17).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloat(Parcel parcel, int i16, float f16) {
        zzb(parcel, i16, 4);
        parcel.writeFloat(f16);
    }

    public static void writeFloatArray(Parcel parcel, int i16, float[] fArr, boolean z16) {
        if (fArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeFloatArray(fArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeFloatList(Parcel parcel, int i16, List<Float> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeFloat(list.get(i17).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloatObject(Parcel parcel, int i16, Float f16, boolean z16) {
        if (f16 != null) {
            zzb(parcel, i16, 4);
            parcel.writeFloat(f16.floatValue());
        } else if (z16) {
            zzb(parcel, i16, 0);
        }
    }

    public static void writeFloatSparseArray(Parcel parcel, int i16, SparseArray<Float> sparseArray, boolean z16) {
        if (sparseArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseArray.keyAt(i17));
            parcel.writeFloat(sparseArray.valueAt(i17).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIBinder(Parcel parcel, int i16, IBinder iBinder, boolean z16) {
        if (iBinder == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeStrongBinder(iBinder);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderArray(Parcel parcel, int i16, IBinder[] iBinderArr, boolean z16) {
        if (iBinderArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeBinderArray(iBinderArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderList(Parcel parcel, int i16, List<IBinder> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeBinderList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderSparseArray(Parcel parcel, int i16, SparseArray<IBinder> sparseArray, boolean z16) {
        if (sparseArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseArray.keyAt(i17));
            parcel.writeStrongBinder(sparseArray.valueAt(i17));
        }
        zzb(parcel, iZza);
    }

    public static void writeInt(Parcel parcel, int i16, int i17) {
        zzb(parcel, i16, 4);
        parcel.writeInt(i17);
    }

    public static void writeIntArray(Parcel parcel, int i16, int[] iArr, boolean z16) {
        if (iArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeIntArray(iArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIntegerList(Parcel parcel, int i16, List<Integer> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(list.get(i17).intValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIntegerObject(Parcel parcel, int i16, Integer num, boolean z16) {
        if (num != null) {
            zzb(parcel, i16, 4);
            parcel.writeInt(num.intValue());
        } else if (z16) {
            zzb(parcel, i16, 0);
        }
    }

    public static void writeList(Parcel parcel, int i16, List list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeLong(Parcel parcel, int i16, long j16) {
        zzb(parcel, i16, 8);
        parcel.writeLong(j16);
    }

    public static void writeLongArray(Parcel parcel, int i16, long[] jArr, boolean z16) {
        if (jArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeLongArray(jArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeLongList(Parcel parcel, int i16, List<Long> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeLong(list.get(i17).longValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeLongObject(Parcel parcel, int i16, Long l16, boolean z16) {
        if (l16 != null) {
            zzb(parcel, i16, 8);
            parcel.writeLong(l16.longValue());
        } else if (z16) {
            zzb(parcel, i16, 0);
        }
    }

    public static void writeParcel(Parcel parcel, int i16, Parcel parcel2, boolean z16) {
        if (parcel2 == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            zzb(parcel, iZza);
        }
    }

    public static void writeParcelArray(Parcel parcel, int i16, Parcel[] parcelArr, boolean z16) {
        if (parcelArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        parcel.writeInt(parcelArr.length);
        for (Parcel parcel2 : parcelArr) {
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelList(Parcel parcel, int i16, List<Parcel> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            Parcel parcel2 = list.get(i17);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelSparseArray(Parcel parcel, int i16, SparseArray<Parcel> sparseArray, boolean z16) {
        if (sparseArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseArray.keyAt(i17));
            Parcel parcelValueAt = sparseArray.valueAt(i17);
            if (parcelValueAt != null) {
                parcel.writeInt(parcelValueAt.dataSize());
                parcel.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelable(Parcel parcel, int i16, Parcelable parcelable, int i17, boolean z16) {
        if (parcelable == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcelable.writeToParcel(parcel, i17);
            zzb(parcel, iZza);
        }
    }

    public static void writeShort(Parcel parcel, int i16, short s16) {
        zzb(parcel, i16, 4);
        parcel.writeInt(s16);
    }

    public static void writeSparseBooleanArray(Parcel parcel, int i16, SparseBooleanArray sparseBooleanArray, boolean z16) {
        if (sparseBooleanArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            zzb(parcel, iZza);
        }
    }

    public static void writeSparseIntArray(Parcel parcel, int i16, SparseIntArray sparseIntArray, boolean z16) {
        if (sparseIntArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseIntArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseIntArray.keyAt(i17));
            parcel.writeInt(sparseIntArray.valueAt(i17));
        }
        zzb(parcel, iZza);
    }

    public static void writeSparseLongArray(Parcel parcel, int i16, SparseLongArray sparseLongArray, boolean z16) {
        if (sparseLongArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseLongArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseLongArray.keyAt(i17));
            parcel.writeLong(sparseLongArray.valueAt(i17));
        }
        zzb(parcel, iZza);
    }

    public static void writeString(Parcel parcel, int i16, String str, boolean z16) {
        if (str == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeString(str);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringArray(Parcel parcel, int i16, String[] strArr, boolean z16) {
        if (strArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeStringArray(strArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringList(Parcel parcel, int i16, List<String> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
            }
        } else {
            int iZza = zza(parcel, i16);
            parcel.writeStringList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringSparseArray(Parcel parcel, int i16, SparseArray<String> sparseArray, boolean z16) {
        if (sparseArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseArray.keyAt(i17));
            parcel.writeString(sparseArray.valueAt(i17));
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedArray(Parcel parcel, int i16, T[] tArr, int i17, boolean z16) {
        if (tArr == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        parcel.writeInt(tArr.length);
        for (T t16 : tArr) {
            if (t16 == null) {
                parcel.writeInt(0);
            } else {
                zza(parcel, t16, i17);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedList(Parcel parcel, int i16, List<T> list, boolean z16) {
        if (list == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = list.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            T t16 = list.get(i17);
            if (t16 == null) {
                parcel.writeInt(0);
            } else {
                zza(parcel, t16, 0);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(Parcel parcel, int i16, SparseArray<T> sparseArray, boolean z16) {
        if (sparseArray == null) {
            if (z16) {
                zzb(parcel, i16, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i16);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeInt(sparseArray.keyAt(i17));
            T tValueAt = sparseArray.valueAt(i17);
            if (tValueAt == null) {
                parcel.writeInt(0);
            } else {
                zza(parcel, tValueAt, 0);
            }
        }
        zzb(parcel, iZza);
    }

    private static int zza(Parcel parcel, int i16) {
        parcel.writeInt(i16 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void zzb(Parcel parcel, int i16) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i16 - 4);
        parcel.writeInt(iDataPosition - i16);
        parcel.setDataPosition(iDataPosition);
    }

    private static <T extends Parcelable> void zza(Parcel parcel, T t16, int i16) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        t16.writeToParcel(parcel, i16);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    private static void zzb(Parcel parcel, int i16, int i17) {
        if (i17 < 65535) {
            parcel.writeInt(i16 | (i17 << 16));
        } else {
            parcel.writeInt(i16 | (-65536));
            parcel.writeInt(i17);
        }
    }
}
