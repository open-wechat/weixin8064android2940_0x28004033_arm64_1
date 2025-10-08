package com.google.android.gms.wearable;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes11.dex */
public class DataMap {
    public static final String TAG = "DataMap";
    private final HashMap<String, Object> zzq = new HashMap<>();

    public static ArrayList<DataMap> arrayListFromBundleArrayList(ArrayList<Bundle> arrayList) {
        ArrayList<DataMap> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        int i16 = 0;
        while (i16 < size) {
            Bundle bundle = arrayList.get(i16);
            i16++;
            arrayList2.add(fromBundle(bundle));
        }
        return arrayList2;
    }

    public static DataMap fromBundle(Bundle bundle) {
        bundle.setClassLoader(Asset.class.getClassLoader());
        DataMap dataMap = new DataMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof String) {
                dataMap.putString(str, (String) obj);
            } else if (obj instanceof Integer) {
                dataMap.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                dataMap.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                dataMap.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Float) {
                dataMap.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Boolean) {
                dataMap.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataMap.putByte(str, ((Byte) obj).byteValue());
            } else if (obj instanceof byte[]) {
                dataMap.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof String[]) {
                dataMap.putStringArray(str, (String[]) obj);
            } else if (obj instanceof long[]) {
                dataMap.putLongArray(str, (long[]) obj);
            } else if (obj instanceof float[]) {
                dataMap.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof Asset) {
                dataMap.putAsset(str, (Asset) obj);
            } else if (obj instanceof Bundle) {
                dataMap.putDataMap(str, fromBundle((Bundle) obj));
            } else if (obj instanceof ArrayList) {
                ArrayList<String> arrayList = (ArrayList) obj;
                int iZza = zza(arrayList);
                if (iZza != 0 && iZza != 1) {
                    if (iZza == 2) {
                        dataMap.putIntegerArrayList(str, arrayList);
                    } else if (iZza != 3) {
                        if (iZza == 5) {
                            dataMap.putDataMapArrayList(str, arrayListFromBundleArrayList(arrayList));
                        }
                    }
                }
                dataMap.putStringArrayList(str, arrayList);
            }
        }
        return dataMap;
    }

    public static DataMap fromByteArray(byte[] bArr) {
        try {
            return com.google.android.gms.internal.wearable.zze.zza(new com.google.android.gms.internal.wearable.zzf(com.google.android.gms.internal.wearable.zzg.zza(bArr), new ArrayList()));
        } catch (com.google.android.gms.internal.wearable.zzs e16) {
            throw new IllegalArgumentException("Unable to convert data", e16);
        }
    }

    private static int zza(ArrayList<?> arrayList) {
        int i16 = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        while (i16 < size) {
            Object obj = arrayList.get(i16);
            i16++;
            if (obj != null) {
                if (obj instanceof Integer) {
                    return 2;
                }
                if (obj instanceof String) {
                    return 3;
                }
                if (obj instanceof DataMap) {
                    return 4;
                }
                if (obj instanceof Bundle) {
                    return 5;
                }
            }
        }
        return 1;
    }

    public void clear() {
        this.zzq.clear();
    }

    public boolean containsKey(String str) {
        return this.zzq.containsKey(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x00c9, code lost:
    
        if (r4 == r2) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x00cb, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x00cc, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.google.android.gms.wearable.DataMap
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.gms.wearable.DataMap r7 = (com.google.android.gms.wearable.DataMap) r7
            int r0 = r6.size()
            int r2 = r7.size()
            if (r0 == r2) goto L13
            return r1
        L13:
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r2 = r0.hasNext()
            r3 = 1
            if (r2 == 0) goto Lcc
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r6.get(r2)
            java.lang.Object r2 = r7.get(r2)
            boolean r5 = r4 instanceof com.google.android.gms.wearable.Asset
            if (r5 == 0) goto L6d
            boolean r5 = r2 instanceof com.google.android.gms.wearable.Asset
            if (r5 != 0) goto L39
            return r1
        L39:
            com.google.android.gms.wearable.Asset r4 = (com.google.android.gms.wearable.Asset) r4
            com.google.android.gms.wearable.Asset r2 = (com.google.android.gms.wearable.Asset) r2
            if (r4 == 0) goto L66
            if (r2 != 0) goto L42
            goto L66
        L42:
            java.lang.String r3 = r4.getDigest()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L59
            java.lang.String r3 = r4.getDigest()
            java.lang.String r2 = r2.getDigest()
            boolean r3 = r3.equals(r2)
            goto L6a
        L59:
            byte[] r3 = r4.getData()
            byte[] r2 = r2.getData()
            boolean r3 = java.util.Arrays.equals(r3, r2)
            goto L6a
        L66:
            if (r4 != r2) goto L69
            goto L6a
        L69:
            r3 = r1
        L6a:
            if (r3 != 0) goto L1b
            return r1
        L6d:
            boolean r5 = r4 instanceof java.lang.String[]
            if (r5 == 0) goto L81
            boolean r3 = r2 instanceof java.lang.String[]
            if (r3 != 0) goto L76
            return r1
        L76:
            java.lang.String[] r4 = (java.lang.String[]) r4
            java.lang.String[] r2 = (java.lang.String[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L1b
            return r1
        L81:
            boolean r5 = r4 instanceof long[]
            if (r5 == 0) goto L95
            boolean r3 = r2 instanceof long[]
            if (r3 != 0) goto L8a
            return r1
        L8a:
            long[] r4 = (long[]) r4
            long[] r2 = (long[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L1b
            return r1
        L95:
            boolean r5 = r4 instanceof float[]
            if (r5 == 0) goto La9
            boolean r3 = r2 instanceof float[]
            if (r3 != 0) goto L9e
            return r1
        L9e:
            float[] r4 = (float[]) r4
            float[] r2 = (float[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L1b
            return r1
        La9:
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto Lbd
            boolean r3 = r2 instanceof byte[]
            if (r3 != 0) goto Lb2
            return r1
        Lb2:
            byte[] r4 = (byte[]) r4
            byte[] r2 = (byte[]) r2
            boolean r2 = java.util.Arrays.equals(r4, r2)
            if (r2 != 0) goto L1b
            return r1
        Lbd:
            if (r4 == 0) goto Lc9
            if (r2 != 0) goto Lc2
            goto Lc9
        Lc2:
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L1b
            return r1
        Lc9:
            if (r4 == r2) goto Lcc
            return r1
        Lcc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.wearable.DataMap.equals(java.lang.Object):boolean");
    }

    public <T> T get(String str) {
        return (T) this.zzq.get(str);
    }

    public Asset getAsset(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (Asset) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, com.tencent.tav.asset.Asset.TAG, e16);
            return null;
        }
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public byte getByte(String str) {
        return getByte(str, (byte) 0);
    }

    public byte[] getByteArray(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (byte[]) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "byte[]", e16);
            return null;
        }
    }

    public DataMap getDataMap(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (DataMap) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, TAG, e16);
            return null;
        }
    }

    public ArrayList<DataMap> getDataMapArrayList(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (ArrayList) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "ArrayList<DataMap>", e16);
            return null;
        }
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public float[] getFloatArray(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (float[]) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "float[]", e16);
            return null;
        }
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public ArrayList<Integer> getIntegerArrayList(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (ArrayList) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "ArrayList<Integer>", e16);
            return null;
        }
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public long[] getLongArray(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (long[]) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "long[]", e16);
            return null;
        }
    }

    public String getString(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (String) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "String", e16);
            return null;
        }
    }

    public String[] getStringArray(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (String[]) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "String[]", e16);
            return null;
        }
    }

    public ArrayList<String> getStringArrayList(String str) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (ArrayList) obj;
        } catch (ClassCastException e16) {
            zza(str, obj, "ArrayList<String>", e16);
            return null;
        }
    }

    public int hashCode() {
        return this.zzq.hashCode() * 29;
    }

    public boolean isEmpty() {
        return this.zzq.isEmpty();
    }

    public Set<String> keySet() {
        return this.zzq.keySet();
    }

    public void putAll(DataMap dataMap) {
        for (String str : dataMap.keySet()) {
            this.zzq.put(str, dataMap.get(str));
        }
    }

    public void putAsset(String str, Asset asset) {
        this.zzq.put(str, asset);
    }

    public void putBoolean(String str, boolean z16) {
        this.zzq.put(str, Boolean.valueOf(z16));
    }

    public void putByte(String str, byte b16) {
        this.zzq.put(str, Byte.valueOf(b16));
    }

    public void putByteArray(String str, byte[] bArr) {
        this.zzq.put(str, bArr);
    }

    public void putDataMap(String str, DataMap dataMap) {
        this.zzq.put(str, dataMap);
    }

    public void putDataMapArrayList(String str, ArrayList<DataMap> arrayList) {
        this.zzq.put(str, arrayList);
    }

    public void putDouble(String str, double d16) {
        this.zzq.put(str, Double.valueOf(d16));
    }

    public void putFloat(String str, float f16) {
        this.zzq.put(str, Float.valueOf(f16));
    }

    public void putFloatArray(String str, float[] fArr) {
        this.zzq.put(str, fArr);
    }

    public void putInt(String str, int i16) {
        this.zzq.put(str, Integer.valueOf(i16));
    }

    public void putIntegerArrayList(String str, ArrayList<Integer> arrayList) {
        this.zzq.put(str, arrayList);
    }

    public void putLong(String str, long j16) {
        this.zzq.put(str, Long.valueOf(j16));
    }

    public void putLongArray(String str, long[] jArr) {
        this.zzq.put(str, jArr);
    }

    public void putString(String str, String str2) {
        this.zzq.put(str, str2);
    }

    public void putStringArray(String str, String[] strArr) {
        this.zzq.put(str, strArr);
    }

    public void putStringArrayList(String str, ArrayList<String> arrayList) {
        this.zzq.put(str, arrayList);
    }

    public Object remove(String str) {
        return this.zzq.remove(str);
    }

    public int size() {
        return this.zzq.size();
    }

    public Bundle toBundle() {
        Parcelable bundle;
        Bundle bundle2 = new Bundle();
        for (String str : this.zzq.keySet()) {
            Object obj = this.zzq.get(str);
            if (obj instanceof String) {
                bundle2.putString(str, (String) obj);
            } else if (obj instanceof Integer) {
                bundle2.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                bundle2.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle2.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle2.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Boolean) {
                bundle2.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle2.putByte(str, ((Byte) obj).byteValue());
            } else if (obj instanceof byte[]) {
                bundle2.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof String[]) {
                bundle2.putStringArray(str, (String[]) obj);
            } else if (obj instanceof long[]) {
                bundle2.putLongArray(str, (long[]) obj);
            } else if (obj instanceof float[]) {
                bundle2.putFloatArray(str, (float[]) obj);
            } else {
                if (obj instanceof Asset) {
                    bundle = (Asset) obj;
                } else if (obj instanceof DataMap) {
                    bundle = ((DataMap) obj).toBundle();
                } else if (obj instanceof ArrayList) {
                    ArrayList<String> arrayList = (ArrayList) obj;
                    int iZza = zza(arrayList);
                    if (iZza != 0 && iZza != 1) {
                        if (iZza == 2) {
                            bundle2.putIntegerArrayList(str, arrayList);
                        } else if (iZza != 3) {
                            if (iZza == 4) {
                                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                                int size = arrayList.size();
                                int i16 = 0;
                                while (i16 < size) {
                                    Object obj2 = arrayList.get(i16);
                                    i16++;
                                    arrayList2.add(((DataMap) obj2).toBundle());
                                }
                                bundle2.putParcelableArrayList(str, arrayList2);
                            }
                        }
                    }
                    bundle2.putStringArrayList(str, arrayList);
                }
                bundle2.putParcelable(str, bundle);
            }
        }
        return bundle2;
    }

    public byte[] toByteArray() {
        return com.google.android.gms.internal.wearable.zzt.zzb(com.google.android.gms.internal.wearable.zze.zza(this).zzfw);
    }

    public String toString() {
        return this.zzq.toString();
    }

    private static void zza(String str, Object obj, String str2, ClassCastException classCastException) {
        zza(str, obj, str2, "<null>", classCastException);
    }

    public boolean getBoolean(String str, boolean z16) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return z16;
        }
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException e16) {
            zza(str, obj, "Boolean", Boolean.valueOf(z16), e16);
            return z16;
        }
    }

    public byte getByte(String str, byte b16) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return b16;
        }
        try {
            return ((Byte) obj).byteValue();
        } catch (ClassCastException e16) {
            zza(str, obj, "Byte", Byte.valueOf(b16), e16);
            return b16;
        }
    }

    public double getDouble(String str, double d16) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return d16;
        }
        try {
            return ((Double) obj).doubleValue();
        } catch (ClassCastException e16) {
            zza(str, obj, "Double", Double.valueOf(d16), e16);
            return d16;
        }
    }

    public float getFloat(String str, float f16) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return f16;
        }
        try {
            return ((Float) obj).floatValue();
        } catch (ClassCastException e16) {
            zza(str, obj, "Float", Float.valueOf(f16), e16);
            return f16;
        }
    }

    public int getInt(String str, int i16) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return i16;
        }
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException e16) {
            zza(str, obj, DownloadSetting.TYPE_INTEGER, e16);
            return i16;
        }
    }

    public long getLong(String str, long j16) {
        Object obj = this.zzq.get(str);
        if (obj == null) {
            return j16;
        }
        try {
            return ((Long) obj).longValue();
        } catch (ClassCastException e16) {
            zza(str, obj, "long", e16);
            return j16;
        }
    }

    public String getString(String str, String str2) {
        String string = getString(str);
        return string == null ? str2 : string;
    }

    private static void zza(String str, Object obj, String str2, Object obj2, ClassCastException classCastException) {
        obj.getClass();
        Objects.toString(obj2);
    }
}
