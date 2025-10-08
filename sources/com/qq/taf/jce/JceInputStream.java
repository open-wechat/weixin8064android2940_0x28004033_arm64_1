package com.qq.taf.jce;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class JceInputStream {

    /* renamed from: bs */
    private ByteBuffer f27434bs;
    protected String sServerEncoding = "GBK";

    public static class HeadData {
        public int tag;
        public byte type;

        public void clear() {
            this.type = (byte) 0;
            this.tag = 0;
        }
    }

    public JceInputStream() {
    }

    public static void main(String[] strArr) {
    }

    private int peakHead(HeadData headData) {
        return readHead(headData, this.f27434bs.duplicate());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T[] readArrayImpl(T t16, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        if (headData.type != 9) {
            throw new JceDecodeException("type mismatch.");
        }
        int i17 = read(0, 0, true);
        if (i17 < 0) {
            throw new JceDecodeException("size invalid: " + i17);
        }
        T[] tArr = (T[]) ((Object[]) Array.newInstance(t16.getClass(), i17));
        for (int i18 = 0; i18 < i17; i18++) {
            tArr[i18] = read((JceInputStream) t16, 0, true);
        }
        return tArr;
    }

    public static int readHead(HeadData headData, ByteBuffer byteBuffer) {
        byte b16 = byteBuffer.get();
        headData.type = (byte) (b16 & 15);
        int i16 = (b16 & 240) >> 4;
        headData.tag = i16;
        if (i16 != 15) {
            return 1;
        }
        headData.tag = byteBuffer.get() & 255;
        return 2;
    }

    private void skip(int i16) {
        ByteBuffer byteBuffer = this.f27434bs;
        byteBuffer.position(byteBuffer.position() + i16);
    }

    private void skipField() {
        HeadData headData = new HeadData();
        readHead(headData);
        skipField(headData.type);
    }

    public JceStruct directRead(JceStruct jceStruct, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        try {
            JceStruct jceStructNewInit = jceStruct.newInit();
            HeadData headData = new HeadData();
            readHead(headData);
            if (headData.type != 10) {
                throw new JceDecodeException("type mismatch.");
            }
            jceStructNewInit.readFrom(this);
            skipToStructEnd();
            return jceStructNewInit;
        } catch (Exception e16) {
            throw new JceDecodeException(e16.getMessage());
        }
    }

    public ByteBuffer getBs() {
        return this.f27434bs;
    }

    public boolean read(boolean z16, int i16, boolean z17) {
        return read((byte) 0, i16, z17) != 0;
    }

    public <T> T[] readArray(T[] tArr, int i16, boolean z16) {
        if (tArr == null || tArr.length == 0) {
            throw new JceDecodeException("unable to get type of key and value.");
        }
        return (T[]) readArrayImpl(tArr[0], i16, z16);
    }

    public String readByteString(String str, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return str;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 6) {
            int i17 = this.f27434bs.get();
            if (i17 < 0) {
                i17 += 256;
            }
            byte[] bArr = new byte[i17];
            this.f27434bs.get(bArr);
            return HexUtil.bytes2HexStr(bArr);
        }
        if (b16 != 7) {
            throw new JceDecodeException("type mismatch.");
        }
        int i18 = this.f27434bs.getInt();
        if (i18 > 104857600 || i18 < 0) {
            throw new JceDecodeException("String too long: " + i18);
        }
        byte[] bArr2 = new byte[i18];
        this.f27434bs.get(bArr2);
        return HexUtil.bytes2HexStr(bArr2);
    }

    public List readList(int i16, boolean z16) {
        ArrayList arrayList = new ArrayList();
        if (skipToTag(i16)) {
            HeadData headData = new HeadData();
            readHead(headData);
            if (headData.type != 9) {
                throw new JceDecodeException("type mismatch.");
            }
            int i17 = read(0, 0, true);
            if (i17 < 0) {
                throw new JceDecodeException("size invalid: " + i17);
            }
            for (int i18 = 0; i18 < i17; i18++) {
                HeadData headData2 = new HeadData();
                readHead(headData2);
                switch (headData2.type) {
                    case 0:
                        skip(1);
                        break;
                    case 1:
                        skip(2);
                        break;
                    case 2:
                        skip(4);
                        break;
                    case 3:
                        skip(8);
                        break;
                    case 4:
                        skip(4);
                        break;
                    case 5:
                        skip(8);
                        break;
                    case 6:
                        int i19 = this.f27434bs.get();
                        if (i19 < 0) {
                            i19 += 256;
                        }
                        skip(i19);
                        break;
                    case 7:
                        skip(this.f27434bs.getInt());
                        break;
                    case 8:
                    case 9:
                        break;
                    case 10:
                        try {
                            JceStruct jceStruct = (JceStruct) Class.forName(JceStruct.class.getName()).getConstructor(new Class[0]).newInstance(new Object[0]);
                            jceStruct.readFrom(this);
                            skipToStructEnd();
                            arrayList.add(jceStruct);
                            break;
                        } catch (Exception e16) {
                            throw new JceDecodeException("type mismatch." + e16);
                        }
                    case 11:
                    default:
                        throw new JceDecodeException("type mismatch.");
                    case 12:
                        arrayList.add(new Integer(0));
                        break;
                }
            }
        } else if (z16) {
            throw new JceDecodeException("require field not exist.");
        }
        return arrayList;
    }

    public <K, V> HashMap<K, V> readMap(Map<K, V> map, int i16, boolean z16) {
        return (HashMap) readMap(new HashMap(), map, i16, z16);
    }

    public String readString(int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 6) {
            int i17 = this.f27434bs.get();
            if (i17 < 0) {
                i17 += 256;
            }
            byte[] bArr = new byte[i17];
            this.f27434bs.get(bArr);
            try {
                return new String(bArr, this.sServerEncoding);
            } catch (UnsupportedEncodingException unused) {
                return new String(bArr);
            }
        }
        if (b16 != 7) {
            throw new JceDecodeException("type mismatch.");
        }
        int i18 = this.f27434bs.getInt();
        if (i18 > 104857600 || i18 < 0) {
            throw new JceDecodeException("String too long: " + i18);
        }
        byte[] bArr2 = new byte[i18];
        this.f27434bs.get(bArr2);
        try {
            return new String(bArr2, this.sServerEncoding);
        } catch (UnsupportedEncodingException unused2) {
            return new String(bArr2);
        }
    }

    public Map<String, String> readStringMap(int i16, boolean z16) {
        HashMap map = new HashMap();
        if (skipToTag(i16)) {
            HeadData headData = new HeadData();
            readHead(headData);
            if (headData.type != 8) {
                throw new JceDecodeException("type mismatch.");
            }
            int i17 = read(0, 0, true);
            if (i17 < 0) {
                throw new JceDecodeException("size invalid: " + i17);
            }
            for (int i18 = 0; i18 < i17; i18++) {
                map.put(readString(0, true), readString(1, true));
            }
        } else if (z16) {
            throw new JceDecodeException("require field not exist.");
        }
        return map;
    }

    public int setServerEncoding(String str) {
        this.sServerEncoding = str;
        return 0;
    }

    public void skipToStructEnd() {
        HeadData headData = new HeadData();
        do {
            readHead(headData);
            skipField(headData.type);
        } while (headData.type != 11);
    }

    public boolean skipToTag(int i16) {
        int i17;
        try {
            HeadData headData = new HeadData();
            while (true) {
                int iPeakHead = peakHead(headData);
                i17 = headData.tag;
                if (i16 <= i17 || headData.type == 11) {
                    break;
                }
                skip(iPeakHead);
                skipField(headData.type);
            }
        } catch (JceDecodeException | BufferUnderflowException unused) {
        }
        return i16 == i17;
    }

    public void warp(byte[] bArr) {
        wrap(bArr);
    }

    public void wrap(byte[] bArr) {
        this.f27434bs = ByteBuffer.wrap(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> Map<K, V> readMap(Map<K, V> map, Map<K, V> map2, int i16, boolean z16) {
        if (map2 == null || map2.isEmpty()) {
            return new HashMap();
        }
        Map.Entry<K, V> next = map2.entrySet().iterator().next();
        K key = next.getKey();
        V value = next.getValue();
        if (skipToTag(i16)) {
            HeadData headData = new HeadData();
            readHead(headData);
            if (headData.type != 8) {
                throw new JceDecodeException("type mismatch.");
            }
            int i17 = read(0, 0, true);
            if (i17 < 0) {
                throw new JceDecodeException("size invalid: " + i17);
            }
            for (int i18 = 0; i18 < i17; i18++) {
                map.put(read((JceInputStream) key, 0, true), read((JceInputStream) value, 1, true));
            }
        } else if (z16) {
            throw new JceDecodeException("require field not exist.");
        }
        return map;
    }

    public byte read(byte b16, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return b16;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b17 = headData.type;
        if (b17 == 0) {
            return this.f27434bs.get();
        }
        if (b17 == 12) {
            return (byte) 0;
        }
        throw new JceDecodeException("type mismatch.");
    }

    public JceInputStream(ByteBuffer byteBuffer) {
        this.f27434bs = byteBuffer;
    }

    private void skipField(byte b16) {
        int i16 = 0;
        switch (b16) {
            case 0:
                skip(1);
                return;
            case 1:
                skip(2);
                return;
            case 2:
                skip(4);
                return;
            case 3:
                skip(8);
                return;
            case 4:
                skip(4);
                return;
            case 5:
                skip(8);
                return;
            case 6:
                int i17 = this.f27434bs.get();
                if (i17 < 0) {
                    i17 += 256;
                }
                skip(i17);
                return;
            case 7:
                skip(this.f27434bs.getInt());
                return;
            case 8:
                int i18 = read(0, 0, true);
                while (i16 < i18 * 2) {
                    skipField();
                    i16++;
                }
                return;
            case 9:
                int i19 = read(0, 0, true);
                while (i16 < i19) {
                    skipField();
                    i16++;
                }
                return;
            case 10:
                skipToStructEnd();
                return;
            case 11:
            case 12:
                return;
            case 13:
                HeadData headData = new HeadData();
                readHead(headData);
                if (headData.type == 0) {
                    skip(read(0, 0, true));
                    return;
                }
                throw new JceDecodeException("skipField with invalid type, type value: " + ((int) b16) + ", " + ((int) headData.type));
            default:
                throw new JceDecodeException("invalid type.");
        }
    }

    public <T> List<T> readArray(List<T> list, int i16, boolean z16) {
        if (list != null && !list.isEmpty()) {
            Object[] arrayImpl = readArrayImpl(list.get(0), i16, z16);
            if (arrayImpl == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayImpl) {
                arrayList.add(obj);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public void readHead(HeadData headData) {
        readHead(headData, this.f27434bs);
    }

    public JceInputStream(byte[] bArr) {
        this.f27434bs = ByteBuffer.wrap(bArr);
    }

    public JceInputStream(byte[] bArr, int i16) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f27434bs = byteBufferWrap;
        byteBufferWrap.position(i16);
    }

    public short read(short s16, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return s16;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 0) {
            return this.f27434bs.get();
        }
        if (b16 == 1) {
            return this.f27434bs.getShort();
        }
        if (b16 == 12) {
            return (short) 0;
        }
        throw new JceDecodeException("type mismatch.");
    }

    public int read(int i16, int i17, boolean z16) {
        if (!skipToTag(i17)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return i16;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 0) {
            return this.f27434bs.get();
        }
        if (b16 == 1) {
            return this.f27434bs.getShort();
        }
        if (b16 == 2) {
            return this.f27434bs.getInt();
        }
        if (b16 == 12) {
            return 0;
        }
        throw new JceDecodeException("type mismatch.");
    }

    public long read(long j16, int i16, boolean z16) {
        int i17;
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return j16;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 0) {
            i17 = this.f27434bs.get();
        } else if (b16 == 1) {
            i17 = this.f27434bs.getShort();
        } else {
            if (b16 != 2) {
                if (b16 == 3) {
                    return this.f27434bs.getLong();
                }
                if (b16 == 12) {
                    return 0L;
                }
                throw new JceDecodeException("type mismatch.");
            }
            i17 = this.f27434bs.getInt();
        }
        return i17;
    }

    public float read(float f16, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return f16;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 4) {
            return this.f27434bs.getFloat();
        }
        if (b16 == 12) {
            return 0.0f;
        }
        throw new JceDecodeException("type mismatch.");
    }

    public double read(double d16, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return d16;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 4) {
            return this.f27434bs.getFloat();
        }
        if (b16 == 5) {
            return this.f27434bs.getDouble();
        }
        if (b16 == 12) {
            return 0.0d;
        }
        throw new JceDecodeException("type mismatch.");
    }

    public String read(String str, int i16, boolean z16) {
        String str2;
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return str;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 6) {
            int i17 = this.f27434bs.get();
            if (i17 < 0) {
                i17 += 256;
            }
            byte[] bArr = new byte[i17];
            this.f27434bs.get(bArr);
            try {
                str2 = new String(bArr, this.sServerEncoding);
            } catch (UnsupportedEncodingException unused) {
                str2 = new String(bArr);
            }
        } else if (b16 == 7) {
            int i18 = this.f27434bs.getInt();
            if (i18 <= 104857600 && i18 >= 0) {
                byte[] bArr2 = new byte[i18];
                this.f27434bs.get(bArr2);
                try {
                    str2 = new String(bArr2, this.sServerEncoding);
                } catch (UnsupportedEncodingException unused2) {
                    str2 = new String(bArr2);
                }
            } else {
                throw new JceDecodeException("String too long: " + i18);
            }
        } else {
            throw new JceDecodeException("type mismatch.");
        }
        return str2;
    }

    public String[] read(String[] strArr, int i16, boolean z16) {
        return (String[]) readArray(strArr, i16, z16);
    }

    public boolean[] read(boolean[] zArr, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        if (headData.type == 9) {
            int i17 = read(0, 0, true);
            if (i17 >= 0) {
                boolean[] zArr2 = new boolean[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    zArr2[i18] = read(zArr2[0], 0, true);
                }
                return zArr2;
            }
            throw new JceDecodeException("size invalid: " + i17);
        }
        throw new JceDecodeException("type mismatch.");
    }

    public byte[] read(byte[] bArr, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        byte b16 = headData.type;
        if (b16 == 9) {
            int i17 = read(0, 0, true);
            if (i17 >= 0) {
                byte[] bArr2 = new byte[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    bArr2[i18] = read(bArr2[0], 0, true);
                }
                return bArr2;
            }
            throw new JceDecodeException("size invalid: " + i17);
        }
        if (b16 == 13) {
            HeadData headData2 = new HeadData();
            readHead(headData2);
            if (headData2.type == 0) {
                int i19 = read(0, 0, true);
                if (i19 >= 0) {
                    byte[] bArr3 = new byte[i19];
                    this.f27434bs.get(bArr3);
                    return bArr3;
                }
                throw new JceDecodeException("invalid size, tag: " + i16 + ", type: " + ((int) headData.type) + ", " + ((int) headData2.type) + ", size: " + i19);
            }
            throw new JceDecodeException("type mismatch, tag: " + i16 + ", type: " + ((int) headData.type) + ", " + ((int) headData2.type));
        }
        throw new JceDecodeException("type mismatch.");
    }

    public short[] read(short[] sArr, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        if (headData.type == 9) {
            int i17 = read(0, 0, true);
            if (i17 >= 0) {
                short[] sArr2 = new short[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    sArr2[i18] = read(sArr2[0], 0, true);
                }
                return sArr2;
            }
            throw new JceDecodeException("size invalid: " + i17);
        }
        throw new JceDecodeException("type mismatch.");
    }

    public int[] read(int[] iArr, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        if (headData.type == 9) {
            int i17 = read(0, 0, true);
            if (i17 >= 0) {
                int[] iArr2 = new int[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    iArr2[i18] = read(iArr2[0], 0, true);
                }
                return iArr2;
            }
            throw new JceDecodeException("size invalid: " + i17);
        }
        throw new JceDecodeException("type mismatch.");
    }

    public long[] read(long[] jArr, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        if (headData.type == 9) {
            int i17 = read(0, 0, true);
            if (i17 >= 0) {
                long[] jArr2 = new long[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    jArr2[i18] = read(jArr2[0], 0, true);
                }
                return jArr2;
            }
            throw new JceDecodeException("size invalid: " + i17);
        }
        throw new JceDecodeException("type mismatch.");
    }

    public float[] read(float[] fArr, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        if (headData.type == 9) {
            int i17 = read(0, 0, true);
            if (i17 >= 0) {
                float[] fArr2 = new float[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    fArr2[i18] = read(fArr2[0], 0, true);
                }
                return fArr2;
            }
            throw new JceDecodeException("size invalid: " + i17);
        }
        throw new JceDecodeException("type mismatch.");
    }

    public double[] read(double[] dArr, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        HeadData headData = new HeadData();
        readHead(headData);
        if (headData.type == 9) {
            int i17 = read(0, 0, true);
            if (i17 >= 0) {
                double[] dArr2 = new double[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    dArr2[i18] = read(dArr2[0], 0, true);
                }
                return dArr2;
            }
            throw new JceDecodeException("size invalid: " + i17);
        }
        throw new JceDecodeException("type mismatch.");
    }

    public JceStruct read(JceStruct jceStruct, int i16, boolean z16) {
        if (!skipToTag(i16)) {
            if (z16) {
                throw new JceDecodeException("require field not exist.");
            }
            return null;
        }
        try {
            JceStruct jceStruct2 = (JceStruct) jceStruct.getClass().newInstance();
            HeadData headData = new HeadData();
            readHead(headData);
            if (headData.type == 10) {
                jceStruct2.readFrom(this);
                skipToStructEnd();
                return jceStruct2;
            }
            throw new JceDecodeException("type mismatch.");
        } catch (Exception e16) {
            throw new JceDecodeException(e16.getMessage());
        }
    }

    public JceStruct[] read(JceStruct[] jceStructArr, int i16, boolean z16) {
        return (JceStruct[]) readArray(jceStructArr, i16, z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> Object read(T t16, int i16, boolean z16) {
        if (t16 instanceof Byte) {
            return Byte.valueOf(read((byte) 0, i16, z16));
        }
        if (t16 instanceof Boolean) {
            return Boolean.valueOf(read(false, i16, z16));
        }
        if (t16 instanceof Short) {
            return Short.valueOf(read((short) 0, i16, z16));
        }
        if (t16 instanceof Integer) {
            return Integer.valueOf(read(0, i16, z16));
        }
        if (t16 instanceof Long) {
            return Long.valueOf(read(0L, i16, z16));
        }
        if (t16 instanceof Float) {
            return Float.valueOf(read(0.0f, i16, z16));
        }
        if (t16 instanceof Double) {
            return Double.valueOf(read(0.0d, i16, z16));
        }
        if (t16 instanceof String) {
            return readString(i16, z16);
        }
        if (t16 instanceof Map) {
            return readMap((Map) t16, i16, z16);
        }
        if (t16 instanceof List) {
            return readArray((List) t16, i16, z16);
        }
        if (t16 instanceof JceStruct) {
            return read((JceStruct) t16, i16, z16);
        }
        if (t16.getClass().isArray()) {
            if (!(t16 instanceof byte[]) && !(t16 instanceof Byte[])) {
                if (t16 instanceof boolean[]) {
                    return read((boolean[]) null, i16, z16);
                }
                if (t16 instanceof short[]) {
                    return read((short[]) null, i16, z16);
                }
                if (t16 instanceof int[]) {
                    return read((int[]) null, i16, z16);
                }
                if (t16 instanceof long[]) {
                    return read((long[]) null, i16, z16);
                }
                if (t16 instanceof float[]) {
                    return read((float[]) null, i16, z16);
                }
                if (t16 instanceof double[]) {
                    return read((double[]) null, i16, z16);
                }
                return readArray((Object[]) t16, i16, z16);
            }
            return read((byte[]) null, i16, z16);
        }
        throw new JceDecodeException("read object error: unsupport type.");
    }
}
