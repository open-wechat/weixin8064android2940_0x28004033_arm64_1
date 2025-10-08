package com.tencent.mapsdk.internal;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public ByteBuffer f31922a;

    /* renamed from: b, reason: collision with root package name */
    protected String f31923b;

    /* renamed from: c, reason: collision with root package name */
    private r f31924c;

    private n(ByteBuffer byteBuffer) {
        this.f31923b = "GBK";
        this.f31922a = byteBuffer;
    }

    private ByteBuffer b() {
        return this.f31922a;
    }

    private void c(String str, int i16) {
        a(str.length() + 10);
        byte[] bArrA = i.a(str);
        if (bArrA.length > 255) {
            b((byte) 7, i16);
            this.f31922a.putInt(bArrA.length);
            this.f31922a.put(bArrA);
        } else {
            b((byte) 6, i16);
            this.f31922a.put((byte) bArrA.length);
            this.f31922a.put(bArrA);
        }
    }

    public final byte[] a() {
        byte[] bArr = new byte[this.f31922a.position()];
        System.arraycopy(this.f31922a.array(), 0, bArr, 0, this.f31922a.position());
        return bArr;
    }

    private void b(byte b16, int i16) {
        if (i16 < 15) {
            this.f31922a.put((byte) (b16 | (i16 << 4)));
        } else {
            if (i16 >= 256) {
                throw new l("tag is too large: ".concat(String.valueOf(i16)));
            }
            this.f31922a.put((byte) (b16 | 240));
            this.f31922a.put((byte) i16);
        }
    }

    private void a(int i16) {
        if (this.f31922a.remaining() < i16) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.f31922a.capacity() + i16) * 2);
            byteBufferAllocate.put(this.f31922a.array(), 0, this.f31922a.position());
            this.f31922a = byteBufferAllocate;
        }
    }

    public n(int i16) {
        this.f31923b = "GBK";
        this.f31922a = ByteBuffer.allocate(i16);
    }

    private void b(String str, int i16) {
        byte[] bArrA = i.a(str);
        a(bArrA.length + 10);
        if (bArrA.length > 255) {
            b((byte) 7, i16);
            this.f31922a.putInt(bArrA.length);
            this.f31922a.put(bArrA);
        } else {
            b((byte) 6, i16);
            this.f31922a.put((byte) bArrA.length);
            this.f31922a.put(bArrA);
        }
    }

    public n() {
        this(128);
    }

    public final void a(boolean z16, int i16) {
        a(z16 ? (byte) 1 : (byte) 0, i16);
    }

    public final void a(byte b16, int i16) {
        a(3);
        if (b16 == 0) {
            b((byte) 12, i16);
        } else {
            b((byte) 0, i16);
            this.f31922a.put(b16);
        }
    }

    private r c() {
        return this.f31924c;
    }

    public final void a(short s16, int i16) {
        a(4);
        if (s16 >= -128 && s16 <= 127) {
            a((byte) s16, i16);
        } else {
            b((byte) 1, i16);
            this.f31922a.putShort(s16);
        }
    }

    private void b(Object[] objArr, int i16) throws UnsupportedEncodingException {
        a(8);
        b((byte) 9, i16);
        a(objArr.length, 0);
        for (Object obj : objArr) {
            a(obj, 0);
        }
    }

    public final void a(int i16, int i17) {
        a(6);
        if (i16 >= -32768 && i16 <= 32767) {
            a((short) i16, i17);
        } else {
            b((byte) 2, i17);
            this.f31922a.putInt(i16);
        }
    }

    public final void a(long j16, int i16) {
        a(10);
        if (j16 >= -2147483648L && j16 <= 2147483647L) {
            a((int) j16, i16);
        } else {
            b((byte) 3, i16);
            this.f31922a.putLong(j16);
        }
    }

    public final void a(float f16, int i16) {
        a(6);
        b((byte) 4, i16);
        this.f31922a.putFloat(f16);
    }

    public final void a(double d16, int i16) {
        a(10);
        b((byte) 5, i16);
        this.f31922a.putDouble(d16);
    }

    public final void a(String str, int i16) throws UnsupportedEncodingException {
        byte[] bytes;
        try {
            bytes = str.getBytes(this.f31923b);
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        a(bytes.length + 10);
        if (bytes.length > 255) {
            b((byte) 7, i16);
            this.f31922a.putInt(bytes.length);
            this.f31922a.put(bytes);
        } else {
            b((byte) 6, i16);
            this.f31922a.put((byte) bytes.length);
            this.f31922a.put(bytes);
        }
    }

    public final <K, V> void a(Map<K, V> map, int i16) throws UnsupportedEncodingException {
        a(8);
        b((byte) 8, i16);
        a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                a(entry.getKey(), 0);
                a(entry.getValue(), 1);
            }
        }
    }

    private void a(boolean[] zArr, int i16) {
        a(8);
        b((byte) 9, i16);
        a(zArr.length, 0);
        for (boolean z16 : zArr) {
            a(z16, 0);
        }
    }

    public final void a(byte[] bArr, int i16) {
        a(bArr.length + 8);
        b((byte) 13, i16);
        b((byte) 0, 0);
        a(bArr.length, 0);
        this.f31922a.put(bArr);
    }

    private void a(short[] sArr, int i16) {
        a(8);
        b((byte) 9, i16);
        a(sArr.length, 0);
        for (short s16 : sArr) {
            a(s16, 0);
        }
    }

    private void a(int[] iArr, int i16) {
        a(8);
        b((byte) 9, i16);
        a(iArr.length, 0);
        for (int i17 : iArr) {
            a(i17, 0);
        }
    }

    private void a(long[] jArr, int i16) {
        a(8);
        b((byte) 9, i16);
        a(jArr.length, 0);
        for (long j16 : jArr) {
            a(j16, 0);
        }
    }

    private void a(float[] fArr, int i16) {
        a(8);
        b((byte) 9, i16);
        a(fArr.length, 0);
        for (float f16 : fArr) {
            a(f16, 0);
        }
    }

    private void a(double[] dArr, int i16) {
        a(8);
        b((byte) 9, i16);
        a(dArr.length, 0);
        for (double d16 : dArr) {
            a(d16, 0);
        }
    }

    private <T> void a(T[] tArr, int i16) throws UnsupportedEncodingException {
        b(tArr, i16);
    }

    public final <T> void a(Collection<T> collection, int i16) throws UnsupportedEncodingException {
        a(8);
        b((byte) 9, i16);
        a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                a(it.next(), 0);
            }
        }
    }

    public final void a(p pVar, int i16) {
        a(2);
        b((byte) 10, i16);
        pVar.writeTo(this);
        a(2);
        b((byte) 11, 0);
    }

    private void a(Byte b16, int i16) {
        a(b16.byteValue(), i16);
    }

    private void a(Boolean bool, int i16) {
        a(bool.booleanValue(), i16);
    }

    private void a(Short sh6, int i16) {
        a(sh6.shortValue(), i16);
    }

    private void a(Integer num, int i16) {
        a(num.intValue(), i16);
    }

    private void a(Long l16, int i16) {
        a(l16.longValue(), i16);
    }

    private void a(Float f16, int i16) {
        a(f16.floatValue(), i16);
    }

    private void a(Double d16, int i16) {
        a(d16.doubleValue(), i16);
    }

    public final void a(Object obj, int i16) throws UnsupportedEncodingException {
        if (obj instanceof Byte) {
            a(((Byte) obj).byteValue(), i16);
            return;
        }
        if (obj instanceof Boolean) {
            a(((Boolean) obj).booleanValue(), i16);
            return;
        }
        if (obj instanceof Short) {
            a(((Short) obj).shortValue(), i16);
            return;
        }
        if (obj instanceof Integer) {
            a(((Integer) obj).intValue(), i16);
            return;
        }
        if (obj instanceof Long) {
            a(((Long) obj).longValue(), i16);
            return;
        }
        if (obj instanceof Float) {
            a(((Float) obj).floatValue(), i16);
            return;
        }
        if (obj instanceof Double) {
            a(((Double) obj).doubleValue(), i16);
            return;
        }
        if (obj instanceof String) {
            a((String) obj, i16);
            return;
        }
        if (obj instanceof Map) {
            a((Map) obj, i16);
            return;
        }
        if (obj instanceof List) {
            a((Collection) obj, i16);
            return;
        }
        if (obj instanceof p) {
            a((p) obj, i16);
            return;
        }
        if (obj instanceof byte[]) {
            a((byte[]) obj, i16);
            return;
        }
        if (obj instanceof boolean[]) {
            a((boolean[]) obj, i16);
            return;
        }
        if (obj instanceof short[]) {
            a((short[]) obj, i16);
            return;
        }
        if (obj instanceof int[]) {
            a((int[]) obj, i16);
            return;
        }
        if (obj instanceof long[]) {
            a((long[]) obj, i16);
            return;
        }
        if (obj instanceof float[]) {
            a((float[]) obj, i16);
            return;
        }
        if (obj instanceof double[]) {
            a((double[]) obj, i16);
            return;
        }
        if (obj.getClass().isArray()) {
            b((Object[]) obj, i16);
        } else if (obj instanceof Collection) {
            a((Collection) obj, i16);
        } else {
            throw new l("write object error: unsupport type. " + obj.getClass());
        }
    }

    public final int a(String str) {
        this.f31923b = str;
        return 0;
    }

    private void a(r rVar) {
        this.f31924c = rVar;
    }
}
