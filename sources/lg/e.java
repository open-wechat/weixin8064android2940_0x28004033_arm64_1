package lg;

import android.util.Base64;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public class e implements x7.c {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f298069a = {"jpeg", "png", "gif", "svg+xml"};

    @Override // x7.c
    public String a() {
        return "base64";
    }

    @Override // x7.c
    public boolean accept(Object obj) {
        return (obj instanceof String) && c((String) obj) > 0;
    }

    @Override // x7.c
    public x7.b b(Object obj, ImageDecodeConfig imageDecodeConfig) {
        String str = (String) obj;
        return new x7.b(new ByteArrayInputStream(Base64.decode(str.substring(c(str)), 2)));
    }

    public final int c(String str) {
        int length;
        boolean z16 = true;
        if ((str == null || o.b("", str)) || !str.startsWith("data:image/")) {
            return 0;
        }
        String[] strArr = f298069a;
        int i16 = 0;
        while (true) {
            length = 11;
            if (i16 >= 4) {
                z16 = false;
                break;
            }
            String str2 = strArr[i16];
            if (str.startsWith(str2, 11)) {
                length = 11 + str2.length();
                break;
            }
            i16++;
        }
        if (z16 && str.startsWith(";base64,", length)) {
            return length + 8;
        }
        return 0;
    }
}
