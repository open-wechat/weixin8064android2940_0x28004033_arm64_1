package ar3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f8812a;

    public b(ByteBuffer byteBuffer) {
        byteBuffer.toString();
        this.f8812a = byteBuffer;
        byteBuffer.position(0);
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static boolean a(byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("checkBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
        if (bArr.length < 5) {
            SnsMethodCalculate.markEndTimeMs("checkBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            return false;
        }
        if (bArr[0] < 53) {
            SnsMethodCalculate.markEndTimeMs("checkBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            return false;
        }
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (byte b16 : bArr) {
            if (b16 < 48 && b16 != 46) {
                SnsMethodCalculate.markEndTimeMs("checkBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
                return false;
            }
            if (b16 > 57 && b16 != 46) {
                SnsMethodCalculate.markEndTimeMs("checkBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
                return false;
            }
            if (i16 == 2 && b16 != 46) {
                i18++;
            }
            if (b16 == 46) {
                i16++;
            }
            if (i16 == 0) {
                i17 = (i17 * 10) + (b16 - 48);
            }
        }
        if (i16 < 3 || i17 < 50 || i18 != 4) {
            SnsMethodCalculate.markEndTimeMs("checkBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("checkBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
        return true;
    }

    public String b() throws NumberFormatException {
        int i16;
        SnsMethodCalculate.markStartTimeMs("findChromeVer", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
        SnsMethodCalculate.markStartTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        byte[] bArr = new byte[8];
        ByteBuffer byteBuffer = this.f8812a;
        byteBuffer.get(bArr);
        SnsMethodCalculate.markEndTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        String str = new String(bArr);
        if (!str.startsWith("dex\n")) {
            SnsMethodCalculate.markEndTimeMs("findChromeVer", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            return "";
        }
        Integer.parseInt(str.substring(4, 7));
        SnsMethodCalculate.markStartTimeMs("readDexHeader", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
        byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        byteBuffer.get(new byte[20]);
        SnsMethodCalculate.markEndTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setFileSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setFileSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        long jC = a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setHeaderSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setHeaderSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setLinkSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setLinkSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setLinkOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setLinkOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setMapOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setMapOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        int i17 = byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("setStringIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setStringIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        long jC2 = a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setStringIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setStringIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("setTypeIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setTypeIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setTypeIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setTypeIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("setProtoIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setProtoIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setProtoIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setProtoIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("setFieldIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setFieldIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setFieldIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setFieldIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("setMethodIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setMethodIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setMethodIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setMethodIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("setClassDefsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setClassDefsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setClassDefsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setClassDefsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        byteBuffer.getInt();
        SnsMethodCalculate.markStartTimeMs("setDataSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setDataSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.c(byteBuffer);
        SnsMethodCalculate.markStartTimeMs("setDataOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("setDataOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markStartTimeMs("getHeaderSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("getHeaderSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        a.a(byteBuffer, jC);
        SnsMethodCalculate.markEndTimeMs("readDexHeader", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
        SnsMethodCalculate.markStartTimeMs("getStringIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("getStringIdsOff", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markStartTimeMs("getStringIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        SnsMethodCalculate.markEndTimeMs("getStringIdsSize", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexHeader");
        long j16 = i17;
        if (j16 > 50000) {
            j16 = 50000;
        }
        Object[] objArr = null;
        m2.e("AdDeviceInfo.ua.DexParser", "stringIdsOff: " + jC2 + ", size:" + j16, null);
        int i18 = 0;
        while (i18 < j16) {
            a.a(byteBuffer, (i18 * 4) + jC2);
            a.a(byteBuffer, a.c(byteBuffer));
            SnsMethodCalculate.markStartTimeMs("readString", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            SnsMethodCalculate.markStartTimeMs("readVarInts", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            int i19 = 0;
            int i26 = 0;
            while (true) {
                short sB = a.b(byteBuffer);
                i16 = i26 | ((sB & 127) << (i19 * 7));
                i19++;
                if ((sB & 128) == 0) {
                    break;
                }
                i26 = i16;
            }
            SnsMethodCalculate.markEndTimeMs("readVarInts", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            SnsMethodCalculate.markStartTimeMs("readString", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            char[] cArr = new char[i16];
            int i27 = 0;
            while (i27 < i16) {
                short sB2 = a.b(byteBuffer);
                long j17 = j16;
                if ((sB2 & 128) == 0) {
                    cArr[i27] = (char) sB2;
                } else if ((sB2 & 224) == 192) {
                    cArr[i27] = (char) ((a.b(byteBuffer) & 63) | ((sB2 & 31) << 6));
                } else if ((sB2 & 240) == 224) {
                    cArr[i27] = (char) (((a.b(byteBuffer) & 63) << 6) | ((sB2 & 15) << 12) | (a.b(byteBuffer) & 63));
                }
                char c16 = cArr[i27];
                i27++;
                j16 = j17;
            }
            long j18 = j16;
            String str2 = new String(cArr);
            SnsMethodCalculate.markEndTimeMs("readString", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            SnsMethodCalculate.markEndTimeMs("readString", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            SnsMethodCalculate.markStartTimeMs("checkStr", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            boolean zA = a(str2.getBytes());
            SnsMethodCalculate.markEndTimeMs("checkStr", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
            if (zA) {
                m2.e("AdDeviceInfo.ua.DexParser", "check true: ".concat(str2), null);
                SnsMethodCalculate.markEndTimeMs("findChromeVer", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
                return str2;
            }
            i18++;
            objArr = null;
            j16 = j18;
        }
        m2.e("AdDeviceInfo.ua.DexParser", "not found chrome version", objArr);
        SnsMethodCalculate.markEndTimeMs("findChromeVer", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.DexParser");
        return "";
    }
}
