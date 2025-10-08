package com.qq.taf.jce;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class JceOutputStream {

    /* renamed from: bs */
    private ByteBuffer f27435bs;
    protected String sServerEncoding;

    public JceOutputStream(ByteBuffer byteBuffer) {
        this.sServerEncoding = "GBK";
        this.f27435bs = byteBuffer;
    }

    public static void main(String[] strArr) {
        JceOutputStream jceOutputStream = new JceOutputStream();
        jceOutputStream.write(1311768467283714885L, 0);
        System.out.println(HexUtil.bytes2HexStr(jceOutputStream.getByteBuffer().array()));
        System.out.println(Arrays.toString(jceOutputStream.toByteArray()));
    }

    private void writeArray(Object[] objArr, int i16) throws UnsupportedEncodingException {
        reserve(8);
        writeHead((byte) 9, i16);
        write(objArr.length, 0);
        for (Object obj : objArr) {
            write(obj, 0);
        }
    }

    public ByteBuffer getByteBuffer() {
        return this.f27435bs;
    }

    public void reserve(int i16) {
        if (this.f27435bs.remaining() < i16) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.f27435bs.capacity() + i16) * 2);
            byteBufferAllocate.put(this.f27435bs.array(), 0, this.f27435bs.position());
            this.f27435bs = byteBufferAllocate;
        }
    }

    public int setServerEncoding(String str) {
        this.sServerEncoding = str;
        return 0;
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[this.f27435bs.position()];
        System.arraycopy(this.f27435bs.array(), 0, bArr, 0, this.f27435bs.position());
        return bArr;
    }

    public void write(boolean z16, int i16) {
        write(z16 ? (byte) 1 : (byte) 0, i16);
    }

    public void writeByteString(String str, int i16) {
        reserve(str.length() + 10);
        byte[] bArrHexStr2Bytes = HexUtil.hexStr2Bytes(str);
        if (bArrHexStr2Bytes.length > 255) {
            writeHead((byte) 7, i16);
            this.f27435bs.putInt(bArrHexStr2Bytes.length);
            this.f27435bs.put(bArrHexStr2Bytes);
        } else {
            writeHead((byte) 6, i16);
            this.f27435bs.put((byte) bArrHexStr2Bytes.length);
            this.f27435bs.put(bArrHexStr2Bytes);
        }
    }

    public void writeHead(byte b16, int i16) {
        if (i16 < 15) {
            this.f27435bs.put((byte) (b16 | (i16 << 4)));
        } else {
            if (i16 >= 256) {
                throw new JceEncodeException("tag is too large: " + i16);
            }
            this.f27435bs.put((byte) (b16 | 240));
            this.f27435bs.put((byte) i16);
        }
    }

    public void writeStringByte(String str, int i16) {
        byte[] bArrHexStr2Bytes = HexUtil.hexStr2Bytes(str);
        reserve(bArrHexStr2Bytes.length + 10);
        if (bArrHexStr2Bytes.length > 255) {
            writeHead((byte) 7, i16);
            this.f27435bs.putInt(bArrHexStr2Bytes.length);
            this.f27435bs.put(bArrHexStr2Bytes);
        } else {
            writeHead((byte) 6, i16);
            this.f27435bs.put((byte) bArrHexStr2Bytes.length);
            this.f27435bs.put(bArrHexStr2Bytes);
        }
    }

    public void write(byte b16, int i16) {
        reserve(3);
        if (b16 == 0) {
            writeHead((byte) 12, i16);
        } else {
            writeHead((byte) 0, i16);
            this.f27435bs.put(b16);
        }
    }

    public JceOutputStream(int i16) {
        this.sServerEncoding = "GBK";
        this.f27435bs = ByteBuffer.allocate(i16);
    }

    public void write(short s16, int i16) {
        reserve(4);
        if (s16 >= -128 && s16 <= 127) {
            write((byte) s16, i16);
        } else {
            writeHead((byte) 1, i16);
            this.f27435bs.putShort(s16);
        }
    }

    public JceOutputStream() {
        this(128);
    }

    public void write(int i16, int i17) {
        reserve(6);
        if (i16 >= -32768 && i16 <= 32767) {
            write((short) i16, i17);
        } else {
            writeHead((byte) 2, i17);
            this.f27435bs.putInt(i16);
        }
    }

    public void write(long j16, int i16) {
        reserve(10);
        if (j16 >= -2147483648L && j16 <= 2147483647L) {
            write((int) j16, i16);
        } else {
            writeHead((byte) 3, i16);
            this.f27435bs.putLong(j16);
        }
    }

    public void write(float f16, int i16) {
        reserve(6);
        writeHead((byte) 4, i16);
        this.f27435bs.putFloat(f16);
    }

    public void write(double d16, int i16) {
        reserve(10);
        writeHead((byte) 5, i16);
        this.f27435bs.putDouble(d16);
    }

    public void write(String str, int i16) throws UnsupportedEncodingException {
        byte[] bytes;
        try {
            bytes = str.getBytes(this.sServerEncoding);
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        reserve(bytes.length + 10);
        if (bytes.length > 255) {
            writeHead((byte) 7, i16);
            this.f27435bs.putInt(bytes.length);
            this.f27435bs.put(bytes);
        } else {
            writeHead((byte) 6, i16);
            this.f27435bs.put((byte) bytes.length);
            this.f27435bs.put(bytes);
        }
    }

    public <K, V> void write(Map<K, V> map, int i16) throws UnsupportedEncodingException {
        reserve(8);
        writeHead((byte) 8, i16);
        write(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                write(entry.getKey(), 0);
                write(entry.getValue(), 1);
            }
        }
    }

    public void write(boolean[] zArr, int i16) {
        reserve(8);
        writeHead((byte) 9, i16);
        write(zArr.length, 0);
        for (boolean z16 : zArr) {
            write(z16, 0);
        }
    }

    public void write(byte[] bArr, int i16) {
        reserve(bArr.length + 8);
        writeHead((byte) 13, i16);
        writeHead((byte) 0, 0);
        write(bArr.length, 0);
        this.f27435bs.put(bArr);
    }

    public void write(short[] sArr, int i16) {
        reserve(8);
        writeHead((byte) 9, i16);
        write(sArr.length, 0);
        for (short s16 : sArr) {
            write(s16, 0);
        }
    }

    public void write(int[] iArr, int i16) {
        reserve(8);
        writeHead((byte) 9, i16);
        write(iArr.length, 0);
        for (int i17 : iArr) {
            write(i17, 0);
        }
    }

    public void write(long[] jArr, int i16) {
        reserve(8);
        writeHead((byte) 9, i16);
        write(jArr.length, 0);
        for (long j16 : jArr) {
            write(j16, 0);
        }
    }

    public void write(float[] fArr, int i16) {
        reserve(8);
        writeHead((byte) 9, i16);
        write(fArr.length, 0);
        for (float f16 : fArr) {
            write(f16, 0);
        }
    }

    public void write(double[] dArr, int i16) {
        reserve(8);
        writeHead((byte) 9, i16);
        write(dArr.length, 0);
        for (double d16 : dArr) {
            write(d16, 0);
        }
    }

    public <T> void write(T[] tArr, int i16) throws UnsupportedEncodingException {
        writeArray(tArr, i16);
    }

    public <T> void write(Collection<T> collection, int i16) throws UnsupportedEncodingException {
        reserve(8);
        writeHead((byte) 9, i16);
        write(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                write(it.next(), 0);
            }
        }
    }

    public void write(JceStruct jceStruct, int i16) {
        reserve(2);
        writeHead((byte) 10, i16);
        jceStruct.writeTo(this);
        reserve(2);
        writeHead((byte) 11, 0);
    }

    public void write(Byte b16, int i16) {
        write(b16.byteValue(), i16);
    }

    public void write(Boolean bool, int i16) {
        write(bool.booleanValue(), i16);
    }

    public void write(Short sh6, int i16) {
        write(sh6.shortValue(), i16);
    }

    public void write(Integer num, int i16) {
        write(num.intValue(), i16);
    }

    public void write(Long l16, int i16) {
        write(l16.longValue(), i16);
    }

    public void write(Float f16, int i16) {
        write(f16.floatValue(), i16);
    }

    public void write(Double d16, int i16) {
        write(d16.doubleValue(), i16);
    }

    public void write(Object obj, int i16) throws UnsupportedEncodingException {
        if (obj instanceof Byte) {
            write(((Byte) obj).byteValue(), i16);
            return;
        }
        if (obj instanceof Boolean) {
            write(((Boolean) obj).booleanValue(), i16);
            return;
        }
        if (obj instanceof Short) {
            write(((Short) obj).shortValue(), i16);
            return;
        }
        if (obj instanceof Integer) {
            write(((Integer) obj).intValue(), i16);
            return;
        }
        if (obj instanceof Long) {
            write(((Long) obj).longValue(), i16);
            return;
        }
        if (obj instanceof Float) {
            write(((Float) obj).floatValue(), i16);
            return;
        }
        if (obj instanceof Double) {
            write(((Double) obj).doubleValue(), i16);
            return;
        }
        if (obj instanceof String) {
            write((String) obj, i16);
            return;
        }
        if (obj instanceof Map) {
            write((Map) obj, i16);
            return;
        }
        if (obj instanceof List) {
            write((Collection) obj, i16);
            return;
        }
        if (obj instanceof JceStruct) {
            write((JceStruct) obj, i16);
            return;
        }
        if (obj instanceof byte[]) {
            write((byte[]) obj, i16);
            return;
        }
        if (obj instanceof boolean[]) {
            write((boolean[]) obj, i16);
            return;
        }
        if (obj instanceof short[]) {
            write((short[]) obj, i16);
            return;
        }
        if (obj instanceof int[]) {
            write((int[]) obj, i16);
            return;
        }
        if (obj instanceof long[]) {
            write((long[]) obj, i16);
            return;
        }
        if (obj instanceof float[]) {
            write((float[]) obj, i16);
            return;
        }
        if (obj instanceof double[]) {
            write((double[]) obj, i16);
            return;
        }
        if (obj.getClass().isArray()) {
            writeArray((Object[]) obj, i16);
        } else if (obj instanceof Collection) {
            write((Collection) obj, i16);
        } else {
            throw new JceEncodeException("write object error: unsupport type. " + obj.getClass());
        }
    }
}
