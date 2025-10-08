package go0;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;

/* loaded from: classes11.dex */
public abstract class l {
    public static String a(String str, String str2) {
        r6 r6Var = new r6(b());
        StringBuilder sb6 = new StringBuilder("audio");
        String str3 = "";
        sb6.append(z2.a("" + str2));
        if (!TextUtils.isEmpty(str)) {
            if ("aac".equalsIgnoreCase(str)) {
                str3 = ".m4a";
            } else if ("mp3".equalsIgnoreCase(str)) {
                str3 = ".mp3";
            } else if ("wav".equalsIgnoreCase(str)) {
                str3 = ".wav";
            } else if ("silk".equalsIgnoreCase(str)) {
                str3 = ".silk";
            }
        }
        sb6.append(str3);
        r6 r6Var2 = new r6(r6Var, sb6.toString());
        r6Var2.n();
        return r6Var2.o();
    }

    public static String b() {
        r6 r6Var = new r6(new r6(q7.b("MaasCache") + "/MovieComposing/"), "AudioRecord");
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var.o();
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "aac".equalsIgnoreCase(str) || "mp3".equalsIgnoreCase(str) || "wav".equalsIgnoreCase(str) || "pcm".equalsIgnoreCase(str);
    }

    public static boolean d(String str) {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m()) {
            try {
                m2.j("MicroMsg.Record.MJAudioRecordUtil", "new audio file", null);
                return r6Var.k();
            } catch (IOException e16) {
                m2.n("MicroMsg.Record.MJAudioRecordUtil", e16, "prepareCacheFile", new Object[0]);
                return false;
            } catch (Exception e17) {
                m2.n("MicroMsg.Record.MJAudioRecordUtil", e17, "prepareCacheFile", new Object[0]);
                return false;
            }
        }
        m2.j("MicroMsg.Record.MJAudioRecordUtil", "delete audio file", null);
        r6Var.l();
        try {
            return r6Var.k();
        } catch (IOException e18) {
            m2.n("MicroMsg.Record.MJAudioRecordUtil", e18, "prepareCacheFile", new Object[0]);
            return false;
        } catch (Exception e19) {
            m2.n("MicroMsg.Record.MJAudioRecordUtil", e19, "prepareCacheFile", new Object[0]);
            return false;
        }
    }
}
