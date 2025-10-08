package xp4;

/* loaded from: classes14.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f426171a = new x();

    static {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImageDownloadUtil", "updateEnableImageBlankReport %b", Boolean.TRUE);
    }

    public final boolean a(int i16) {
        return vj.c.f() && (i16 == 1 || i16 == 3 || i16 == 2);
    }

    public final boolean b(int i16) {
        return i16 == 1;
    }

    public final int c(String str) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        if (d(str)) {
            return 1;
        }
        return !(str == null || str.length() == 0) && kotlin.jvm.internal.o.b(str, "image/webp") ? 2 : 0;
    }

    public final boolean d(String str) {
        return !(str == null || str.length() == 0) && kotlin.jvm.internal.o.b(str, "image/wxpic");
    }
}
