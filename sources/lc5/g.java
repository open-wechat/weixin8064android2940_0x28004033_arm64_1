package lc5;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.iam_scan.x;
import java.nio.charset.Charset;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class g {
    public static final String a(x item) {
        o.g(item, "item");
        try {
            byte[] bArrB = b(item);
            boolean z16 = true;
            if (bArrB.length == 0) {
                return "";
            }
            if (o.b(item.f202929g, "ANY")) {
                String str = new String(bArrB, wk5.c.f393260a);
                if (str.length() != 0) {
                    z16 = false;
                }
                return z16 ? new String(bArrB, wk5.c.f393261b) : str;
            }
            String charset = item.f202929g;
            o.f(charset, "charset");
            Charset charsetForName = Charset.forName(charset);
            o.f(charsetForName, "forName(...)");
            return new String(bArrB, charsetForName);
        } catch (Throwable th6) {
            m2.n("MicroMsg.WXQBarResultUtils", th6, "getRawData exception", new Object[0]);
            return "";
        }
    }

    public static final byte[] b(x item) {
        o.g(item, "item");
        com.tencent.mm.protobuf.g gVar = item.f202935p;
        byte[] bArr = gVar != null ? gVar.f181696a : null;
        return bArr == null ? new byte[0] : bArr;
    }
}
