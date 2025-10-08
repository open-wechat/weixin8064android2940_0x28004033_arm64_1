package t5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Map f361499a = new HashMap();

    public l a(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Map map2 = this.f361499a;
            if (value == null) {
                ((HashMap) map2).put(str, null);
            } else {
                Class<?> cls = value.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    ((HashMap) map2).put(str, value);
                } else {
                    int i16 = 0;
                    if (cls == boolean[].class) {
                        boolean[] zArr = (boolean[]) value;
                        m mVar = m.f361500b;
                        Boolean[] boolArr = new Boolean[zArr.length];
                        while (i16 < zArr.length) {
                            boolArr[i16] = Boolean.valueOf(zArr[i16]);
                            i16++;
                        }
                        ((HashMap) map2).put(str, boolArr);
                    } else if (cls == byte[].class) {
                        byte[] bArr = (byte[]) value;
                        m mVar2 = m.f361500b;
                        Byte[] bArr2 = new Byte[bArr.length];
                        while (i16 < bArr.length) {
                            bArr2[i16] = Byte.valueOf(bArr[i16]);
                            i16++;
                        }
                        ((HashMap) map2).put(str, bArr2);
                    } else if (cls == int[].class) {
                        int[] iArr = (int[]) value;
                        m mVar3 = m.f361500b;
                        Integer[] numArr = new Integer[iArr.length];
                        while (i16 < iArr.length) {
                            numArr[i16] = Integer.valueOf(iArr[i16]);
                            i16++;
                        }
                        ((HashMap) map2).put(str, numArr);
                    } else if (cls == long[].class) {
                        long[] jArr = (long[]) value;
                        m mVar4 = m.f361500b;
                        Long[] lArr = new Long[jArr.length];
                        while (i16 < jArr.length) {
                            lArr[i16] = Long.valueOf(jArr[i16]);
                            i16++;
                        }
                        ((HashMap) map2).put(str, lArr);
                    } else if (cls == float[].class) {
                        float[] fArr = (float[]) value;
                        m mVar5 = m.f361500b;
                        Float[] fArr2 = new Float[fArr.length];
                        while (i16 < fArr.length) {
                            fArr2[i16] = Float.valueOf(fArr[i16]);
                            i16++;
                        }
                        ((HashMap) map2).put(str, fArr2);
                    } else {
                        if (cls != double[].class) {
                            throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
                        }
                        double[] dArr = (double[]) value;
                        m mVar6 = m.f361500b;
                        Double[] dArr2 = new Double[dArr.length];
                        while (i16 < dArr.length) {
                            dArr2[i16] = Double.valueOf(dArr[i16]);
                            i16++;
                        }
                        ((HashMap) map2).put(str, dArr2);
                    }
                }
            }
        }
        return this;
    }
}
