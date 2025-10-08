package y01;

import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a */
    public static SimpleDateFormat f428608a;

    public static int a(long j16) {
        if (f428608a == null) {
            f428608a = new SimpleDateFormat("yyyyMMdd");
        }
        return x8.O(f428608a.format(Long.valueOf(j16)), -1);
    }
}
