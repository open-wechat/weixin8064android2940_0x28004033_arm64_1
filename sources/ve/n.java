package ve;

import com.tencent.wcdb.core.Database;
import java.text.StringCharacterIterator;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final String a(long j16) {
        long jAbs = j16 == Long.MIN_VALUE ? Database.DictDefaultMatchValue : Math.abs(j16);
        if (jAbs < 1024) {
            return j16 + " B";
        }
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("KMGTPE");
        long j17 = jAbs;
        for (int i16 = 40; i16 >= 0 && jAbs > (1152865209611504844 >> i16); i16 -= 10) {
            j17 >>= 10;
            stringCharacterIterator.next();
        }
        String str = String.format("%.1f %ciB", Arrays.copyOf(new Object[]{Double.valueOf((j17 * Long.signum(j16)) / 1024.0d), Character.valueOf(stringCharacterIterator.current())}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
