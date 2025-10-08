package ii3;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.VideoBGMSearchStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import rg0.j1;
import wq4.u64;

/* loaded from: classes12.dex */
public final class v {

    /* renamed from: i, reason: collision with root package name */
    public static v f270415i;

    /* renamed from: b, reason: collision with root package name */
    public int f270418b;

    /* renamed from: c, reason: collision with root package name */
    public long f270419c;

    /* renamed from: d, reason: collision with root package name */
    public long f270420d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f270421e;

    /* renamed from: h, reason: collision with root package name */
    public static final u f270414h = new u(null);

    /* renamed from: j, reason: collision with root package name */
    public static VideoBGMSearchStruct f270416j = new VideoBGMSearchStruct();

    /* renamed from: a, reason: collision with root package name */
    public int f270417a = 3;

    /* renamed from: f, reason: collision with root package name */
    public boolean f270422f = true;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f270423g = new ArrayList();

    public final void a() {
        if (this.f270420d == 0) {
            return;
        }
        u64 u64Var = new u64();
        u64Var.f411367d = this.f270418b;
        if (this.f270421e) {
            u64Var.f411368e = this.f270417a == 4 ? 11 : 5;
        } else {
            u64Var.f411368e = this.f270417a == 4 ? 13 : 7;
        }
        u64Var.f411370g = (int) x8.i1();
        c();
        ArrayList arrayList = this.f270423g;
        arrayList.add(u64Var);
        m2.j("MicroMsg.AudioReporter", "record cancel " + w.a(u64Var), null);
        j1.n().f345592b.g(new ji3.a(this.f270420d, arrayList));
        f270415i = null;
    }

    public final void b() {
        this.f270421e = false;
        u64 u64Var = new u64();
        u64Var.f411367d = this.f270418b;
        u64Var.f411368e = 8;
        u64Var.f411370g = (int) x8.i1();
        this.f270423g.add(u64Var);
        m2.j("MicroMsg.AudioReporter", "record no bgm " + w.a(u64Var), null);
    }

    public final void c() {
        if (this.f270422f) {
            return;
        }
        u64 u64Var = new u64();
        long jCurrentTimeMillis = System.currentTimeMillis();
        u64Var.f411367d = this.f270418b;
        u64Var.f411368e = this.f270417a == 3 ? 1 : 9;
        long j16 = this.f270419c;
        u64Var.f411369f = (int) (jCurrentTimeMillis - j16);
        u64Var.f411370g = (int) (j16 / 1000);
        this.f270423g.add(u64Var);
        this.f270422f = true;
        m2.j("MicroMsg.AudioReporter", "record pause " + w.a(u64Var), null);
    }

    public final void d(int i16, int i17) {
        this.f270418b = i16;
        this.f270419c = System.currentTimeMillis();
        this.f270421e = true;
        this.f270422f = false;
        this.f270417a = i17;
    }

    public final void e() {
        if (this.f270420d == 0) {
            return;
        }
        u64 u64Var = new u64();
        u64Var.f411367d = this.f270418b;
        if (this.f270421e) {
            u64Var.f411368e = this.f270417a == 4 ? 10 : 2;
        } else {
            u64Var.f411368e = this.f270417a == 4 ? 12 : 6;
        }
        u64Var.f411370g = (int) x8.i1();
        c();
        ArrayList arrayList = this.f270423g;
        arrayList.add(u64Var);
        m2.j("MicroMsg.AudioReporter", "record send " + w.a(u64Var), null);
        if (this.f270420d != 0) {
            Context context = a3.f181960a;
            int i16 = w4.y(context) ? 1 : w4.q(context) ? 6 : w4.p(context) ? 5 : w4.o(context) ? 4 : w4.x(w4.i(context)) ? 3 : 2;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[11];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = 1;
            objArr[2] = "";
            objArr[3] = 0L;
            objArr[4] = 0L;
            objArr[5] = "";
            objArr[6] = Long.valueOf(this.f270420d);
            objArr[7] = Integer.valueOf(this.f270421e ? 2 : 1);
            objArr[8] = Integer.valueOf(this.f270418b);
            objArr[9] = "";
            objArr[10] = "";
            g0Var.c(16208, objArr);
        }
        j1.n().f345592b.g(new ji3.a(this.f270420d, arrayList));
        f270415i = null;
    }
}
