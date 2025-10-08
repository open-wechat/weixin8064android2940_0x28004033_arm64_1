package fs1;

import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;

/* loaded from: classes14.dex */
public abstract class f {
    public static f a(String str, String str2) {
        try {
            return new e(str2, str.getBytes(rv.f32703b));
        } catch (UnsupportedEncodingException e16) {
            throw new RuntimeException(e16);
        }
    }
}
