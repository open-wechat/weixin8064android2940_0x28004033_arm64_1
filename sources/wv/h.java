package wv;

import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import pe0.k0;

@cv4.b
/* loaded from: classes7.dex */
public final class h extends bv4.w implements k0 {
    public String aa(pe0.k options, iu0.a cdnParams) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(options, "options");
        kotlin.jvm.internal.o.g(cdnParams, "cdnParams");
        String str = options.f326712b + '_' + options.f326711a + '_' + options.f326713c + '_' + options.f326714d + '_' + cdnParams.f272433a + '_' + cdnParams.f272434b + '_' + cdnParams.f272436d + '_' + cdnParams.f272435c;
        try {
            Charset charsetForName = Charset.forName("utf8");
            kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            kotlin.jvm.internal.o.d(strG);
            return strG;
        } catch (Exception unused) {
            Charset charsetDefaultCharset = Charset.defaultCharset();
            kotlin.jvm.internal.o.f(charsetDefaultCharset, "defaultCharset(...)");
            byte[] bytes2 = str.getBytes(charsetDefaultCharset);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            String strG2 = rj.k.g(bytes2);
            kotlin.jvm.internal.o.d(strG2);
            return strG2;
        }
    }

    public pe0.j da() {
        return new pe0.j(ph5.c0.k(pe0.l.class, pe0.r.class, mn1.b.class, pe0.f.class, pe0.w.class, pe0.o.class));
    }
}
