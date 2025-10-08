package ew1;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Locale;
import java.util.UUID;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class i {
    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return b(bArr, bArr.length);
    }

    public static String b(byte[] bArr, int i16) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        if (bArr.length < i16) {
            m2.s("MicroMsg.exdevice.Util", "data length is shorter then print command length", null);
            i16 = bArr.length;
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < i16; i17++) {
            int i18 = bArr[i17] & 255;
            if (i18 < 16) {
                sb6.append("0");
            }
            sb6.append(Integer.toHexString(i18));
        }
        return sb6.toString().toUpperCase(Locale.US);
    }

    public static boolean c(byte[] bArr, int i16, byte[] bArr2) {
        if (x8.M0(bArr) || x8.M0(bArr2) || bArr2.length + i16 > bArr.length || i16 < 0 || i16 >= bArr.length) {
            return false;
        }
        int i17 = 0;
        while (i17 < bArr2.length && bArr2[i17] == bArr[i17 + i16]) {
            i17++;
        }
        return i17 == bArr2.length;
    }

    public static int d(Context context, int i16) {
        int iHeight = 0;
        try {
            if (context != null) {
                try {
                    Rect rect = new Rect();
                    ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                    int height = ((Activity) context).getWindow().getDecorView().getHeight();
                    iHeight = height - rect.height() >= 0 ? height - rect.height() : rect.top;
                } catch (Exception e16) {
                    Object[] objArr = new Object[1];
                    objArr[iHeight] = e16.toString();
                    m2.j("MicroMsg.exdevice.Util", "getStatusHeight err: %s", objArr);
                    return i16;
                }
            }
            return iHeight <= 0 ? i16 : iHeight;
        } catch (Throwable unused) {
        }
    }

    public static long e() {
        long j16;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("DeviceAutoSyncDuration");
        if (x8.K0(strD)) {
            j16 = 60000;
        } else {
            try {
                j16 = Long.parseLong(strD) * 1000;
            } catch (Exception e16) {
                m2.e("MicroMsg.exdevice.Util", "parse string to time out long failed : %s", e16.getMessage());
            }
        }
        m2.j("MicroMsg.exdevice.Util", "now sync time out is %d", Long.valueOf(j16));
        if (j16 == 0) {
            return 60000L;
        }
        return j16;
    }

    public static String f(long j16) {
        byte[] bArr = new byte[6];
        for (int i16 = 0; i16 < 6; i16++) {
            bArr[i16] = (byte) (j16 >> (40 - (i16 << 3)));
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < 6; i17++) {
            if (i17 != 0) {
                sb6.append(":");
            }
            int i18 = bArr[i17] & 255;
            if (i18 < 16) {
                sb6.append("0");
            }
            sb6.append(Integer.toHexString(i18));
        }
        return sb6.toString().toUpperCase(Locale.US);
    }

    public static String g(long j16) {
        byte[] bArr = new byte[6];
        for (int i16 = 0; i16 < 6; i16++) {
            bArr[i16] = (byte) (j16 >> (40 - (i16 << 3)));
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < 6; i17++) {
            int i18 = bArr[i17] & 255;
            if (i18 < 16) {
                sb6.append("0");
            }
            sb6.append(Integer.toHexString(i18));
        }
        return sb6.toString().toUpperCase(Locale.US);
    }

    public static long h(String str) {
        long jLongValue = 0;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.exdevice.Util", "mac string is null or nil", null);
            return 0L;
        }
        String[] strArrSplit = str.toUpperCase(Locale.US).split(":");
        int length = strArrSplit.length;
        Byte[] bArr = new Byte[length];
        int i16 = 0;
        for (String str2 : strArrSplit) {
            if (str2.length() == 0) {
                m2.e("MicroMsg.exdevice.Util", "mac string parse fail", null);
                return 0L;
            }
            int iCharAt = (((byte) str2.charAt(0)) >= 65 ? (str2.charAt(0) - 'A') + 10 : str2.charAt(0) - '0') << 4;
            byte bCharAt = (byte) str2.charAt(1);
            char cCharAt = str2.charAt(1);
            bArr[i16] = Byte.valueOf((byte) ((bCharAt >= 65 ? (cCharAt - 'A') + 10 : cCharAt - '0') | iCharAt));
            i16++;
        }
        int length2 = strArrSplit.length - 1;
        for (int i17 = 0; i17 < length; i17++) {
            jLongValue |= (bArr[i17].longValue() & 255) << (length2 << 3);
            length2--;
        }
        return jLongValue;
    }

    public static LinkedList i(String str) {
        String[] strArrSplit;
        if (str == null || str.length() <= 0 || (strArrSplit = str.split(",")) == null || strArrSplit.length <= 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (String str2 : strArrSplit) {
            try {
                linkedList.add(Integer.valueOf(Integer.parseInt(str2)));
            } catch (Exception unused) {
            }
        }
        return linkedList;
    }

    public static UUID j(byte[] bArr) {
        a(bArr);
        if (x8.M0(bArr)) {
            m2.e("MicroMsg.exdevice.Util", "aUUIDByteArray is null or nil", null);
            return null;
        }
        if (16 != bArr.length) {
            m2.e("MicroMsg.exdevice.Util", "the length (%d) of this byte array is not 16", Integer.valueOf(bArr.length));
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
        try {
            byteBufferAllocate.put(bArr, 0, 8);
            byteBufferAllocate.flip();
            byteBufferAllocate2.put(bArr, 8, 8);
            byteBufferAllocate2.flip();
            UUID uuid = new UUID(byteBufferAllocate.getLong(), byteBufferAllocate2.getLong());
            uuid.toString();
            return uuid;
        } catch (Exception e16) {
            m2.e("MicroMsg.exdevice.Util", "%s", e16.getMessage());
            return null;
        }
    }

    public static String k(String str) {
        if (str == null || 12 != str.length()) {
            m2.e("MicroMsg.exdevice.Util", "%s is not server string mac", str);
            return null;
        }
        StringBuilder sb6 = new StringBuilder("");
        for (int i16 = 0; i16 < str.length(); i16++) {
            sb6.append(str.charAt(i16));
            if (i16 % 2 != 0 && i16 < str.length() - 1) {
                sb6.append(":");
            }
        }
        m2.j("MicroMsg.exdevice.Util", "%s to %s is ok", str, sb6.toString());
        return sb6.toString();
    }
}
