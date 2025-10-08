package fl1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ph5.d0;
import ph5.n0;
import sj1.b0;
import wk5.i0;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final y3 f231307a;

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f231308b;

    static {
        r4 r4Var = (r4) ((oh5.n) oh5.h.a(s.f231305d)).getValue();
        kotlin.jvm.internal.o.f(r4Var, "<get-kvUrlQuery>(...)");
        f231307a = new y3(r4Var, 604800L);
        f231308b = oh5.h.a(r.f231304d);
    }

    public static final String a(String str) {
        Uri uri;
        String host;
        try {
            uri = Uri.parse(str);
            host = uri.getHost();
            if (host == null) {
                host = "";
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebPrefetcherUrlQueryManager", e16, "getKey exception", new Object[0]);
        }
        if (!((ArrayList) ((oh5.n) f231308b).getValue()).contains(host)) {
            return "";
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        boolean z16 = true;
        if (host.length() > 0) {
            if (path.length() <= 0) {
                z16 = false;
            }
            if (z16) {
                return host + '/' + path;
            }
        }
        return "";
    }

    public static final String b(String str, b0 b0Var) {
        String url = b0Var.f356750a;
        kotlin.jvm.internal.o.f(url, "url");
        if (!i0.w(url, "http", false)) {
            return "";
        }
        if (!(str.length() > 0)) {
            return "";
        }
        List list = b0Var.f356760k;
        if (list == null || list.isEmpty()) {
            return "";
        }
        List queryList = b0Var.f356760k;
        kotlin.jvm.internal.o.f(queryList, "queryList");
        ArrayList arrayList = new ArrayList(d0.q(queryList, 10));
        Iterator it = queryList.iterator();
        while (it.hasNext()) {
            arrayList.add(URLEncoder.encode((String) it.next()));
        }
        return n0.e0(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public static final String c(String url, HashMap map) {
        String str;
        kotlin.jvm.internal.o.g(url, "url");
        return ((map == null || map.isEmpty()) || (str = (String) map.get(a(url))) == null) ? "" : str;
    }
}
