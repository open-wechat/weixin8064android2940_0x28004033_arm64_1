package r7;

import java.io.IOException;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a */
    public static final l f342891a = new d("null");

    /* renamed from: b */
    public static final l f342892b = new d("true");

    /* renamed from: c */
    public static final l f342893c = new d("false");

    public static l a(String str) {
        if (str == null) {
            throw new NullPointerException("string is null");
        }
        try {
            j jVar = new j(str);
            jVar.d();
            jVar.j();
            l lVarI = jVar.i();
            jVar.j();
            if (jVar.f342913h == -1) {
                return lVarI;
            }
            throw jVar.b("Unexpected character");
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }

    public static l b(String str) {
        return str == null ? f342891a : new k(str);
    }
}
