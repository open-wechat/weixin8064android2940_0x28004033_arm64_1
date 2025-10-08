package ox0;

import java.util.Locale;

/* loaded from: classes4.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f322901a = new j1();

    /* renamed from: b, reason: collision with root package name */
    public static ru0.c f322902b;

    public static /* synthetic */ void b(j1 j1Var, String str, String str2, int i16, di5.l lVar, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            str2 = "wgs84";
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            lVar = g1.f322879d;
        }
        j1Var.a(str, str2, i16, lVar);
    }

    public final void a(String talkUsername, String locationType, int i16, di5.l successCallback) {
        kotlin.jvm.internal.o.g(talkUsername, "talkUsername");
        kotlin.jvm.internal.o.g(locationType, "locationType");
        kotlin.jvm.internal.o.g(successCallback, "successCallback");
        String lowerCase = locationType.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        boolean zB = kotlin.jvm.internal.o.b(lowerCase, "wgs84");
        if (f322902b == null) {
            f322902b = new i1(talkUsername, zB, i16, successCallback);
        }
        if (zB) {
            ru0.p.d().i(f322902b, false);
        } else {
            ru0.p.d().h(f322902b, false);
        }
    }
}
