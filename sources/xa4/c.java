package xa4;

import com.tencent.mm.sdk.platformtools.x8;
import java.math.BigInteger;

/* loaded from: classes4.dex */
public abstract class c {
    public static String a(String str) {
        return x8.K0(str) ? "" : new BigInteger(Long.toBinaryString(x8.U(str, 0L)), 2).toString();
    }
}
