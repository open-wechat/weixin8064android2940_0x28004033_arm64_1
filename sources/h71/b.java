package h71;

import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f259553c = new b(Platform.UNKNOWN);

    /* renamed from: d, reason: collision with root package name */
    public static final b f259554d = new b("application/octet-stream");

    /* renamed from: e, reason: collision with root package name */
    public static final b f259555e = new b(MimeTypes.VIDEO_MP4);

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f259556f = {117, 110, 107, 110, 111, 119, 110};

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f259557g = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f259558a;

    /* renamed from: b, reason: collision with root package name */
    public String f259559b;

    public b(String str) {
        this.f259558a = str;
    }

    public static b a(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        b bVar = f259553c;
        return zIsEmpty ? bVar : str.equals(MimeTypes.VIDEO_MP4) ? f259555e : str.equals(Platform.UNKNOWN) ? bVar : new b(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        String str = ((b) obj).f259558a;
        String str2 = this.f259558a;
        if (str2 != null) {
            if (str2.equals(str)) {
                return true;
            }
        } else if (str == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f259558a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return this.f259558a;
    }
}
