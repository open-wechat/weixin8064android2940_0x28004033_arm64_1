package pl5;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class v0 {

    /* renamed from: a */
    public k0 f328639a;

    /* renamed from: b */
    public String f328640b;

    /* renamed from: c */
    public h0 f328641c;

    /* renamed from: d */
    public final Map f328642d;

    public v0() {
        this.f328642d = Collections.emptyMap();
        this.f328640b = "GET";
        this.f328641c = new h0();
    }

    public w0 a() {
        if (this.f328639a != null) {
            return new w0(this);
        }
        throw new IllegalStateException("url == null");
    }

    public v0 b(l lVar) {
        String string = lVar.toString();
        if (string.isEmpty()) {
            this.f328641c.d("Cache-Control");
            return this;
        }
        this.f328641c.e("Cache-Control", string);
        return this;
    }

    public v0 c(String str, y0 y0Var) {
        if (str == null) {
            throw new NullPointerException("method == null");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("method.length() == 0");
        }
        if (y0Var != null && !tl5.h.b(str)) {
            throw new IllegalArgumentException("method " + str + " must not have a request body.");
        }
        if (y0Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }
        this.f328640b = str;
        return this;
    }

    public v0 d(String str) {
        this.f328641c.d(str);
        return this;
    }

    public v0 e(String str) throws NumberFormatException {
        if (str == null) {
            throw new NullPointerException("url == null");
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        j0 j0Var = new j0();
        j0Var.b(null, str);
        f(j0Var.a());
        return this;
    }

    public v0 f(k0 k0Var) {
        if (k0Var == null) {
            throw new NullPointerException("url == null");
        }
        this.f328639a = k0Var;
        return this;
    }

    public v0(w0 w0Var) {
        Map linkedHashMap;
        this.f328642d = Collections.emptyMap();
        this.f328639a = w0Var.f328656a;
        this.f328640b = w0Var.f328657b;
        w0Var.getClass();
        Map map = w0Var.f328659d;
        if (map.isEmpty()) {
            linkedHashMap = Collections.emptyMap();
        } else {
            linkedHashMap = new LinkedHashMap(map);
        }
        this.f328642d = linkedHashMap;
        this.f328641c = w0Var.f328658c.e();
    }
}
