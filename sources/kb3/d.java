package kb3;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: d */
    public static final List f288180d;

    /* renamed from: e */
    public static final int f288181e;

    /* renamed from: f */
    public static final int f288182f;

    /* renamed from: a */
    public int f288183a = 2;

    /* renamed from: b */
    public long f288184b = ((Number) f288180d.get(2)).longValue();

    /* renamed from: c */
    public float f288185c = 1.0f;

    static {
        new c(null);
        f288180d = ph5.c0.i(1000L, 2000L, 3000L, 5000L, 10000L, 15000L, 30000L);
        f288181e = is4.a.b(a3.f181960a, 40);
        f288182f = is4.a.b(a3.f181960a, 80);
    }

    public final void a(long j16) {
        float f16;
        float f17;
        int i16 = j16 < 120000 ? 2 : 3;
        this.f288183a = i16;
        this.f288184b = ((Number) f288180d.get(i16)).longValue();
        int iB = is4.a.b(a3.f181960a, 8);
        if (j16 < 120000) {
            f16 = iB;
            f17 = 2.0f;
        } else if (j16 < 240000) {
            f16 = iB;
            f17 = 1.5f;
        } else {
            f16 = iB;
            f17 = 1.0f;
        }
        this.f288185c = (f16 * f17) / 1000;
    }
}
