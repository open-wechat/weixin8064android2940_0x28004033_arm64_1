package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new SafeParcelResponseCreator();
    private final String mClassName;
    private final int zzal;
    private final FieldMappingDictionary zzwn;
    private final Parcel zzxq;
    private final int zzxr;
    private int zzxs;
    private int zzxt;

    public SafeParcelResponse(int i16, Parcel parcel, FieldMappingDictionary fieldMappingDictionary) {
        this.zzal = i16;
        this.zzxq = (Parcel) Preconditions.checkNotNull(parcel);
        this.zzxr = 2;
        this.zzwn = fieldMappingDictionary;
        this.mClassName = fieldMappingDictionary == null ? null : fieldMappingDictionary.getRootClassName();
        this.zzxs = 2;
    }

    public static HashMap<String, String> convertBundleToStringMap(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        for (String str : bundle.keySet()) {
            map.put(str, bundle.getString(str));
        }
        return map;
    }

    public static Bundle convertStringMapToBundle(HashMap<String, String> map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, map.get(str));
        }
        return bundle;
    }

    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(T t16) {
        String canonicalName = t16.getClass().getCanonicalName();
        return new SafeParcelResponse(t16, zza(t16), canonicalName);
    }

    public static FieldMappingDictionary generateDictionary(Class<? extends FastJsonResponse> cls) {
        try {
            return zza(cls.newInstance());
        } catch (IllegalAccessException e16) {
            String strValueOf = String.valueOf(cls.getCanonicalName());
            throw new IllegalStateException(strValueOf.length() != 0 ? "Could not access object of type ".concat(strValueOf) : new String("Could not access object of type "), e16);
        } catch (InstantiationException e17) {
            String strValueOf2 = String.valueOf(cls.getCanonicalName());
            throw new IllegalStateException(strValueOf2.length() != 0 ? "Could not instantiate an object of type ".concat(strValueOf2) : new String("Could not instantiate an object of type "), e17);
        }
    }

    private static FieldMappingDictionary zza(FastJsonResponse fastJsonResponse) {
        FieldMappingDictionary fieldMappingDictionary = new FieldMappingDictionary(fastJsonResponse.getClass());
        zza(fieldMappingDictionary, fastJsonResponse);
        fieldMappingDictionary.copyInternalFieldMappings();
        fieldMappingDictionary.linkFields();
        return fieldMappingDictionary;
    }

    private final void zzb(FastJsonResponse.Field<?, ?> field) {
        if (!field.isValidSafeParcelableFieldId()) {
            throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
        }
        Parcel parcel = this.zzxq;
        if (parcel == null) {
            throw new IllegalStateException("Internal Parcel object is null.");
        }
        int i16 = this.zzxs;
        if (i16 == 0) {
            this.zzxt = SafeParcelWriter.beginObjectHeader(parcel);
            this.zzxs = 1;
        } else if (i16 != 1) {
            if (i16 == 2) {
                throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
            }
            throw new IllegalStateException("Unknown parse state in SafeParcelResponse.");
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public <T extends FastJsonResponse> void addConcreteTypeArrayInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<T> arrayList) {
        zzb(field);
        ArrayList arrayList2 = new ArrayList();
        arrayList.size();
        int size = arrayList.size();
        int i16 = 0;
        while (i16 < size) {
            T t16 = arrayList.get(i16);
            i16++;
            arrayList2.add(((SafeParcelResponse) t16).getParcel());
        }
        SafeParcelWriter.writeParcelList(this.zzxq, field.getSafeParcelableFieldId(), arrayList2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public <T extends FastJsonResponse> void addConcreteTypeInternal(FastJsonResponse.Field<?, ?> field, String str, T t16) {
        zzb(field);
        SafeParcelWriter.writeParcel(this.zzxq, field.getSafeParcelableFieldId(), ((SafeParcelResponse) t16).getParcel(), true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        FieldMappingDictionary fieldMappingDictionary = this.zzwn;
        if (fieldMappingDictionary == null) {
            return null;
        }
        return fieldMappingDictionary.getFieldMapping(this.mClassName);
    }

    public Parcel getParcel() {
        int i16 = this.zzxs;
        if (i16 != 0) {
            if (i16 == 1) {
            }
            return this.zzxq;
        }
        this.zzxt = SafeParcelWriter.beginObjectHeader(this.zzxq);
        SafeParcelWriter.finishObjectHeader(this.zzxq, this.zzxt);
        this.zzxs = 2;
        return this.zzxq;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public int getVersionCode() {
        return this.zzal;
    }

    public <T extends SafeParcelable> T inflate(Parcelable.Creator<T> creator) {
        Parcel parcel = getParcel();
        parcel.setDataPosition(0);
        return creator.createFromParcel(parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBigDecimalInternal(FastJsonResponse.Field<?, ?> field, String str, BigDecimal bigDecimal) {
        zzb(field);
        SafeParcelWriter.writeBigDecimal(this.zzxq, field.getSafeParcelableFieldId(), bigDecimal, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBigDecimalsInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        zzb(field);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i16 = 0; i16 < size; i16++) {
            bigDecimalArr[i16] = arrayList.get(i16);
        }
        SafeParcelWriter.writeBigDecimalArray(this.zzxq, field.getSafeParcelableFieldId(), bigDecimalArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBigIntegerInternal(FastJsonResponse.Field<?, ?> field, String str, BigInteger bigInteger) {
        zzb(field);
        SafeParcelWriter.writeBigInteger(this.zzxq, field.getSafeParcelableFieldId(), bigInteger, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBigIntegersInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        zzb(field);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i16 = 0; i16 < size; i16++) {
            bigIntegerArr[i16] = arrayList.get(i16);
        }
        SafeParcelWriter.writeBigIntegerArray(this.zzxq, field.getSafeParcelableFieldId(), bigIntegerArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBooleanInternal(FastJsonResponse.Field<?, ?> field, String str, boolean z16) {
        zzb(field);
        SafeParcelWriter.writeBoolean(this.zzxq, field.getSafeParcelableFieldId(), z16);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBooleansInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        zzb(field);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i16 = 0; i16 < size; i16++) {
            zArr[i16] = arrayList.get(i16).booleanValue();
        }
        SafeParcelWriter.writeBooleanArray(this.zzxq, field.getSafeParcelableFieldId(), zArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setDecodedBytesInternal(FastJsonResponse.Field<?, ?> field, String str, byte[] bArr) {
        zzb(field);
        SafeParcelWriter.writeByteArray(this.zzxq, field.getSafeParcelableFieldId(), bArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setDoubleInternal(FastJsonResponse.Field<?, ?> field, String str, double d16) {
        zzb(field);
        SafeParcelWriter.writeDouble(this.zzxq, field.getSafeParcelableFieldId(), d16);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setDoublesInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        zzb(field);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i16 = 0; i16 < size; i16++) {
            dArr[i16] = arrayList.get(i16).doubleValue();
        }
        SafeParcelWriter.writeDoubleArray(this.zzxq, field.getSafeParcelableFieldId(), dArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setFloatInternal(FastJsonResponse.Field<?, ?> field, String str, float f16) {
        zzb(field);
        SafeParcelWriter.writeFloat(this.zzxq, field.getSafeParcelableFieldId(), f16);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setFloatsInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        zzb(field);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i16 = 0; i16 < size; i16++) {
            fArr[i16] = arrayList.get(i16).floatValue();
        }
        SafeParcelWriter.writeFloatArray(this.zzxq, field.getSafeParcelableFieldId(), fArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setIntegerInternal(FastJsonResponse.Field<?, ?> field, String str, int i16) {
        zzb(field);
        SafeParcelWriter.writeInt(this.zzxq, field.getSafeParcelableFieldId(), i16);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setIntegersInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        zzb(field);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = arrayList.get(i16).intValue();
        }
        SafeParcelWriter.writeIntArray(this.zzxq, field.getSafeParcelableFieldId(), iArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setLongInternal(FastJsonResponse.Field<?, ?> field, String str, long j16) {
        zzb(field);
        SafeParcelWriter.writeLong(this.zzxq, field.getSafeParcelableFieldId(), j16);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setLongsInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        zzb(field);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i16 = 0; i16 < size; i16++) {
            jArr[i16] = arrayList.get(i16).longValue();
        }
        SafeParcelWriter.writeLongArray(this.zzxq, field.getSafeParcelableFieldId(), jArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setStringInternal(FastJsonResponse.Field<?, ?> field, String str, String str2) {
        zzb(field);
        SafeParcelWriter.writeString(this.zzxq, field.getSafeParcelableFieldId(), str2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setStringMapInternal(FastJsonResponse.Field<?, ?> field, String str, Map<String, String> map) {
        zzb(field);
        Bundle bundle = new Bundle();
        for (String str2 : map.keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        SafeParcelWriter.writeBundle(this.zzxq, field.getSafeParcelableFieldId(), bundle, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setStringsInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<String> arrayList) {
        zzb(field);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i16 = 0; i16 < size; i16++) {
            strArr[i16] = arrayList.get(i16);
        }
        SafeParcelWriter.writeStringArray(this.zzxq, field.getSafeParcelableFieldId(), strArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public String toString() {
        Preconditions.checkNotNull(this.zzwn, "Cannot convert to JSON on client side.");
        Parcel parcel = getParcel();
        parcel.setDataPosition(0);
        StringBuilder sb6 = new StringBuilder(100);
        zza(sb6, this.zzwn.getFieldMapping(this.mClassName), parcel);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        FieldMappingDictionary fieldMappingDictionary;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getVersionCode());
        SafeParcelWriter.writeParcel(parcel, 2, getParcel(), false);
        int i17 = this.zzxr;
        if (i17 == 0) {
            fieldMappingDictionary = null;
        } else {
            if (i17 != 1 && i17 != 2) {
                int i18 = this.zzxr;
                StringBuilder sb6 = new StringBuilder(34);
                sb6.append("Invalid creation type: ");
                sb6.append(i18);
                throw new IllegalStateException(sb6.toString());
            }
            fieldMappingDictionary = this.zzwn;
        }
        SafeParcelWriter.writeParcelable(parcel, 3, fieldMappingDictionary, i16, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    private SafeParcelResponse(SafeParcelable safeParcelable, FieldMappingDictionary fieldMappingDictionary, String str) {
        this.zzal = 1;
        Parcel parcelObtain = Parcel.obtain();
        this.zzxq = parcelObtain;
        safeParcelable.writeToParcel(parcelObtain, 0);
        this.zzxr = 1;
        this.zzwn = (FieldMappingDictionary) Preconditions.checkNotNull(fieldMappingDictionary);
        this.mClassName = (String) Preconditions.checkNotNull(str);
        this.zzxs = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void zza(FieldMappingDictionary fieldMappingDictionary, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        if (fieldMappingDictionary.hasFieldMappingForClass(cls)) {
            return;
        }
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        fieldMappingDictionary.put(cls, fieldMappings);
        Iterator<String> it = fieldMappings.keySet().iterator();
        while (it.hasNext()) {
            FastJsonResponse.Field<?, ?> field = fieldMappings.get(it.next());
            Class<? extends FastJsonResponse> concreteType = field.getConcreteType();
            if (concreteType != null) {
                try {
                    zza(fieldMappingDictionary, concreteType.newInstance());
                } catch (IllegalAccessException e16) {
                    String strValueOf = String.valueOf(field.getConcreteType().getCanonicalName());
                    throw new IllegalStateException(strValueOf.length() != 0 ? "Could not access object of type ".concat(strValueOf) : new String("Could not access object of type "), e16);
                } catch (InstantiationException e17) {
                    String strValueOf2 = String.valueOf(field.getConcreteType().getCanonicalName());
                    throw new IllegalStateException(strValueOf2.length() != 0 ? "Could not instantiate an object of type ".concat(strValueOf2) : new String("Could not instantiate an object of type "), e17);
                }
            }
        }
    }

    private final void zzb(StringBuilder sb6, FastJsonResponse.Field<?, ?> field, Object obj) {
        if (!field.isTypeInArray()) {
            zza(sb6, field.getTypeIn(), obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb6.append("[");
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (i16 != 0) {
                sb6.append(",");
            }
            zza(sb6, field.getTypeIn(), arrayList.get(i16));
        }
        sb6.append("]");
    }

    public SafeParcelResponse(FieldMappingDictionary fieldMappingDictionary) {
        this(fieldMappingDictionary, fieldMappingDictionary.getRootClassName());
    }

    private static void zza(StringBuilder sb6, int i16, Object obj) {
        switch (i16) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb6.append(obj);
                return;
            case 7:
                sb6.append("\"");
                sb6.append(JsonUtils.escapeString(obj.toString()));
                sb6.append("\"");
                return;
            case 8:
                sb6.append("\"");
                sb6.append(Base64Utils.encode((byte[]) obj));
                sb6.append("\"");
                return;
            case 9:
                sb6.append("\"");
                sb6.append(Base64Utils.encodeUrlSafe((byte[]) obj));
                sb6.append("\"");
                return;
            case 10:
                MapUtils.writeStringMapToJson(sb6, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb7 = new StringBuilder(26);
                sb7.append("Unknown type = ");
                sb7.append(i16);
                throw new IllegalArgumentException(sb7.toString());
        }
    }

    public SafeParcelResponse(FieldMappingDictionary fieldMappingDictionary, String str) {
        this.zzal = 1;
        this.zzxq = Parcel.obtain();
        this.zzxr = 0;
        this.zzwn = (FieldMappingDictionary) Preconditions.checkNotNull(fieldMappingDictionary);
        this.mClassName = (String) Preconditions.checkNotNull(str);
        this.zzxs = 0;
    }

    private final void zza(StringBuilder sb6, Map<String, FastJsonResponse.Field<?, ?>> map, Parcel parcel) {
        Object objCreateBigInteger;
        String strEscapeString;
        String str;
        Object objValueOf;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry<String, FastJsonResponse.Field<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().getSafeParcelableFieldId(), entry);
        }
        sb6.append('{');
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        boolean z16 = false;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.getFieldId(header));
            if (entry2 != null) {
                if (z16) {
                    sb6.append(",");
                }
                String str2 = (String) entry2.getKey();
                FastJsonResponse.Field<?, ?> field = (FastJsonResponse.Field) entry2.getValue();
                sb6.append("\"");
                sb6.append(str2);
                sb6.append("\":");
                if (field.hasConverter()) {
                    switch (field.getTypeOut()) {
                        case 0:
                            objValueOf = Integer.valueOf(SafeParcelReader.readInt(parcel, header));
                            break;
                        case 1:
                            objValueOf = SafeParcelReader.createBigInteger(parcel, header);
                            break;
                        case 2:
                            objValueOf = Long.valueOf(SafeParcelReader.readLong(parcel, header));
                            break;
                        case 3:
                            objValueOf = Float.valueOf(SafeParcelReader.readFloat(parcel, header));
                            break;
                        case 4:
                            objValueOf = Double.valueOf(SafeParcelReader.readDouble(parcel, header));
                            break;
                        case 5:
                            objValueOf = SafeParcelReader.createBigDecimal(parcel, header);
                            break;
                        case 6:
                            objValueOf = Boolean.valueOf(SafeParcelReader.readBoolean(parcel, header));
                            break;
                        case 7:
                            objValueOf = SafeParcelReader.createString(parcel, header);
                            break;
                        case 8:
                        case 9:
                            objValueOf = SafeParcelReader.createByteArray(parcel, header);
                            break;
                        case 10:
                            objValueOf = convertBundleToStringMap(SafeParcelReader.createBundle(parcel, header));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            int typeOut = field.getTypeOut();
                            StringBuilder sb7 = new StringBuilder(36);
                            sb7.append("Unknown field out type = ");
                            sb7.append(typeOut);
                            throw new IllegalArgumentException(sb7.toString());
                    }
                    zzb(sb6, field, getOriginalValue(field, objValueOf));
                } else {
                    if (field.isTypeOutArray()) {
                        sb6.append("[");
                        switch (field.getTypeOut()) {
                            case 0:
                                ArrayUtils.writeArray(sb6, SafeParcelReader.createIntArray(parcel, header));
                                break;
                            case 1:
                                ArrayUtils.writeArray(sb6, SafeParcelReader.createBigIntegerArray(parcel, header));
                                break;
                            case 2:
                                ArrayUtils.writeArray(sb6, SafeParcelReader.createLongArray(parcel, header));
                                break;
                            case 3:
                                ArrayUtils.writeArray(sb6, SafeParcelReader.createFloatArray(parcel, header));
                                break;
                            case 4:
                                ArrayUtils.writeArray(sb6, SafeParcelReader.createDoubleArray(parcel, header));
                                break;
                            case 5:
                                ArrayUtils.writeArray(sb6, SafeParcelReader.createBigDecimalArray(parcel, header));
                                break;
                            case 6:
                                ArrayUtils.writeArray(sb6, SafeParcelReader.createBooleanArray(parcel, header));
                                break;
                            case 7:
                                ArrayUtils.writeStringArray(sb6, SafeParcelReader.createStringArray(parcel, header));
                                break;
                            case 8:
                            case 9:
                            case 10:
                                throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            case 11:
                                Parcel[] parcelArrCreateParcelArray = SafeParcelReader.createParcelArray(parcel, header);
                                int length = parcelArrCreateParcelArray.length;
                                for (int i16 = 0; i16 < length; i16++) {
                                    if (i16 > 0) {
                                        sb6.append(",");
                                    }
                                    parcelArrCreateParcelArray[i16].setDataPosition(0);
                                    zza(sb6, field.getConcreteTypeFieldMappingFromDictionary(), parcelArrCreateParcelArray[i16]);
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out.");
                        }
                        str = "]";
                    } else {
                        switch (field.getTypeOut()) {
                            case 0:
                                sb6.append(SafeParcelReader.readInt(parcel, header));
                                break;
                            case 1:
                                objCreateBigInteger = SafeParcelReader.createBigInteger(parcel, header);
                                sb6.append(objCreateBigInteger);
                                break;
                            case 2:
                                sb6.append(SafeParcelReader.readLong(parcel, header));
                                break;
                            case 3:
                                sb6.append(SafeParcelReader.readFloat(parcel, header));
                                break;
                            case 4:
                                sb6.append(SafeParcelReader.readDouble(parcel, header));
                                break;
                            case 5:
                                objCreateBigInteger = SafeParcelReader.createBigDecimal(parcel, header);
                                sb6.append(objCreateBigInteger);
                                break;
                            case 6:
                                sb6.append(SafeParcelReader.readBoolean(parcel, header));
                                break;
                            case 7:
                                String strCreateString = SafeParcelReader.createString(parcel, header);
                                sb6.append("\"");
                                strEscapeString = JsonUtils.escapeString(strCreateString);
                                sb6.append(strEscapeString);
                                sb6.append("\"");
                                break;
                            case 8:
                                byte[] bArrCreateByteArray = SafeParcelReader.createByteArray(parcel, header);
                                sb6.append("\"");
                                strEscapeString = Base64Utils.encode(bArrCreateByteArray);
                                sb6.append(strEscapeString);
                                sb6.append("\"");
                                break;
                            case 9:
                                byte[] bArrCreateByteArray2 = SafeParcelReader.createByteArray(parcel, header);
                                sb6.append("\"");
                                strEscapeString = Base64Utils.encodeUrlSafe(bArrCreateByteArray2);
                                sb6.append(strEscapeString);
                                sb6.append("\"");
                                break;
                            case 10:
                                Bundle bundleCreateBundle = SafeParcelReader.createBundle(parcel, header);
                                Set<String> setKeySet = bundleCreateBundle.keySet();
                                setKeySet.size();
                                sb6.append("{");
                                boolean z17 = true;
                                for (String str3 : setKeySet) {
                                    if (!z17) {
                                        sb6.append(",");
                                    }
                                    sb6.append("\"");
                                    sb6.append(str3);
                                    sb6.append("\"");
                                    sb6.append(":");
                                    sb6.append("\"");
                                    sb6.append(JsonUtils.escapeString(bundleCreateBundle.getString(str3)));
                                    sb6.append("\"");
                                    z17 = false;
                                }
                                str = "}";
                                break;
                            case 11:
                                Parcel parcelCreateParcel = SafeParcelReader.createParcel(parcel, header);
                                parcelCreateParcel.setDataPosition(0);
                                zza(sb6, field.getConcreteTypeFieldMappingFromDictionary(), parcelCreateParcel);
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out");
                        }
                    }
                    sb6.append(str);
                }
                z16 = true;
            }
        }
        if (parcel.dataPosition() == iValidateObjectHeader) {
            sb6.append('}');
            return;
        }
        StringBuilder sb8 = new StringBuilder(37);
        sb8.append("Overread allowed size end=");
        sb8.append(iValidateObjectHeader);
        throw new SafeParcelReader.ParseException(sb8.toString(), parcel);
    }
}
