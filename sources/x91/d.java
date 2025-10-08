package x91;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public abstract class d {
    public static String a(l lVar, String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.Audio.WxaAudioUtils", "getLocalFilePathFromWxaPkg src is empty", null);
            return str;
        }
        if (lVar.getFileSystem() == null) {
            m2.e("MicroMsg.Audio.WxaAudioUtils", "[getLocalFilePathFromWxaPkg]service.getFileSystem() is null", null);
            return str;
        }
        r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(str);
        if (absoluteFile == null || !absoluteFile.m()) {
            m2.e("MicroMsg.Audio.WxaAudioUtils", "[getLocalFilePathFromWxaPkg]localFile is null", null);
            return str;
        }
        String strO = absoluteFile.o();
        m2.j("MicroMsg.Audio.WxaAudioUtils", "getLocalFilePathFromWxaPkg:path:%s", strO);
        return strO;
    }

    public static String b(String str) {
        byte[] bArrDecode;
        r6 r6Var = new r6(uk.a.d(), "base64" + str.hashCode());
        OutputStream outputStreamI = null;
        if (r6Var.m()) {
            m2.j("MicroMsg.Audio.WxaAudioUtils", "base64 file exist!", null);
            return r6Var.o();
        }
        try {
            bArrDecode = Base64.decode(str, 0);
        } catch (Exception e16) {
            m2.n("", e16, "writeToFile", new Object[0]);
            bArrDecode = null;
        }
        if (bArrDecode != null && bArrDecode.length != 0) {
            try {
                outputStreamI = w6.I(r6Var);
                outputStreamI.write(bArrDecode);
                try {
                    outputStreamI.close();
                } catch (IOException unused) {
                }
                return r6Var.o();
            } catch (Exception unused2) {
                if (outputStreamI != null) {
                    try {
                        outputStreamI.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (Throwable th6) {
                if (outputStreamI != null) {
                    try {
                        outputStreamI.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th6;
            }
        }
        return "";
    }
}
