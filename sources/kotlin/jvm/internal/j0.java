package kotlin.jvm.internal;

/* loaded from: classes14.dex */
public class j0 {
    public ki5.g a(l lVar) {
        return lVar;
    }

    public ki5.d b(Class cls) {
        return new g(cls);
    }

    public ki5.f c(Class cls, String str) {
        return new w(cls, str);
    }

    public ki5.j d(r rVar) {
        return rVar;
    }

    public ki5.l e(t tVar) {
        return tVar;
    }

    public ki5.s f(x xVar) {
        return xVar;
    }

    public ki5.u g(z zVar) {
        return zVar;
    }

    public String h(k kVar) {
        String string = kVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String i(q qVar) {
        return h(qVar);
    }
}
