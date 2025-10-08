package nd4;

import android.app.Notification;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import com.tencent.mm.autogen.events.CheckIPCallIsStartedEvent;
import com.tencent.mm.autogen.events.CheckVoipCSIsStartedEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Properties;
import vn.w0;
import wq4.kl3;
import wq4.kp6;

/* loaded from: classes11.dex */
public abstract class p0 {

    /* renamed from: a */
    public static kp6 f310490a;

    /* renamed from: b */
    public static final Uri f310491b;

    static {
        new StringBuilder("VERSION.RELEASE:[").append(Build.VERSION.RELEASE);
        new StringBuilder("] VERSION.CODENAME:[").append(Build.VERSION.CODENAME);
        new StringBuilder("] VERSION.INCREMENTAL:[").append(Build.VERSION.INCREMENTAL);
        new StringBuilder("] BOARD:[").append(Build.BOARD);
        new StringBuilder("] DEVICE:[").append(Build.DEVICE);
        new StringBuilder("] DISPLAY:[").append(Build.DISPLAY);
        new StringBuilder("] FINGERPRINT:[").append(Build.FINGERPRINT);
        new StringBuilder("] HOST:[").append(Build.HOST);
        new StringBuilder("] MANUFACTURER:[").append(Build.MANUFACTURER);
        "] MODEL:[".concat(w0.m());
        new StringBuilder("] PRODUCT:[").append(Build.PRODUCT);
        new StringBuilder("] TAGS:[").append(Build.TAGS);
        new StringBuilder("] TYPE:[").append(Build.TYPE);
        StringBuilder sb6 = new StringBuilder("] USER:[");
        sb6.append(Build.USER);
        sb6.append("]");
        f310491b = Uri.parse("content://com.lbe.security.miui.permmgr/active");
    }

    public static boolean a() throws Throwable {
        InputStream inputStreamE;
        Throwable th6;
        InputStream inputStream = null;
        boolean z16 = false;
        try {
            try {
                Properties properties = new Properties();
                z7 z7Var = new z7(null, null, new File(Environment.getRootDirectory(), "build.prop").getPath(), null, null);
                inputStreamE = w6.E(z7Var, a3.f199467a.o(z7Var, null));
                try {
                    properties.load(inputStreamE);
                    String property = properties.getProperty("ro.miui.ui.version.name", null);
                    if (property != null) {
                        if (property.equals("V6")) {
                            z16 = true;
                        }
                    }
                    e8.c(inputStreamE);
                } catch (IOException unused) {
                    inputStream = inputStreamE;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    e8.c(inputStream);
                    return z16;
                } catch (Throwable th7) {
                    th6 = th7;
                    e8.c(inputStreamE);
                    throw th6;
                }
            } catch (IOException unused3) {
            }
            return z16;
        } catch (Throwable th8) {
            inputStreamE = null;
            th6 = th8;
        }
    }

    public static Notification b(s3.j0 j0Var) {
        return eo.h.a(16) ? j0Var.c() : j0Var.c();
    }

    public static kp6 c() {
        if (f310490a == null) {
            kp6 kp6Var = new kp6();
            f310490a = kp6Var;
            kp6Var.f403335d = Build.MANUFACTURER;
            f310490a.f403336e = w0.m();
            f310490a.f403337f = Build.VERSION.RELEASE;
            f310490a.f403338g = Build.VERSION.INCREMENTAL;
            f310490a.f403339h = vn.r.a();
            f310490a.f403341m = new LinkedList();
            int i16 = 0;
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                for (int i17 = 0; i17 < supportedTypes.length; i17++) {
                    if (supportedTypes[i17].startsWith("video/")) {
                        kl3 kl3Var = new kl3();
                        kl3Var.f403223d = mediaCodecInfo.getName();
                        kl3Var.f403224e = supportedTypes[i17];
                        f310490a.f403341m.add(kl3Var);
                        i16++;
                    }
                }
            }
            f310490a.f403340i = i16;
        }
        return f310490a;
    }

    public static boolean d() {
        CheckIPCallIsStartedEvent checkIPCallIsStartedEvent = new CheckIPCallIsStartedEvent();
        checkIPCallIsStartedEvent.e();
        return checkIPCallIsStartedEvent.f51397g.f213808a;
    }

    public static boolean e() {
        CheckVoipCSIsStartedEvent checkVoipCSIsStartedEvent = new CheckVoipCSIsStartedEvent();
        checkVoipCSIsStartedEvent.e();
        return checkVoipCSIsStartedEvent.f51404g.f214440a;
    }

    public static boolean f() {
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 2;
        voipEvent.e();
        return voipEvent.f52287h.f214616b;
    }
}
