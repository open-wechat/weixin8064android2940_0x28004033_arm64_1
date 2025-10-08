package iy;

import gf5.v4;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.o;
import ph5.z;
import wk5.c;

/* loaded from: classes6.dex */
public abstract class b {
    public static final String a(v4 v4Var) throws NoSuchAlgorithmException {
        o.g(v4Var, "<this>");
        String str = "brs_article_" + v4Var.getUrl();
        o.g(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(c.f393260a);
        o.f(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        o.d(bArrDigest);
        return z.V(bArrDigest, "", null, null, 0, null, a.f275058d, 30, null);
    }
}
