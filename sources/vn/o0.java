package vn;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Random;

/* loaded from: classes8.dex */
public class o0 extends r0 {

    /* renamed from: d, reason: collision with root package name */
    public final s0 f384881d;

    public o0(q0 q0Var) {
        super(q0Var);
        this.f384881d = new s0(256);
    }

    @Override // vn.r0
    public String b() {
        boolean z16;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(w0.c());
        s0 s0Var = this.f384881d;
        String strA = s0Var.a(null);
        if (strA == null) {
            strA = w0.g(false);
            m2.s("MicroMsg.DeviceInfo", "[!] fail to fetch devId from deprecated cache, using getIMEI instead. value: %s", strA);
            z16 = false;
        } else {
            z16 = true;
        }
        m2.j("MicroMsg.DeviceInfo", "[+] devId: %s, useDeprecatedDevId: %s", strA, Boolean.valueOf(z16));
        if (z16) {
            sb6.append(strA);
        } else if (TextUtils.isEmpty(strA)) {
            Random random = new Random();
            random.setSeed(System.currentTimeMillis());
            sb6.append(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
            for (int i16 = 0; i16 < 15; i16++) {
                sb6.append((char) (random.nextInt(25) + 65));
            }
            if (!s0Var.f384909d.f384886c) {
                x0.a(1064, 28, 1, true);
            }
        } else {
            sb6.append((ExifInterface.GPS_MEASUREMENT_IN_PROGRESS + strA + "123456789ABCDEF").substring(0, 15));
        }
        String strA2 = w0.f384956f.a();
        boolean z17 = x8.f182599a;
        if (strA2 == null) {
            strA2 = "";
        }
        sb6.append(strA2);
        String string = sb6.toString();
        m2.j("MicroMsg.DeviceInfo", "[+] new mmguid, dev:%s", string);
        return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS + rj.k.g(string.getBytes()).substring(0, 15);
    }
}
