package st2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class n {
    public static String a(String str) {
        str.getClass();
        switch (str) {
            case "avc1":
            case "mp4v":
                return "video/avc";
            case "encv":
            case "hev1":
            case "hvc1":
                return "video/hevc";
            case "mp4a":
                return "audio/mp4a-latm";
            default:
                m2.e("MicroMsg.AlbumAdapter.MIMEUtils", "unsupport type: %s", str);
                return "";
        }
    }
}
