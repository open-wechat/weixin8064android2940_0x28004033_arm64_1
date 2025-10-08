package sd2;

import android.graphics.Point;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import yc2.p0;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public long f354905a;

    /* renamed from: b, reason: collision with root package name */
    public int f354906b;

    /* renamed from: c, reason: collision with root package name */
    public int f354907c = 1;

    /* renamed from: d, reason: collision with root package name */
    public Point f354908d;

    /* renamed from: e, reason: collision with root package name */
    public long f354909e;

    /* renamed from: f, reason: collision with root package name */
    public long f354910f;

    /* renamed from: g, reason: collision with root package name */
    public long f354911g;

    public final void a(boolean z16) throws JSONException {
        if (k4.f304092a.A1()) {
            return;
        }
        c(z16);
        this.f354905a = 0L;
        this.f354909e = 0L;
        m2.j("Finder.FinderLiveMiniWindowReporter", "exit clickCloseBtn:" + z16, null);
    }

    public final void b() throws JSONException {
        int i16;
        int i17 = 1;
        boolean z16 = this.f354906b == 0;
        Point point = this.f354908d;
        if (point != null) {
            int i18 = point.x;
            int i19 = point.y;
            if (i18 != i19) {
                i16 = i18 > i19 ? 2 : 3;
            }
            i17 = i16;
        }
        ((p0) n0.c(p0.class)).Nc(z16, 1, 0L, i17, this.f354907c, 0L);
    }

    public final void c(boolean z16) throws JSONException {
        if (this.f354905a <= 0) {
            m2.j("Finder.FinderLiveMiniWindowReporter", "reportExit but lastEnterTime <= 0, lastEnterTime:" + this.f354905a, null);
            return;
        }
        int i16 = 1;
        boolean z17 = this.f354906b == 0;
        long jC = kc.c() - this.f354905a;
        Point point = this.f354908d;
        if (point != null) {
            int i17 = point.x;
            int i18 = point.y;
            if (i17 == i18) {
                i16 = 3;
            } else if (i17 > i18) {
                i16 = 2;
            }
        }
        if (this.f354911g > 0) {
            this.f354910f += kc.c() - this.f354911g;
            this.f354911g = kc.c();
        }
        long j16 = jC - this.f354910f;
        ((p0) n0.c(p0.class)).Nc(z17, 2, jC, i16, this.f354907c, j16);
        if (z16) {
            ((p0) n0.c(p0.class)).Nc(z17, 3, jC, i16, this.f354907c, j16);
        }
    }
}
