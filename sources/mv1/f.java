package mv1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.wxmm.v2encoder;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.zip.CRC32;
import nt0.w1;
import tq4.lf;

/* loaded from: classes10.dex */
public class f extends e {
    public f(long j16, int i16, int i17, byte[] bArr) {
        super(j16, i16, i17, bArr);
        m2.j("MicroMsg.exdevice.ExDeviceCmdInit", "onDeviceRequest deviceId = " + j16 + " seq = " + i16 + " cmdId = " + i17, null);
    }

    @Override // mv1.e
    public com.tencent.mm.protobuf.f d(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdInit", "data is null", null);
            return null;
        }
        sv1.f fVar = new sv1.f();
        try {
            fVar.parseFrom(bArr);
            m2.j("MicroMsg.exdevice.ExDeviceCmdInit", "------Init Request parse is ok------ ", null);
            this.f307300e = fVar;
            return fVar;
        } catch (IOException e16) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdInit", "pase error : " + e16.getMessage(), null);
            m2.n("MicroMsg.exdevice.ExDeviceCmdInit", e16, "", new Object[0]);
            return null;
        }
    }

    public void e(int i16, String str, byte[] bArr, byte[] bArr2, int i17, int i18) {
        int value;
        int i19;
        long j16;
        m2.j("MicroMsg.exdevice.ExDeviceCmdInit", "------initResponse------ errorCode = %d, errMsg = %s, filter = %s, challenge = %s, initScene = %d, second = %d", Integer.valueOf(i16), str, ew1.i.a(bArr), ew1.i.a(bArr2), Integer.valueOf(i17), Integer.valueOf(i18));
        sv1.g gVar = new sv1.g();
        sv1.e eVar = new sv1.e();
        this.f307298c = eVar;
        eVar.f359322d = 0;
        eVar.f359323e = "ok";
        gVar.f359342d = eVar;
        String strS = w1.s();
        int[] iArr = null;
        if (!x8.K0(strS)) {
            String lowerCase = z2.a(strS).toLowerCase();
            m2.j("MicroMsg.exdevice.Util", "user md5 : [%s]", lowerCase);
            if (x8.K0(lowerCase)) {
                m2.e("MicroMsg.exdevice.Util", "get hash code failed, value is null or nill", null);
                j16 = 0;
            } else {
                char[] charArray = lowerCase.toCharArray();
                if (charArray.length > 0) {
                    i19 = 0;
                    for (char c16 : charArray) {
                        i19 = (i19 * 31) + c16;
                    }
                } else {
                    i19 = 0;
                }
                j16 = i19 & KeyboardMap.kValueMask;
                m2.j("MicroMsg.exdevice.Util", "get int hashcode value = %d, long hashcode = %d", Integer.valueOf(i19), Long.valueOf(j16));
            }
            iArr = new int[]{(int) ((j16 >> 32) & KeyboardMap.kValueMask), (int) (j16 & KeyboardMap.kValueMask)};
        }
        gVar.f359326e = iArr[0];
        gVar.f359327f = iArr[1];
        if (!x8.M0(bArr2)) {
            if (bArr2 == null || bArr2.length == 0) {
                value = 0;
            } else {
                CRC32 crc32 = new CRC32();
                crc32.update(bArr2);
                value = (int) crc32.getValue();
            }
            gVar.f359328g = value;
        }
        if (!x8.M0(bArr)) {
            byte b16 = bArr[0];
            if ((b16 & 4) != 0) {
                gVar.f359333o = lf.f366622c;
            }
            if ((b16 & 8) != 0) {
                int i26 = lf.f366620a;
                gVar.f359334p = vn.q.f384897f;
            }
            if ((b16 & 2) != 0) {
                gVar.f359332n = 2;
            }
            if ((b16 & v2encoder.enumCODEC_vcodec2) != 0) {
                gVar.f359335q = (int) x8.i1();
            }
            if ((bArr[0] & 32) != 0) {
                TimeZone timeZone = TimeZone.getDefault();
                int rawOffset = timeZone.getRawOffset() / 1000;
                int i27 = (timeZone.useDaylightTime() && timeZone.inDaylightTime(new Date(System.currentTimeMillis()))) ? 1 : 0;
                int i28 = (rawOffset / 3600) + i27;
                m2.j("MicroMsg.exdevice.Util", "getTimeZone, rawSecond = %d, dt = %d, re = %d", Integer.valueOf(rawOffset), Integer.valueOf(i27), Integer.valueOf(i28));
                gVar.f359336r = i28;
            }
            if ((bArr[0] & 64) != 0) {
                String str2 = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                int i29 = 7;
                try {
                    int iO = x8.O(String.valueOf(Calendar.getInstance().get(7)), 0);
                    if (iO != 1) {
                        i29 = iO - 1;
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.exdevice.Util", "parse day failed : %s", e16.getMessage());
                    i29 = 0;
                }
                gVar.f359337s = str2 + i29;
            }
            if ((bArr[0] & 1) != 0) {
                gVar.f359331m = w1.m();
            }
        }
        gVar.f359329h = i17;
        gVar.f359330i = i18;
        this.f307299d = gVar;
        this.f307297b = (short) 20003;
    }
}
