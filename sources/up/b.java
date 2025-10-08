package up;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rj.k;

/* loaded from: classes.dex */
public final class b {
    public b(i iVar) {
    }

    public final String a(String rootPath, String productId, String url) throws NoSuchAlgorithmException {
        String strG;
        o.g(rootPath, "rootPath");
        o.g(productId, "productId");
        o.g(url, "url");
        if (x8.K0(productId) && x8.K0(url)) {
            m2.s("MicroMsg.EmojiGroupDiskCache", "[cpan] get icon path failed. productid and url are null.", null);
            return null;
        }
        if (x8.K0(productId) && x8.K0(url)) {
            m2.e("MicroMsg.EmojiGroupDiskCache", "[cpan] product id and url are null.", null);
            strG = null;
        } else if (x8.K0(url)) {
            byte[] bytes = productId.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            strG = k.g(bytes);
        } else {
            byte[] bytes2 = url.getBytes(wk5.c.f393260a);
            o.f(bytes2, "getBytes(...)");
            strG = k.g(bytes2);
        }
        if (x8.K0(strG)) {
            return null;
        }
        if (x8.K0(productId)) {
            o.d(strG);
            return rootPath.concat(strG);
        }
        return rootPath + productId + '/' + strG;
    }
}
