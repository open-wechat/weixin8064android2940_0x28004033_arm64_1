package ap4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rd5.t0;

/* loaded from: classes7.dex */
public class e implements l, ro4.e {

    /* renamed from: a, reason: collision with root package name */
    public a f8621a;

    /* renamed from: b, reason: collision with root package name */
    public g f8622b;

    /* renamed from: c, reason: collision with root package name */
    public int f8623c;

    /* renamed from: d, reason: collision with root package name */
    public String f8624d;

    /* renamed from: e, reason: collision with root package name */
    public String f8625e;

    /* renamed from: f, reason: collision with root package name */
    public String f8626f;

    /* renamed from: g, reason: collision with root package name */
    public String f8627g;

    /* renamed from: h, reason: collision with root package name */
    public String f8628h;

    /* renamed from: i, reason: collision with root package name */
    public String f8629i;

    /* renamed from: j, reason: collision with root package name */
    public String f8630j;

    /* renamed from: k, reason: collision with root package name */
    public String f8631k;

    /* renamed from: l, reason: collision with root package name */
    public String f8632l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8633m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f8634n = false;

    public final void a(String str, long j16, String str2) {
        a aVar = new a(this);
        aVar.f8603a = str;
        aVar.f8604b = j16;
        aVar.f8606d = 5;
        g gVar = this.f8622b;
        aVar.f8605c = gVar.f8636b;
        aVar.f8612j = this.f8628h;
        aVar.f8613k = str2;
        aVar.f8618p = gVar.f8650p;
        this.f8621a = aVar;
        aVar.b();
    }

    public final void b(int i16, String str) {
        g gVar = this.f8622b;
        boolean z16 = x8.f182599a;
        gVar.f8646l = System.currentTimeMillis();
        g0 g0Var = g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(this.f8622b.f8636b);
        Long lValueOf = Long.valueOf(this.f8622b.f8647m);
        g gVar2 = this.f8622b;
        g0Var.g(20470, true, true, false, numValueOf, lValueOf, Long.valueOf(gVar2.f8646l - gVar2.f8645k), Integer.valueOf(i16), Long.valueOf(this.f8622b.f8648n));
        g0Var.y(1431, 2);
        int i17 = this.f8622b.f8636b;
        if (i17 == 1) {
            g0Var.y(1431, 5);
        } else if (i17 == 2) {
            g0Var.y(1431, 8);
        } else if (i17 == 3) {
            g0Var.y(1431, 11);
            if (this.f8622b.f8647m > 26214400) {
                g0Var.y(1431, 14);
            }
        }
        f fVar = this.f8622b.f8637c;
        if (fVar != null) {
            fVar.a(i16, str);
        }
    }

    public void c(b bVar, String str, int i16) {
        if (bVar.f8606d != 2 || i16 != -100003 || !this.f8633m) {
            b(i16, str);
        } else {
            this.f8633m = false;
            e(2);
        }
    }

    public boolean d(g gVar) {
        if (gVar == null) {
            m2.e("MicroMsg.CGIParallelUploadMgr", "summersafecdn addSendTask task info is null", null);
            return false;
        }
        ((t0) t0.f344539d).h(new d(this, gVar), "MicroMsg.ParallelUpload.ThreadName");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x030b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(int r15) {
        /*
            Method dump skipped, instructions count: 937
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ap4.e.e(int):void");
    }

    public void f() {
        m2.j("MicroMsg.CGIParallelUploadMgr", "quitVideoSendThread", null);
        a aVar = this.f8621a;
        if (aVar != null) {
            aVar.c();
        }
    }
}
