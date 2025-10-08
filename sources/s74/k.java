package s74;

/* loaded from: classes3.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final rj.j f353616a = new mn0.h(10, k.class);

    public static final String a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        byte[] bytes = url.concat("_ting_blur_image").getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        kotlin.jvm.internal.o.f(strG, "getMessageDigest(...)");
        return strG;
    }
}
