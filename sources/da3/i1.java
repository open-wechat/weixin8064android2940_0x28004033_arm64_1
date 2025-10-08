package da3;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes9.dex */
public final class i1 {

    /* renamed from: a */
    public static final i1 f209471a = new i1();

    public final String a() {
        return rg0.j1.u().e() + "music/cover/";
    }

    public final String b(String str) {
        if (str == null) {
            return "";
        }
        return (a() + "img/") + str + ".p";
    }

    public final String c(String str) throws NoSuchAlgorithmException {
        if (str == null || str.length() == 0) {
            return "";
        }
        String str2 = a() + "video/";
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        if (strG == null) {
            return "";
        }
        return str2 + strG + ".v";
    }
}
