package pl5;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f328656a;

    /* renamed from: b, reason: collision with root package name */
    public final String f328657b;

    /* renamed from: c, reason: collision with root package name */
    public final i0 f328658c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f328659d;

    /* renamed from: e, reason: collision with root package name */
    public volatile l f328660e;

    public w0(v0 v0Var) {
        this.f328656a = v0Var.f328639a;
        this.f328657b = v0Var.f328640b;
        h0 h0Var = v0Var.f328641c;
        h0Var.getClass();
        this.f328658c = new i0(h0Var);
        v0Var.getClass();
        byte[] bArr = ql5.e.f338036a;
        Map map = v0Var.f328642d;
        this.f328659d = map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public String a(String str) {
        return this.f328658c.c(str);
    }

    public String toString() {
        return "Request{method=" + this.f328657b + ", url=" + this.f328656a + ", tags=" + this.f328659d + '}';
    }
}
