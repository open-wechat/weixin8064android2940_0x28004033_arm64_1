package com.tencent.mapsdk.internal;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    protected String f31845a = "GBK";

    /* renamed from: b, reason: collision with root package name */
    private ByteBuffer f31846b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public byte f31847a;

        /* renamed from: b, reason: collision with root package name */
        public int f31848b;

        private void a() {
            this.f31847a = (byte) 0;
            this.f31848b = 0;
        }
    }

    public m() {
    }

    private void b(byte[] bArr) {
        a(bArr);
    }

    private Map<String, String> d(int i16, boolean z16) {
        HashMap map = new HashMap();
        if (b(i16)) {
            a aVar = new a();
            a(aVar);
            if (aVar.f31847a != 8) {
                throw new j("type mismatch.");
            }
            int iA = a(0, 0, true);
            if (iA < 0) {
                throw new j("size invalid: ".concat(String.valueOf(iA)));
            }
            for (int i17 = 0; i17 < iA; i17++) {
                map.put(b(0, true), b(1, true));
            }
        } else if (z16) {
            throw new j("require field not exist.");
        }
        return map;
    }

    private List e(int i16, boolean z16) {
        ArrayList arrayList = new ArrayList();
        if (b(i16)) {
            a aVar = new a();
            a(aVar);
            if (aVar.f31847a != 9) {
                throw new j("type mismatch.");
            }
            int iA = a(0, 0, true);
            if (iA < 0) {
                throw new j("size invalid: ".concat(String.valueOf(iA)));
            }
            for (int i17 = 0; i17 < iA; i17++) {
                a aVar2 = new a();
                a(aVar2);
                switch (aVar2.f31847a) {
                    case 0:
                        a(1);
                        break;
                    case 1:
                        a(2);
                        break;
                    case 2:
                        a(4);
                        break;
                    case 3:
                        a(8);
                        break;
                    case 4:
                        a(4);
                        break;
                    case 5:
                        a(8);
                        break;
                    case 6:
                        int i18 = this.f31846b.get();
                        if (i18 < 0) {
                            i18 += 256;
                        }
                        a(i18);
                        break;
                    case 7:
                        a(this.f31846b.getInt());
                        break;
                    case 8:
                    case 9:
                        break;
                    case 10:
                        try {
                            p pVar = (p) Class.forName(p.class.getName()).getConstructor(new Class[0]).newInstance(new Object[0]);
                            pVar.readFrom(this);
                            a();
                            arrayList.add(pVar);
                            break;
                        } catch (Exception e16) {
                            throw new j("type mismatch.".concat(String.valueOf(e16)));
                        }
                    case 11:
                    default:
                        throw new j("type mismatch.");
                    case 12:
                        arrayList.add(0);
                        break;
                }
            }
        } else if (z16) {
            throw new j("require field not exist.");
        }
        return arrayList;
    }

    private boolean[] f(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f31847a != 9) {
            throw new j("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new j("size invalid: ".concat(String.valueOf(iA)));
        }
        boolean[] zArr = new boolean[iA];
        for (int i17 = 0; i17 < iA; i17++) {
            zArr[i17] = a(0, true);
        }
        return zArr;
    }

    private short[] g(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f31847a != 9) {
            throw new j("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new j("size invalid: ".concat(String.valueOf(iA)));
        }
        short[] sArr = new short[iA];
        for (int i17 = 0; i17 < iA; i17++) {
            sArr[i17] = a(sArr[0], 0, true);
        }
        return sArr;
    }

    private int[] h(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f31847a != 9) {
            throw new j("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new j("size invalid: ".concat(String.valueOf(iA)));
        }
        int[] iArr = new int[iA];
        for (int i17 = 0; i17 < iA; i17++) {
            iArr[i17] = a(iArr[0], 0, true);
        }
        return iArr;
    }

    private long[] i(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f31847a != 9) {
            throw new j("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new j("size invalid: ".concat(String.valueOf(iA)));
        }
        long[] jArr = new long[iA];
        for (int i17 = 0; i17 < iA; i17++) {
            jArr[i17] = a(jArr[0], 0, true);
        }
        return jArr;
    }

    private float[] j(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f31847a != 9) {
            throw new j("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new j("size invalid: ".concat(String.valueOf(iA)));
        }
        float[] fArr = new float[iA];
        for (int i17 = 0; i17 < iA; i17++) {
            fArr[i17] = a(fArr[0], 0, true);
        }
        return fArr;
    }

    private double[] k(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f31847a != 9) {
            throw new j("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new j("size invalid: ".concat(String.valueOf(iA)));
        }
        double[] dArr = new double[iA];
        for (int i17 = 0; i17 < iA; i17++) {
            dArr[i17] = a(dArr[0], 0, true);
        }
        return dArr;
    }

    public final void a(byte[] bArr) {
        this.f31846b = ByteBuffer.wrap(bArr);
    }

    public final byte[] c(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 9) {
            int iA = a(0, 0, true);
            if (iA < 0 || iA > this.f31846b.capacity()) {
                throw new j("size invalid: ".concat(String.valueOf(iA)));
            }
            byte[] bArr = new byte[iA];
            for (int i17 = 0; i17 < iA; i17++) {
                bArr[i17] = a(bArr[0], 0, true);
            }
            return bArr;
        }
        if (b16 != 13) {
            throw new j("type mismatch.");
        }
        a aVar2 = new a();
        a(aVar2);
        if (aVar2.f31847a != 0) {
            throw new j("type mismatch, tag: " + i16 + ", type: " + ((int) aVar.f31847a) + ", " + ((int) aVar2.f31847a));
        }
        int iA2 = a(0, 0, true);
        if (iA2 >= 0 && iA2 <= this.f31846b.capacity()) {
            byte[] bArr2 = new byte[iA2];
            this.f31846b.get(bArr2);
            return bArr2;
        }
        throw new j("invalid size, tag: " + i16 + ", type: " + ((int) aVar.f31847a) + ", " + ((int) aVar2.f31847a) + ", size: " + iA2);
    }

    private static int a(a aVar, ByteBuffer byteBuffer) {
        byte b16 = byteBuffer.get();
        aVar.f31847a = (byte) (b16 & 15);
        int i16 = (b16 & 240) >> 4;
        aVar.f31848b = i16;
        if (i16 != 15) {
            return 1;
        }
        aVar.f31848b = byteBuffer.get() & 255;
        return 2;
    }

    private int b(a aVar) {
        return a(aVar, this.f31846b.duplicate());
    }

    private m(ByteBuffer byteBuffer) {
        this.f31846b = byteBuffer;
    }

    private boolean b(int i16) {
        a aVar;
        int i17;
        try {
            aVar = new a();
            while (true) {
                int iA = a(aVar, this.f31846b.duplicate());
                i17 = aVar.f31848b;
                if (i16 <= i17 || aVar.f31847a == 11) {
                    break;
                }
                a(iA);
                a(aVar.f31847a);
            }
        } catch (j | BufferUnderflowException unused) {
        }
        return aVar.f31847a != 11 && i16 == i17;
    }

    public m(byte[] bArr) {
        this.f31846b = ByteBuffer.wrap(bArr);
    }

    private void a(a aVar) {
        a(aVar, this.f31846b);
    }

    private void a(int i16) {
        ByteBuffer byteBuffer = this.f31846b;
        byteBuffer.position(byteBuffer.position() + i16);
    }

    private void a() {
        a aVar = new a();
        do {
            a(aVar);
            a(aVar.f31847a);
        } while (aVar.f31847a != 11);
    }

    public m(byte[] bArr, byte b16) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f31846b = byteBufferWrap;
        byteBufferWrap.position(4);
    }

    private void b() {
        a aVar = new a();
        a(aVar);
        a(aVar.f31847a);
    }

    private void a(byte b16) {
        int i16 = 0;
        switch (b16) {
            case 0:
                a(1);
                return;
            case 1:
                a(2);
                return;
            case 2:
                a(4);
                return;
            case 3:
                a(8);
                return;
            case 4:
                a(4);
                return;
            case 5:
                a(8);
                return;
            case 6:
                int i17 = this.f31846b.get();
                if (i17 < 0) {
                    i17 += 256;
                }
                a(i17);
                return;
            case 7:
                a(this.f31846b.getInt());
                return;
            case 8:
                int iA = a(0, 0, true);
                while (i16 < iA * 2) {
                    b();
                    i16++;
                }
                return;
            case 9:
                int iA2 = a(0, 0, true);
                while (i16 < iA2) {
                    b();
                    i16++;
                }
                return;
            case 10:
                a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                a aVar = new a();
                a(aVar);
                if (aVar.f31847a == 0) {
                    a(a(0, 0, true));
                    return;
                }
                throw new j("skipField with invalid type, type value: " + ((int) b16) + ", " + ((int) aVar.f31847a));
            default:
                throw new j("invalid type.");
        }
    }

    private String b(String str, int i16, boolean z16) {
        String str2;
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return str;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 6) {
            int i17 = this.f31846b.get();
            if (i17 < 0) {
                i17 += 256;
            }
            byte[] bArr = new byte[i17];
            this.f31846b.get(bArr);
            try {
                str2 = new String(bArr, this.f31845a);
            } catch (UnsupportedEncodingException unused) {
                str2 = new String(bArr);
            }
        } else if (b16 == 7) {
            int i18 = this.f31846b.getInt();
            if (i18 <= 104857600 && i18 >= 0 && i18 <= this.f31846b.capacity()) {
                byte[] bArr2 = new byte[i18];
                this.f31846b.get(bArr2);
                try {
                    str2 = new String(bArr2, this.f31845a);
                } catch (UnsupportedEncodingException unused2) {
                    str2 = new String(bArr2);
                }
            } else {
                throw new j("String too long: ".concat(String.valueOf(i18)));
            }
        } else {
            throw new j("type mismatch.");
        }
        return str2;
    }

    private ByteBuffer c() {
        return this.f31846b;
    }

    public final String b(int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 6) {
            int i17 = this.f31846b.get();
            if (i17 < 0) {
                i17 += 256;
            }
            byte[] bArr = new byte[i17];
            this.f31846b.get(bArr);
            try {
                return new String(bArr, this.f31845a);
            } catch (UnsupportedEncodingException unused) {
                return new String(bArr);
            }
        }
        if (b16 == 7) {
            int i18 = this.f31846b.getInt();
            if (i18 <= 104857600 && i18 >= 0 && i18 <= this.f31846b.capacity()) {
                byte[] bArr2 = new byte[i18];
                this.f31846b.get(bArr2);
                try {
                    return new String(bArr2, this.f31845a);
                } catch (UnsupportedEncodingException unused2) {
                    return new String(bArr2);
                }
            }
            throw new j("String too long: ".concat(String.valueOf(i18)));
        }
        throw new j("type mismatch.");
    }

    public final boolean a(int i16, boolean z16) {
        return a((byte) 0, i16, z16) != 0;
    }

    public final byte a(byte b16, int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return b16;
        }
        a aVar = new a();
        a(aVar);
        byte b17 = aVar.f31847a;
        if (b17 == 0) {
            return this.f31846b.get();
        }
        if (b17 == 12) {
            return (byte) 0;
        }
        throw new j("type mismatch.");
    }

    public final short a(short s16, int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return s16;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 0) {
            return this.f31846b.get();
        }
        if (b16 == 1) {
            return this.f31846b.getShort();
        }
        if (b16 == 12) {
            return (short) 0;
        }
        throw new j("type mismatch.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T[] b(T t16, int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f31847a == 9) {
            int iA = a(0, 0, true);
            if (iA >= 0) {
                T[] tArr = (T[]) ((Object[]) Array.newInstance(t16.getClass(), iA));
                for (int i17 = 0; i17 < iA; i17++) {
                    tArr[i17] = a((m) t16, 0, true);
                }
                return tArr;
            }
            throw new j("size invalid: ".concat(String.valueOf(iA)));
        }
        throw new j("type mismatch.");
    }

    public final int a(int i16, int i17, boolean z16) {
        if (!b(i17)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return i16;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 0) {
            return this.f31846b.get();
        }
        if (b16 == 1) {
            return this.f31846b.getShort();
        }
        if (b16 == 2) {
            return this.f31846b.getInt();
        }
        if (b16 == 12) {
            return 0;
        }
        throw new j("type mismatch.");
    }

    public final long a(long j16, int i16, boolean z16) {
        int i17;
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return j16;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 0) {
            i17 = this.f31846b.get();
        } else if (b16 == 1) {
            i17 = this.f31846b.getShort();
        } else {
            if (b16 != 2) {
                if (b16 == 3) {
                    return this.f31846b.getLong();
                }
                if (b16 == 12) {
                    return 0L;
                }
                throw new j("type mismatch.");
            }
            i17 = this.f31846b.getInt();
        }
        return i17;
    }

    public final float a(float f16, int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return f16;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 4) {
            return this.f31846b.getFloat();
        }
        if (b16 == 12) {
            return 0.0f;
        }
        throw new j("type mismatch.");
    }

    public final double a(double d16, int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return d16;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 4) {
            return this.f31846b.getFloat();
        }
        if (b16 == 5) {
            return this.f31846b.getDouble();
        }
        if (b16 == 12) {
            return 0.0d;
        }
        throw new j("type mismatch.");
    }

    private String a(String str, int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return str;
        }
        a aVar = new a();
        a(aVar);
        byte b16 = aVar.f31847a;
        if (b16 == 6) {
            int i17 = this.f31846b.get();
            if (i17 < 0) {
                i17 += 256;
            }
            byte[] bArr = new byte[i17];
            this.f31846b.get(bArr);
            return i.a(bArr);
        }
        if (b16 == 7) {
            int i18 = this.f31846b.getInt();
            if (i18 <= 104857600 && i18 >= 0 && i18 <= this.f31846b.capacity()) {
                byte[] bArr2 = new byte[i18];
                this.f31846b.get(bArr2);
                return i.a(bArr2);
            }
            throw new j("String too long: ".concat(String.valueOf(i18)));
        }
        throw new j("type mismatch.");
    }

    private String[] a(String[] strArr, int i16, boolean z16) {
        return (String[]) a((Object[]) strArr, i16, z16);
    }

    public final <K, V> HashMap<K, V> a(Map<K, V> map, int i16, boolean z16) {
        return (HashMap) a(new HashMap(), map, i16, z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> Map<K, V> a(Map<K, V> map, Map<K, V> map2, int i16, boolean z16) {
        if (map2 != null && !map2.isEmpty()) {
            Map.Entry<K, V> next = map2.entrySet().iterator().next();
            K key = next.getKey();
            V value = next.getValue();
            if (b(i16)) {
                a aVar = new a();
                a(aVar);
                if (aVar.f31847a == 8) {
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new j("size invalid: ".concat(String.valueOf(iA)));
                    }
                    for (int i17 = 0; i17 < iA; i17++) {
                        map.put(a((m) key, 0, true), a((m) value, 1, true));
                    }
                } else {
                    throw new j("type mismatch.");
                }
            } else if (z16) {
                throw new j("require field not exist.");
            }
            return map;
        }
        return new HashMap();
    }

    private <T> T[] a(T[] tArr, int i16, boolean z16) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) b((m) tArr[0], i16, z16);
        }
        throw new j("unable to get type of key and value.");
    }

    private <T> List<T> a(List<T> list, int i16, boolean z16) {
        if (list != null && !list.isEmpty()) {
            Object[] objArrB = b((m) list.get(0), i16, z16);
            if (objArrB == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : objArrB) {
                arrayList.add(obj);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final p a(p pVar) {
        if (b(0)) {
            try {
                p pVarNewInit = pVar.newInit();
                a aVar = new a();
                a(aVar);
                if (aVar.f31847a == 10) {
                    pVarNewInit.readFrom(this);
                    a();
                    return pVarNewInit;
                }
                throw new j("type mismatch.");
            } catch (Exception e16) {
                throw new j(e16.getMessage());
            }
        }
        throw new j("require field not exist.");
    }

    public final p a(p pVar, int i16, boolean z16) {
        if (!b(i16)) {
            if (z16) {
                throw new j("require field not exist.");
            }
            return null;
        }
        try {
            p pVar2 = (p) pVar.getClass().newInstance();
            a aVar = new a();
            a(aVar);
            if (aVar.f31847a == 10) {
                pVar2.readFrom(this);
                a();
                return pVar2;
            }
            throw new j("type mismatch.");
        } catch (Exception e16) {
            throw new j(e16.getMessage());
        }
    }

    private p[] a(p[] pVarArr, int i16, boolean z16) {
        return (p[]) a((Object[]) pVarArr, i16, z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Object a(T t16, int i16, boolean z16) {
        if (t16 instanceof Byte) {
            return Byte.valueOf(a((byte) 0, i16, z16));
        }
        if (t16 instanceof Boolean) {
            return Boolean.valueOf(a(i16, z16));
        }
        if (t16 instanceof Short) {
            return Short.valueOf(a((short) 0, i16, z16));
        }
        if (t16 instanceof Integer) {
            return Integer.valueOf(a(0, i16, z16));
        }
        if (t16 instanceof Long) {
            return Long.valueOf(a(0L, i16, z16));
        }
        if (t16 instanceof Float) {
            return Float.valueOf(a(0.0f, i16, z16));
        }
        if (t16 instanceof Double) {
            return Double.valueOf(a(0.0d, i16, z16));
        }
        if (t16 instanceof String) {
            return b(i16, z16);
        }
        if (t16 instanceof Map) {
            return a((Map) t16, i16, z16);
        }
        if (t16 instanceof List) {
            return a((List) t16, i16, z16);
        }
        if (t16 instanceof p) {
            return a((p) t16, i16, z16);
        }
        if (t16.getClass().isArray()) {
            if (!(t16 instanceof byte[]) && !(t16 instanceof Byte[])) {
                if (t16 instanceof boolean[]) {
                    return f(i16, z16);
                }
                if (t16 instanceof short[]) {
                    return g(i16, z16);
                }
                if (t16 instanceof int[]) {
                    return h(i16, z16);
                }
                if (t16 instanceof long[]) {
                    return i(i16, z16);
                }
                if (t16 instanceof float[]) {
                    return j(i16, z16);
                }
                if (t16 instanceof double[]) {
                    return k(i16, z16);
                }
                return a((Object[]) t16, i16, z16);
            }
            return c(i16, z16);
        }
        throw new j("read object error: unsupport type.");
    }

    public final int a(String str) {
        this.f31845a = str;
        return 0;
    }
}
