package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.converter.ConverterWrapper;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* loaded from: classes11.dex */
public abstract class FastJsonResponse {
    protected static final String QUOTE = "\"";
    private int zzwk;
    private byte[] zzwl;
    private boolean zzwm;

    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final FieldCreator CREATOR = new FieldCreator();
        protected final Class<? extends FastJsonResponse> mConcreteType;
        protected final String mConcreteTypeName;
        protected final String mOutputFieldName;
        protected final int mSafeParcelableFieldId;
        protected final int mTypeIn;
        protected final boolean mTypeInArray;
        protected final int mTypeOut;
        protected final boolean mTypeOutArray;
        private final int zzal;
        private FieldMappingDictionary zzwn;
        private FieldConverter<I, O> zzwo;

        public Field(int i16, int i17, boolean z16, int i18, boolean z17, String str, int i19, String str2, ConverterWrapper converterWrapper) {
            this.zzal = i16;
            this.mTypeIn = i17;
            this.mTypeInArray = z16;
            this.mTypeOut = i18;
            this.mTypeOutArray = z17;
            this.mOutputFieldName = str;
            this.mSafeParcelableFieldId = i19;
            if (str2 == null) {
                this.mConcreteType = null;
                this.mConcreteTypeName = null;
            } else {
                this.mConcreteType = SafeParcelResponse.class;
                this.mConcreteTypeName = str2;
            }
            if (converterWrapper == null) {
                this.zzwo = null;
            } else {
                this.zzwo = (FieldConverter<I, O>) converterWrapper.unwrap();
            }
        }

        public static Field<byte[], byte[]> forBase64(String str) {
            return new Field<>(8, false, 8, false, str, -1, null, null);
        }

        public static Field<byte[], byte[]> forBase64UrlSafe(String str) {
            return new Field<>(9, false, 9, false, str, -1, null, null);
        }

        public static Field<BigDecimal, BigDecimal> forBigDecimal(String str) {
            return new Field<>(5, false, 5, false, str, -1, null, null);
        }

        public static Field<ArrayList<BigDecimal>, ArrayList<BigDecimal>> forBigDecimals(String str) {
            return new Field<>(5, true, 5, true, str, -1, null, null);
        }

        public static Field<BigInteger, BigInteger> forBigInteger(String str) {
            return new Field<>(1, false, 1, false, str, -1, null, null);
        }

        public static Field<ArrayList<BigInteger>, ArrayList<BigInteger>> forBigIntegers(String str) {
            return new Field<>(0, true, 1, true, str, -1, null, null);
        }

        public static Field<Boolean, Boolean> forBoolean(String str) {
            return new Field<>(6, false, 6, false, str, -1, null, null);
        }

        public static Field<ArrayList<Boolean>, ArrayList<Boolean>> forBooleans(String str) {
            return new Field<>(6, true, 6, true, str, -1, null, null);
        }

        public static <T extends FastJsonResponse> Field<T, T> forConcreteType(String str, int i16, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i16, cls, null);
        }

        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(String str, int i16, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i16, cls, null);
        }

        public static Field<Double, Double> forDouble(String str) {
            return new Field<>(4, false, 4, false, str, -1, null, null);
        }

        public static Field<ArrayList<Double>, ArrayList<Double>> forDoubles(String str) {
            return new Field<>(4, true, 4, true, str, -1, null, null);
        }

        public static Field<Float, Float> forFloat(String str) {
            return new Field<>(3, false, 3, false, str, -1, null, null);
        }

        public static Field<ArrayList<Float>, ArrayList<Float>> forFloats(String str) {
            return new Field<>(3, true, 3, true, str, -1, null, null);
        }

        public static Field<Integer, Integer> forInteger(String str) {
            return new Field<>(0, false, 0, false, str, -1, null, null);
        }

        public static Field<ArrayList<Integer>, ArrayList<Integer>> forIntegers(String str) {
            return new Field<>(0, true, 0, true, str, -1, null, null);
        }

        public static Field<Long, Long> forLong(String str) {
            return new Field<>(2, false, 2, false, str, -1, null, null);
        }

        public static Field<ArrayList<Long>, ArrayList<Long>> forLongs(String str) {
            return new Field<>(2, true, 2, true, str, -1, null, null);
        }

        public static Field<String, String> forString(String str) {
            return new Field<>(7, false, 7, false, str, -1, null, null);
        }

        public static Field<HashMap<String, String>, HashMap<String, String>> forStringMap(String str) {
            return new Field<>(10, false, 10, false, str, -1, null, null);
        }

        public static Field<ArrayList<String>, ArrayList<String>> forStrings(String str) {
            return new Field<>(7, true, 7, true, str, -1, null, null);
        }

        public static Field withConverter(String str, int i16, FieldConverter<?, ?> fieldConverter, boolean z16) {
            return new Field(fieldConverter.getTypeIn(), z16, fieldConverter.getTypeOut(), false, str, i16, null, fieldConverter);
        }

        private final String zzcz() {
            String str = this.mConcreteTypeName;
            if (str == null) {
                return null;
            }
            return str;
        }

        private final ConverterWrapper zzda() {
            FieldConverter<I, O> fieldConverter = this.zzwo;
            if (fieldConverter == null) {
                return null;
            }
            return ConverterWrapper.wrap(fieldConverter);
        }

        public O convert(I i16) {
            return this.zzwo.convert(i16);
        }

        public I convertBack(O o16) {
            return this.zzwo.convertBack(o16);
        }

        public Field<I, O> copyForDictionary() {
            return new Field<>(this.zzal, this.mTypeIn, this.mTypeInArray, this.mTypeOut, this.mTypeOutArray, this.mOutputFieldName, this.mSafeParcelableFieldId, this.mConcreteTypeName, zzda());
        }

        public Class<? extends FastJsonResponse> getConcreteType() {
            return this.mConcreteType;
        }

        public Map<String, Field<?, ?>> getConcreteTypeFieldMappingFromDictionary() {
            Preconditions.checkNotNull(this.mConcreteTypeName);
            Preconditions.checkNotNull(this.zzwn);
            return this.zzwn.getFieldMapping(this.mConcreteTypeName);
        }

        public String getOutputFieldName() {
            return this.mOutputFieldName;
        }

        public int getSafeParcelableFieldId() {
            return this.mSafeParcelableFieldId;
        }

        public int getTypeIn() {
            return this.mTypeIn;
        }

        public int getTypeOut() {
            return this.mTypeOut;
        }

        public int getVersionCode() {
            return this.zzal;
        }

        public boolean hasConverter() {
            return this.zzwo != null;
        }

        public boolean isTypeInArray() {
            return this.mTypeInArray;
        }

        public boolean isTypeOutArray() {
            return this.mTypeOutArray;
        }

        public boolean isValidSafeParcelableFieldId() {
            return this.mSafeParcelableFieldId != -1;
        }

        public FastJsonResponse newConcreteTypeInstance() {
            Class<? extends FastJsonResponse> cls = this.mConcreteType;
            if (cls != SafeParcelResponse.class) {
                return cls.newInstance();
            }
            Preconditions.checkNotNull(this.zzwn, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.zzwn, this.mConcreteTypeName);
        }

        public void setFieldMappingDictionary(FieldMappingDictionary fieldMappingDictionary) {
            this.zzwn = fieldMappingDictionary;
        }

        public String toString() {
            Objects.ToStringHelper toStringHelperAdd = Objects.toStringHelper(this).add(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE, Integer.valueOf(this.zzal)).add("typeIn", Integer.valueOf(this.mTypeIn)).add("typeInArray", Boolean.valueOf(this.mTypeInArray)).add("typeOut", Integer.valueOf(this.mTypeOut)).add("typeOutArray", Boolean.valueOf(this.mTypeOutArray)).add("outputFieldName", this.mOutputFieldName).add("safeParcelFieldId", Integer.valueOf(this.mSafeParcelableFieldId)).add("concreteTypeName", zzcz());
            Class<? extends FastJsonResponse> concreteType = getConcreteType();
            if (concreteType != null) {
                toStringHelperAdd.add("concreteType.class", concreteType.getCanonicalName());
            }
            FieldConverter<I, O> fieldConverter = this.zzwo;
            if (fieldConverter != null) {
                toStringHelperAdd.add("converterName", fieldConverter.getClass().getCanonicalName());
            }
            return toStringHelperAdd.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
            SafeParcelWriter.writeInt(parcel, 1, getVersionCode());
            SafeParcelWriter.writeInt(parcel, 2, getTypeIn());
            SafeParcelWriter.writeBoolean(parcel, 3, isTypeInArray());
            SafeParcelWriter.writeInt(parcel, 4, getTypeOut());
            SafeParcelWriter.writeBoolean(parcel, 5, isTypeOutArray());
            SafeParcelWriter.writeString(parcel, 6, getOutputFieldName(), false);
            SafeParcelWriter.writeInt(parcel, 7, getSafeParcelableFieldId());
            SafeParcelWriter.writeString(parcel, 8, zzcz(), false);
            SafeParcelWriter.writeParcelable(parcel, 9, zzda(), i16, false);
            SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        }

        public Field(int i16, boolean z16, int i17, boolean z17, String str, int i18, Class<? extends FastJsonResponse> cls, FieldConverter<I, O> fieldConverter) {
            this.zzal = 1;
            this.mTypeIn = i16;
            this.mTypeInArray = z16;
            this.mTypeOut = i17;
            this.mTypeOutArray = z17;
            this.mOutputFieldName = str;
            this.mSafeParcelableFieldId = i18;
            this.mConcreteType = cls;
            this.mConcreteTypeName = cls == null ? null : cls.getCanonicalName();
            this.zzwo = fieldConverter;
        }

        public static Field<byte[], byte[]> forBase64(String str, int i16) {
            return new Field<>(8, false, 8, false, str, i16, null, null);
        }

        public static Field<byte[], byte[]> forBase64UrlSafe(String str, int i16) {
            return new Field<>(9, false, 9, false, str, i16, null, null);
        }

        public static Field<BigDecimal, BigDecimal> forBigDecimal(String str, int i16) {
            return new Field<>(5, false, 5, false, str, i16, null, null);
        }

        public static Field<ArrayList<BigDecimal>, ArrayList<BigDecimal>> forBigDecimals(String str, int i16) {
            return new Field<>(5, true, 5, true, str, i16, null, null);
        }

        public static Field<BigInteger, BigInteger> forBigInteger(String str, int i16) {
            return new Field<>(1, false, 1, false, str, i16, null, null);
        }

        public static Field<ArrayList<BigInteger>, ArrayList<BigInteger>> forBigIntegers(String str, int i16) {
            return new Field<>(0, true, 1, true, str, i16, null, null);
        }

        public static Field<Boolean, Boolean> forBoolean(String str, int i16) {
            return new Field<>(6, false, 6, false, str, i16, null, null);
        }

        public static Field<ArrayList<Boolean>, ArrayList<Boolean>> forBooleans(String str, int i16) {
            return new Field<>(6, true, 6, true, str, i16, null, null);
        }

        public static <T extends FastJsonResponse> Field<T, T> forConcreteType(String str, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, -1, cls, null);
        }

        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(String str, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, -1, cls, null);
        }

        public static Field<Double, Double> forDouble(String str, int i16) {
            return new Field<>(4, false, 4, false, str, i16, null, null);
        }

        public static Field<ArrayList<Double>, ArrayList<Double>> forDoubles(String str, int i16) {
            return new Field<>(4, true, 4, true, str, i16, null, null);
        }

        public static Field<Float, Float> forFloat(String str, int i16) {
            return new Field<>(3, false, 3, false, str, i16, null, null);
        }

        public static Field<ArrayList<Float>, ArrayList<Float>> forFloats(String str, int i16) {
            return new Field<>(3, true, 3, true, str, i16, null, null);
        }

        public static Field<Integer, Integer> forInteger(String str, int i16) {
            return new Field<>(0, false, 0, false, str, i16, null, null);
        }

        public static Field<ArrayList<Integer>, ArrayList<Integer>> forIntegers(String str, int i16) {
            return new Field<>(0, true, 0, true, str, i16, null, null);
        }

        public static Field<Long, Long> forLong(String str, int i16) {
            return new Field<>(2, false, 2, false, str, i16, null, null);
        }

        public static Field<ArrayList<Long>, ArrayList<Long>> forLongs(String str, int i16) {
            return new Field<>(2, true, 2, true, str, i16, null, null);
        }

        public static Field<String, String> forString(String str, int i16) {
            return new Field<>(7, false, 7, false, str, i16, null, null);
        }

        public static Field<HashMap<String, String>, HashMap<String, String>> forStringMap(String str, int i16) {
            return new Field<>(10, false, 10, false, str, i16, null, null);
        }

        public static Field<ArrayList<String>, ArrayList<String>> forStrings(String str, int i16) {
            return new Field<>(7, true, 7, true, str, i16, null, null);
        }

        public static <T extends FieldConverter> Field withConverter(String str, int i16, Class<T> cls, boolean z16) {
            try {
                return withConverter(str, i16, (FieldConverter<?, ?>) cls.newInstance(), z16);
            } catch (IllegalAccessException e16) {
                throw new RuntimeException(e16);
            } catch (InstantiationException e17) {
                throw new RuntimeException(e17);
            }
        }

        public static Field withConverter(String str, FieldConverter<?, ?> fieldConverter, boolean z16) {
            return withConverter(str, -1, fieldConverter, z16);
        }

        public static <T extends FieldConverter> Field withConverter(String str, Class<T> cls, boolean z16) {
            return withConverter(str, -1, cls, z16);
        }
    }

    public interface FieldConverter<I, O> {
        O convert(I i16);

        I convertBack(O o16);

        int getTypeIn();

        int getTypeOut();
    }

    public interface FieldType {
        public static final int BASE64 = 8;
        public static final int BASE64_URL_SAFE = 9;
        public static final int BIG_DECIMAL = 5;
        public static final int BIG_INTEGER = 1;
        public static final int BOOLEAN = 6;
        public static final int CONCRETE_TYPE = 11;
        public static final int DOUBLE = 4;
        public static final int FLOAT = 3;
        public static final int INT = 0;
        public static final int LONG = 2;
        public static final int STRING = 7;
        public static final int STRING_MAP = 10;
    }

    public static InputStream getUnzippedStream(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        if (IOUtils.isGzipByteBuffer(bArr)) {
            try {
                return new GZIPInputStream(byteArrayInputStream);
            } catch (IOException unused) {
            }
        }
        return byteArrayInputStream;
    }

    private final <I, O> void zza(Field<I, O> field, I i16) {
        String outputFieldName = field.getOutputFieldName();
        O oConvert = field.convert(i16);
        switch (field.getTypeOut()) {
            case 0:
                if (zzb(outputFieldName, oConvert)) {
                    setIntegerInternal(field, outputFieldName, ((Integer) oConvert).intValue());
                    return;
                }
                return;
            case 1:
                setBigIntegerInternal(field, outputFieldName, (BigInteger) oConvert);
                return;
            case 2:
                if (zzb(outputFieldName, oConvert)) {
                    setLongInternal(field, outputFieldName, ((Long) oConvert).longValue());
                    return;
                }
                return;
            case 3:
            default:
                int typeOut = field.getTypeOut();
                StringBuilder sb6 = new StringBuilder(44);
                sb6.append("Unsupported type for conversion: ");
                sb6.append(typeOut);
                throw new IllegalStateException(sb6.toString());
            case 4:
                if (zzb(outputFieldName, oConvert)) {
                    setDoubleInternal(field, outputFieldName, ((Double) oConvert).doubleValue());
                    return;
                }
                return;
            case 5:
                setBigDecimalInternal(field, outputFieldName, (BigDecimal) oConvert);
                return;
            case 6:
                if (zzb(outputFieldName, oConvert)) {
                    setBooleanInternal(field, outputFieldName, ((Boolean) oConvert).booleanValue());
                    return;
                }
                return;
            case 7:
                setStringInternal(field, outputFieldName, (String) oConvert);
                return;
            case 8:
            case 9:
                if (zzb(outputFieldName, oConvert)) {
                    setDecodedBytesInternal(field, outputFieldName, (byte[]) oConvert);
                    return;
                }
                return;
        }
    }

    private static <O> boolean zzb(String str, O o16) {
        if (o16 != null) {
            return true;
        }
        if (!Log.isLoggable("FastJsonResponse", 6)) {
            return false;
        }
        new StringBuilder(String.valueOf(str).length() + 58);
        return false;
    }

    public <T extends FastJsonResponse> void addConcreteType(String str, T t16) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    public <T extends FastJsonResponse> void addConcreteTypeArray(String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public <T extends FastJsonResponse> void addConcreteTypeArrayInternal(Field<?, ?> field, String str, ArrayList<T> arrayList) {
        addConcreteTypeArray(str, arrayList);
    }

    public <T extends FastJsonResponse> void addConcreteTypeInternal(Field<?, ?> field, String str, T t16) {
        addConcreteType(str, t16);
    }

    public HashMap<String, Object> getConcreteTypeArrays() {
        return null;
    }

    public HashMap<String, Object> getConcreteTypes() {
        return null;
    }

    public abstract Map<String, Field<?, ?>> getFieldMappings();

    public Object getFieldValue(Field field) {
        String outputFieldName = field.getOutputFieldName();
        if (field.getConcreteType() == null) {
            return getValueObject(field.getOutputFieldName());
        }
        Preconditions.checkState(getValueObject(field.getOutputFieldName()) == null, "Concrete field shouldn't be value object: %s", field.getOutputFieldName());
        HashMap<String, Object> concreteTypeArrays = field.isTypeOutArray() ? getConcreteTypeArrays() : getConcreteTypes();
        if (concreteTypeArrays != null) {
            return concreteTypeArrays.get(outputFieldName);
        }
        try {
            char upperCase = Character.toUpperCase(outputFieldName.charAt(0));
            String strSubstring = outputFieldName.substring(1);
            StringBuilder sb6 = new StringBuilder(String.valueOf(strSubstring).length() + 4);
            sb6.append("get");
            sb6.append(upperCase);
            sb6.append(strSubstring);
            return getClass().getMethod(sb6.toString(), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <O, I> I getOriginalValue(Field<I, O> field, Object obj) {
        return ((Field) field).zzwo != null ? field.convertBack(obj) : obj;
    }

    public PostProcessor<? extends FastJsonResponse> getPostProcessor() {
        return null;
    }

    public byte[] getResponseBody() throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th6;
        Preconditions.checkState(this.zzwm);
        GZIPInputStream gZIPInputStream2 = null;
        try {
            try {
                gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(this.zzwl));
                try {
                    byte[] bArr = new byte[4096];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i16 = gZIPInputStream.read(bArr, 0, 4096);
                        if (i16 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i16);
                    }
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        gZIPInputStream.close();
                    } catch (IOException unused) {
                    }
                    return byteArray;
                } catch (IOException unused2) {
                    gZIPInputStream2 = gZIPInputStream;
                    byte[] bArr2 = this.zzwl;
                    if (gZIPInputStream2 != null) {
                        try {
                            gZIPInputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return bArr2;
                } catch (Throwable th7) {
                    th6 = th7;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th6;
                }
            } catch (IOException unused5) {
            }
        } catch (Throwable th8) {
            gZIPInputStream = gZIPInputStream2;
            th6 = th8;
        }
    }

    public int getResponseCode() {
        Preconditions.checkState(this.zzwm);
        return this.zzwk;
    }

    public abstract Object getValueObject(String str);

    public boolean isConcreteTypeArrayFieldSet(String str) {
        throw new UnsupportedOperationException("Concrete type arrays not supported");
    }

    public boolean isConcreteTypeFieldSet(String str) {
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    public boolean isFieldSet(Field field) {
        if (field.getTypeOut() != 11) {
            return isPrimitiveFieldSet(field.getOutputFieldName());
        }
        boolean zIsTypeOutArray = field.isTypeOutArray();
        String outputFieldName = field.getOutputFieldName();
        return zIsTypeOutArray ? isConcreteTypeArrayFieldSet(outputFieldName) : isConcreteTypeFieldSet(outputFieldName);
    }

    public abstract boolean isPrimitiveFieldSet(String str);

    public <T extends FastJsonResponse> void parseNetworkResponse(int i16, byte[] bArr) throws IOException {
        this.zzwk = i16;
        this.zzwl = bArr;
        this.zzwm = true;
        InputStream unzippedStream = getUnzippedStream(bArr);
        try {
            new FastParser().parse(unzippedStream, (InputStream) this);
        } finally {
            try {
                unzippedStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public final <O> void setBigDecimal(Field<BigDecimal, O> field, BigDecimal bigDecimal) {
        if (((Field) field).zzwo != null) {
            zza(field, bigDecimal);
        } else {
            setBigDecimalInternal(field, field.getOutputFieldName(), bigDecimal);
        }
    }

    public void setBigDecimalInternal(Field<?, ?> field, String str, BigDecimal bigDecimal) {
        setBigDecimal(str, bigDecimal);
    }

    public final <O> void setBigDecimals(Field<ArrayList<BigDecimal>, O> field, ArrayList<BigDecimal> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setBigDecimalsInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setBigDecimalsInternal(Field<?, ?> field, String str, ArrayList<BigDecimal> arrayList) {
        setBigDecimals(str, arrayList);
    }

    public final <O> void setBigInteger(Field<BigInteger, O> field, BigInteger bigInteger) {
        if (((Field) field).zzwo != null) {
            zza(field, bigInteger);
        } else {
            setBigIntegerInternal(field, field.getOutputFieldName(), bigInteger);
        }
    }

    public void setBigIntegerInternal(Field<?, ?> field, String str, BigInteger bigInteger) {
        setBigInteger(str, bigInteger);
    }

    public final <O> void setBigIntegers(Field<ArrayList<BigInteger>, O> field, ArrayList<BigInteger> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setBigIntegersInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setBigIntegersInternal(Field<?, ?> field, String str, ArrayList<BigInteger> arrayList) {
        setBigIntegers(str, arrayList);
    }

    public final <O> void setBoolean(Field<Boolean, O> field, boolean z16) {
        if (((Field) field).zzwo != null) {
            zza(field, Boolean.valueOf(z16));
        } else {
            setBooleanInternal(field, field.getOutputFieldName(), z16);
        }
    }

    public void setBooleanInternal(Field<?, ?> field, String str, boolean z16) {
        setBoolean(str, z16);
    }

    public final <O> void setBooleans(Field<ArrayList<Boolean>, O> field, ArrayList<Boolean> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setBooleansInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setBooleansInternal(Field<?, ?> field, String str, ArrayList<Boolean> arrayList) {
        setBooleans(str, arrayList);
    }

    public final <O> void setDecodedBytes(Field<byte[], O> field, byte[] bArr) {
        if (((Field) field).zzwo != null) {
            zza(field, bArr);
        } else {
            setDecodedBytesInternal(field, field.getOutputFieldName(), bArr);
        }
    }

    public void setDecodedBytesInternal(Field<?, ?> field, String str, byte[] bArr) {
        setDecodedBytes(str, bArr);
    }

    public final <O> void setDouble(Field<Double, O> field, double d16) {
        if (((Field) field).zzwo != null) {
            zza(field, Double.valueOf(d16));
        } else {
            setDoubleInternal(field, field.getOutputFieldName(), d16);
        }
    }

    public void setDoubleInternal(Field<?, ?> field, String str, double d16) {
        setDouble(str, d16);
    }

    public final <O> void setDoubles(Field<ArrayList<Double>, O> field, ArrayList<Double> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setDoublesInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setDoublesInternal(Field<?, ?> field, String str, ArrayList<Double> arrayList) {
        setDoubles(str, arrayList);
    }

    public final <O> void setFloat(Field<Float, O> field, float f16) {
        if (((Field) field).zzwo != null) {
            zza(field, Float.valueOf(f16));
        } else {
            setFloatInternal(field, field.getOutputFieldName(), f16);
        }
    }

    public void setFloatInternal(Field<?, ?> field, String str, float f16) {
        setFloat(str, f16);
    }

    public final <O> void setFloats(Field<ArrayList<Float>, O> field, ArrayList<Float> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setFloatsInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setFloatsInternal(Field<?, ?> field, String str, ArrayList<Float> arrayList) {
        setFloats(str, arrayList);
    }

    public final <O> void setInteger(Field<Integer, O> field, int i16) {
        if (((Field) field).zzwo != null) {
            zza(field, Integer.valueOf(i16));
        } else {
            setIntegerInternal(field, field.getOutputFieldName(), i16);
        }
    }

    public void setIntegerInternal(Field<?, ?> field, String str, int i16) {
        setInteger(str, i16);
    }

    public final <O> void setIntegers(Field<ArrayList<Integer>, O> field, ArrayList<Integer> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setIntegersInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setIntegersInternal(Field<?, ?> field, String str, ArrayList<Integer> arrayList) {
        setIntegers(str, arrayList);
    }

    public final <O> void setLong(Field<Long, O> field, long j16) {
        if (((Field) field).zzwo != null) {
            zza(field, Long.valueOf(j16));
        } else {
            setLongInternal(field, field.getOutputFieldName(), j16);
        }
    }

    public void setLongInternal(Field<?, ?> field, String str, long j16) {
        setLong(str, j16);
    }

    public final <O> void setLongs(Field<ArrayList<Long>, O> field, ArrayList<Long> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setLongsInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setLongsInternal(Field<?, ?> field, String str, ArrayList<Long> arrayList) {
        setLongs(str, arrayList);
    }

    public final <O> void setString(Field<String, O> field, String str) {
        if (((Field) field).zzwo != null) {
            zza(field, str);
        } else {
            setStringInternal(field, field.getOutputFieldName(), str);
        }
    }

    public void setStringInternal(Field<?, ?> field, String str, String str2) {
        setString(str, str2);
    }

    public final <O> void setStringMap(Field<Map<String, String>, O> field, Map<String, String> map) {
        if (((Field) field).zzwo != null) {
            zza(field, map);
        } else {
            setStringMapInternal(field, field.getOutputFieldName(), map);
        }
    }

    public void setStringMapInternal(Field<?, ?> field, String str, Map<String, String> map) {
        setStringMap(str, map);
    }

    public final <O> void setStrings(Field<ArrayList<String>, O> field, ArrayList<String> arrayList) {
        if (((Field) field).zzwo != null) {
            zza(field, arrayList);
        } else {
            setStringsInternal(field, field.getOutputFieldName(), arrayList);
        }
    }

    public void setStringsInternal(Field<?, ?> field, String str, ArrayList<String> arrayList) {
        setStrings(str, arrayList);
    }

    public String toString() {
        String str;
        String strEncode;
        Map<String, Field<?, ?>> fieldMappings = getFieldMappings();
        StringBuilder sb6 = new StringBuilder(100);
        for (String str2 : fieldMappings.keySet()) {
            Field<?, ?> field = fieldMappings.get(str2);
            if (isFieldSet(field)) {
                Object originalValue = getOriginalValue(field, getFieldValue(field));
                if (sb6.length() == 0) {
                    sb6.append("{");
                } else {
                    sb6.append(",");
                }
                sb6.append(QUOTE);
                sb6.append(str2);
                sb6.append("\":");
                if (originalValue != null) {
                    switch (field.getTypeOut()) {
                        case 8:
                            sb6.append(QUOTE);
                            strEncode = Base64Utils.encode((byte[]) originalValue);
                            sb6.append(strEncode);
                            sb6.append(QUOTE);
                            break;
                        case 9:
                            sb6.append(QUOTE);
                            strEncode = Base64Utils.encodeUrlSafe((byte[]) originalValue);
                            sb6.append(strEncode);
                            sb6.append(QUOTE);
                            break;
                        case 10:
                            MapUtils.writeStringMapToJson(sb6, (HashMap) originalValue);
                            break;
                        default:
                            if (field.isTypeInArray()) {
                                ArrayList arrayList = (ArrayList) originalValue;
                                sb6.append("[");
                                int size = arrayList.size();
                                for (int i16 = 0; i16 < size; i16++) {
                                    if (i16 > 0) {
                                        sb6.append(",");
                                    }
                                    Object obj = arrayList.get(i16);
                                    if (obj != null) {
                                        zza(sb6, field, obj);
                                    }
                                }
                                str = "]";
                                break;
                            } else {
                                zza(sb6, field, originalValue);
                                break;
                            }
                    }
                } else {
                    str = "null";
                }
                sb6.append(str);
            }
        }
        sb6.append(sb6.length() > 0 ? "}" : "{}");
        return sb6.toString();
    }

    private static void zza(StringBuilder sb6, Field field, Object obj) {
        String string;
        if (field.getTypeIn() == 11) {
            string = field.getConcreteType().cast(obj).toString();
        } else if (field.getTypeIn() != 7) {
            sb6.append(obj);
            return;
        } else {
            string = QUOTE;
            sb6.append(QUOTE);
            sb6.append(JsonUtils.escapeString((String) obj));
        }
        sb6.append(string);
    }

    public void setBigDecimal(String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public void setBigDecimals(String str, ArrayList<BigDecimal> arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public void setBigInteger(String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public void setBigIntegers(String str, ArrayList<BigInteger> arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public void setBoolean(String str, boolean z16) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    public void setBooleans(String str, ArrayList<Boolean> arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public void setDecodedBytes(String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    public void setDouble(String str, double d16) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public void setDoubles(String str, ArrayList<Double> arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    public void setFloat(String str, float f16) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public void setFloats(String str, ArrayList<Float> arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public void setInteger(String str, int i16) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    public void setIntegers(String str, ArrayList<Integer> arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public void setLong(String str, long j16) {
        throw new UnsupportedOperationException("Long not supported");
    }

    public void setLongs(String str, ArrayList<Long> arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    public void setString(String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    public void setStringMap(String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    public void setStrings(String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }
}
