package hi;

import gi.b;
import gi.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes14.dex */
public abstract class a {
    public static int a(InputStream inputStream) throws IOException {
        int i16 = inputStream.read();
        int i17 = inputStream.read();
        int i18 = inputStream.read();
        int i19 = inputStream.read();
        if ((i16 | i17 | i18 | i19) >= 0) {
            return (i16 << 24) + (i17 << 16) + (i18 << 8) + i19;
        }
        throw new EOFException();
    }

    public static long b(InputStream inputStream) throws IOException {
        d(inputStream, new byte[8], 0, 8L);
        return (r1[0] << 56) + ((r1[1] & 255) << 48) + ((r1[2] & 255) << 40) + ((r1[3] & 255) << 32) + ((r1[4] & 255) << 24) + ((r1[5] & 255) << 16) + ((r1[6] & 255) << 8) + (r1[7] & 255);
    }

    public static short c(InputStream inputStream) throws IOException {
        int i16 = inputStream.read();
        int i17 = inputStream.read();
        if ((i16 | i17) >= 0) {
            return (short) (i17 | (i16 << 8));
        }
        throw new EOFException();
    }

    public static void d(InputStream inputStream, byte[] bArr, int i16, long j16) throws IOException {
        int i17 = 0;
        while (true) {
            long j17 = i17;
            if (j17 >= j16) {
                return;
            }
            int i18 = inputStream.read(bArr, i17, (int) (j16 - j17));
            if (i18 < 0) {
                throw new EOFException();
            }
            i17 += i18;
        }
    }

    public static b e(InputStream inputStream, int i16) throws IOException {
        byte[] bArr = new byte[i16];
        d(inputStream, bArr, 0, i16);
        return new b(bArr);
    }

    public static Object f(InputStream inputStream, c cVar, int i16) {
        switch (cVar) {
            case OBJECT:
                return e(inputStream, i16);
            case BOOLEAN:
                return Boolean.valueOf(inputStream.read() != 0);
            case CHAR:
                return Character.valueOf((char) c(inputStream));
            case FLOAT:
                return Float.valueOf(Float.intBitsToFloat(a(inputStream)));
            case DOUBLE:
                return Double.valueOf(Double.longBitsToDouble(b(inputStream)));
            case BYTE:
                return Byte.valueOf((byte) inputStream.read());
            case SHORT:
                return Short.valueOf(c(inputStream));
            case INT:
                return Integer.valueOf(a(inputStream));
            case LONG:
                return Long.valueOf(b(inputStream));
            default:
                return null;
        }
    }

    public static void g(InputStream inputStream, long j16) throws IOException {
        long j17 = 0;
        while (j17 < j16) {
            long jSkip = inputStream.skip(j16 - j17);
            if (jSkip < 0) {
                throw new EOFException();
            }
            j17 += jSkip;
        }
    }

    public static void h(OutputStream outputStream, long j16) throws IOException {
        byte[] bArr = new byte[4096];
        for (int i16 = 0; i16 < (j16 >> 12); i16++) {
            outputStream.write(bArr);
        }
        outputStream.write(bArr, 0, (int) (j16 & 4095));
    }

    public static void i(OutputStream outputStream, int i16) throws IOException {
        outputStream.write((i16 >>> 24) & 255);
        outputStream.write((i16 >>> 16) & 255);
        outputStream.write((i16 >>> 8) & 255);
        outputStream.write(i16 & 255);
    }

    public static void j(OutputStream outputStream, long j16) throws IOException {
        outputStream.write(new byte[]{(byte) (j16 >>> 56), (byte) (j16 >>> 48), (byte) (j16 >>> 40), (byte) (j16 >>> 32), (byte) (j16 >>> 24), (byte) (j16 >>> 16), (byte) (j16 >>> 8), (byte) j16}, 0, 8);
    }

    public static void k(OutputStream outputStream, int i16) throws IOException {
        outputStream.write((i16 >>> 8) & 255);
        outputStream.write(i16 & 255);
    }

    public static void l(OutputStream outputStream, Object obj) throws IOException {
        if (obj == null) {
            throw new IllegalArgumentException("value is null.");
        }
        if (obj instanceof b) {
            outputStream.write(((b) obj).f247231a);
            return;
        }
        if ((obj instanceof Boolean) || Boolean.TYPE.isAssignableFrom(obj.getClass())) {
            outputStream.write(((Boolean) obj).booleanValue() ? 1 : 0);
            return;
        }
        if ((obj instanceof Character) || Character.TYPE.isAssignableFrom(obj.getClass())) {
            k(outputStream, ((Character) obj).charValue());
            return;
        }
        if ((obj instanceof Float) || Float.TYPE.isAssignableFrom(obj.getClass())) {
            i(outputStream, Float.floatToRawIntBits(((Float) obj).floatValue()));
            return;
        }
        if ((obj instanceof Double) || Double.TYPE.isAssignableFrom(obj.getClass())) {
            j(outputStream, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
            return;
        }
        if ((obj instanceof Byte) || Byte.TYPE.isAssignableFrom(obj.getClass())) {
            outputStream.write(((Byte) obj).byteValue());
            return;
        }
        if ((obj instanceof Short) || Short.TYPE.isAssignableFrom(obj.getClass())) {
            k(outputStream, ((Short) obj).shortValue());
            return;
        }
        if ((obj instanceof Integer) || Integer.TYPE.isAssignableFrom(obj.getClass())) {
            i(outputStream, ((Integer) obj).intValue());
        } else {
            if (!(obj instanceof Long) && !Long.TYPE.isAssignableFrom(obj.getClass())) {
                throw new IllegalArgumentException("bad value type: ".concat(obj.getClass().getName()));
            }
            j(outputStream, ((Long) obj).longValue());
        }
    }
}
