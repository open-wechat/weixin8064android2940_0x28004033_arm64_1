package vn;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Random;

/* loaded from: classes.dex */
public class e0 extends r0 {
    @Override // vn.r0
    public String b() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(w0.c());
        Random random = new Random();
        random.setSeed(System.currentTimeMillis());
        sb6.append(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        for (int i16 = 0; i16 < 15; i16++) {
            sb6.append((char) (random.nextInt(25) + 65));
        }
        String strA = w0.f384956f.a();
        boolean z16 = x8.f182599a;
        if (strA == null) {
            strA = "";
        }
        sb6.append(strA);
        String string = sb6.toString();
        m2.j("MicroMsg.DeviceInfo", "[+] new deviceid, dev:%s", string);
        return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS + rj.k.g(string.getBytes()).substring(0, 15);
    }
}
