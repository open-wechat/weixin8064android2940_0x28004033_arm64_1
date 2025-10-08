package xl1;

import com.tencent.mm.vfs.w6;
import di5.q;
import j65.l;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import ph5.p0;
import rj.k;
import vl1.x;
import wk5.n0;
import wk5.t;

/* loaded from: classes10.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final t f424662a = new t("^[0-9a-f]{3}/([0-9a-f]{32})/[0-9]+/([0-9]+)/([^/]+)$");

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f424663b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f424664c = new HashMap();

    public static final Iterable a(String str, String str2, int[] iArr, q qVar) throws NoSuchAlgorithmException {
        String string;
        HashMap map = f424663b;
        String str3 = "wcf://" + str + '/';
        if (str2 == null) {
            string = str3;
        } else {
            byte[] bytes = str2.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            String strG = k.g(bytes);
            StringBuilder sb6 = new StringBuilder("wcf://");
            sb6.append(str);
            sb6.append('/');
            o.d(strG);
            sb6.append(n0.h0(strG, new ji5.k(0, 2)));
            sb6.append('/');
            sb6.append(strG);
            string = sb6.toString();
        }
        i iVarL = x.f384279a.l();
        o.f(iVarL, "<get-wxFileIndexStorage>(...)");
        Iterable iterableT = w6.t(string, true);
        if (iterableT == null) {
            iterableT = p0.f327427d;
        }
        return new l(iterableT, new a(iVarL, str2, map, str3, qVar, iArr), null, false);
    }

    public static final String b(String str) {
        if (str == null) {
            return null;
        }
        HashMap map = f424663b;
        synchronized (map) {
            String str2 = (String) f424664c.putIfAbsent(str, str);
            if (str2 != null) {
                return str2;
            }
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            String strG = k.g(bytes);
            o.f(strG, "getMessageDigest(...)");
            map.put(strG, str);
            return str;
        }
    }
}
