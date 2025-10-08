package qq;

import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f338846a;

    /* renamed from: b, reason: collision with root package name */
    public final String f338847b;

    /* renamed from: c, reason: collision with root package name */
    public final String f338848c;

    /* renamed from: d, reason: collision with root package name */
    public final String f338849d;

    /* renamed from: e, reason: collision with root package name */
    public final p f338850e;

    public b(String md52, String url, String aesKey, String savingPath, p pVar) {
        o.g(md52, "md5");
        o.g(url, "url");
        o.g(aesKey, "aesKey");
        o.g(savingPath, "savingPath");
        this.f338846a = md52;
        this.f338847b = url;
        this.f338848c = aesKey;
        this.f338849d = savingPath;
        this.f338850e = pVar;
    }

    public final void a() {
        p pVar = this.f338850e;
        if (pVar != null) {
            pVar.invoke(b(), Boolean.FALSE);
        }
    }

    public final String b() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f338846a);
        sb6.append('_');
        byte[] bytes = this.f338847b.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        sb6.append(yj.k.d(bytes));
        return sb6.toString();
    }
}
