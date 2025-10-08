package vs4;

import com.tencent.mm.booter.r;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a */
    public static boolean f385905a = false;

    /* renamed from: b */
    public static String f385906b = "unknow";

    /* renamed from: c */
    public static d f385907c = null;

    /* renamed from: d */
    public static boolean f385908d = false;

    /* renamed from: e */
    public static boolean f385909e = false;

    /* renamed from: f */
    public static long f385910f = 0;

    /* renamed from: g */
    public static String f385911g = "";

    /* renamed from: h */
    public static volatile b f385912h;

    public static boolean a() {
        if (f385912h == null) {
            return false;
        }
        r rVar = (r) f385912h;
        rVar.getClass();
        try {
            return rVar.f60647a.f60654c.get() != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void b(String str, String str2) {
        d dVar = f385907c;
        if (dVar != null) {
            dVar.b(str, str2);
        }
    }
}
