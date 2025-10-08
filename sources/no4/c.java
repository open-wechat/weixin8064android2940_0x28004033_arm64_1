package no4;

import java.util.ArrayList;
import java.util.List;
import ql3.f;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f313041a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final List f313042b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final List f313043c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static boolean f313044d;

    public static void a(c cVar, long j16, long j17, long j18, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            j18 = 1;
        }
        long j19 = j18;
        cVar.getClass();
        if (f313044d) {
            f.INSTANCE.t(j16, j17, j19);
        } else {
            ((ArrayList) f313042b).add(new long[]{j16, j17, j19});
        }
    }
}
