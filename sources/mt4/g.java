package mt4;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.MimeTypeMap;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f306903a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f306904b;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("silk", "audio/silk"));
        arrayList.add(new Pair("jpg", "image/jpeg"));
        arrayList.add(new Pair("json", "application/json"));
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put((String) pair.first, (String) pair.second);
            map2.put((String) pair.second, (String) pair.first);
        }
        f306903a = Collections.unmodifiableMap(map);
        f306904b = Collections.unmodifiableMap(map2);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        String extensionFromMimeType = (String) f306904b.get(lowerCase);
        if (TextUtils.isEmpty(extensionFromMimeType)) {
            extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        }
        if (TextUtils.isEmpty(extensionFromMimeType)) {
            if (MimeTypes.AUDIO_MPEG.equals(lowerCase) || "audio/mp3".equals(lowerCase)) {
                return "mp3";
            }
            if (MimeTypes.AUDIO_MP4.equals(lowerCase)) {
                return "mp4";
            }
            if ("application/pdf".equals(lowerCase)) {
                return "pdf";
            }
            if ("image/jpeg".equals(lowerCase) || "image/jpg".equals(lowerCase)) {
                return "jpg";
            }
            if ("image/gif".equals(lowerCase)) {
                return "gif";
            }
        }
        return extensionFromMimeType;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String mimeTypeFromExtension = (String) f306903a.get(str.toLowerCase());
        if (TextUtils.isEmpty(mimeTypeFromExtension) && !TextUtils.isEmpty(str)) {
            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        }
        return (TextUtils.isEmpty(mimeTypeFromExtension) && "mp3".equals(str)) ? MimeTypes.AUDIO_MPEG : mimeTypeFromExtension;
    }

    public static String c(String str) {
        int iLastIndexOf;
        String strSubstring = null;
        if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
            strSubstring = str.substring(iLastIndexOf + 1);
        }
        return b(strSubstring);
    }

    public static String d(String str) throws IOException {
        try {
            return f.a(new ExifInterface(str), str);
        } catch (IOException e16) {
            m2.n("MicroMsg.MimeTypeUtil", e16, "readExifErr", new Object[0]);
            if (Build.VERSION.SDK_INT < 29) {
                return null;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                    mediaMetadataRetriever.release();
                    return strExtractMetadata;
                } finally {
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.MimeTypeUtil", e17, "readMetaDataErr", new Object[0]);
                return null;
            }
        }
    }
}
