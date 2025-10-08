package jd4;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nd4.b0;
import vn.v1;
import yc4.v;

/* loaded from: classes13.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final k f279445a;

    /* renamed from: b, reason: collision with root package name */
    public Size f279446b;

    /* renamed from: c, reason: collision with root package name */
    public Size f279447c;

    /* renamed from: d, reason: collision with root package name */
    public int f279448d;

    /* renamed from: e, reason: collision with root package name */
    public int f279449e;

    /* renamed from: f, reason: collision with root package name */
    public long f279450f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f279451g;

    /* renamed from: h, reason: collision with root package name */
    public long f279452h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f279453i;

    /* renamed from: j, reason: collision with root package name */
    public long f279454j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f279455k;

    /* renamed from: l, reason: collision with root package name */
    public int f279456l;

    /* renamed from: m, reason: collision with root package name */
    public int f279457m;

    /* renamed from: n, reason: collision with root package name */
    public int f279458n;

    /* renamed from: o, reason: collision with root package name */
    public final int f279459o;

    public m() {
        k kVar = new k();
        this.f279445a = kVar;
        id4.c.f269441a = new c();
        id4.c.f269442b = new e();
        id4.c.f269443c = new l();
        id4.c.f269444d = new j();
        id4.c.f269445e = new d();
        id4.c.f269446f = new i();
        id4.a.f269420a.add(kVar);
        b0 b0Var = b0.f310384a;
        this.f279459o = 5000;
    }

    public final void a(boolean z16) {
        i iVar = id4.c.f269446f;
        if (iVar != null) {
            if (z16 && iVar.f279400e == 0) {
                long j16 = (v1.f384934b.f384772e != 1 || v.aa().f269434n) ? v.aa().f269437q : v.aa().f269438r;
                if (j16 != 0) {
                    boolean z17 = x8.f182599a;
                    iVar.f279400e = System.currentTimeMillis() - j16;
                    m2.j("MicroMsg.VoIPProfileReport", "local first frame come cost " + iVar.f279400e, null);
                }
            } else if (!z16 && iVar.f279401f == 0 && v.aa().f269438r != 0) {
                long j17 = v.aa().f269438r;
                if (j17 != 0) {
                    boolean z18 = x8.f182599a;
                    iVar.f279401f = System.currentTimeMillis() - j17;
                    m2.j("MicroMsg.VoIPProfileReport", "remote first frame come cost " + iVar.f279401f, null);
                }
            }
        }
        if (z16) {
            if (this.f279451g) {
                this.f279451g = false;
                j jVar = id4.c.f269444d;
                if (jVar != null) {
                    long j18 = this.f279450f;
                    boolean z19 = x8.f182599a;
                    jVar.m(true, System.currentTimeMillis() - j18);
                }
            }
            this.f279456l++;
            boolean z26 = x8.f182599a;
            this.f279450f = System.currentTimeMillis();
        } else {
            if (this.f279453i) {
                this.f279453i = false;
                j jVar2 = id4.c.f269444d;
                if (jVar2 != null) {
                    long j19 = this.f279452h;
                    boolean z27 = x8.f182599a;
                    jVar2.m(false, System.currentTimeMillis() - j19);
                }
            }
            this.f279457m++;
            boolean z28 = x8.f182599a;
            this.f279452h = System.currentTimeMillis();
        }
        j jVar3 = id4.c.f269444d;
        if (jVar3 != null) {
            jVar3.j(z16);
        }
    }

    public final void b(boolean z16, int i16) {
        k kVar = this.f279445a;
        if (z16 && i16 != this.f279448d) {
            this.f279448d = i16;
            kVar.a(29);
        } else {
            if (z16 || this.f279449e == i16) {
                return;
            }
            this.f279449e = i16;
            kVar.a(32);
        }
    }

    public final void c(boolean z16, Size size) {
        kotlin.jvm.internal.o.g(size, "size");
        k kVar = this.f279445a;
        if (z16 && (!kotlin.jvm.internal.o.b(size, this.f279446b) || this.f279446b == null)) {
            this.f279446b = size;
            kVar.a(27);
        } else {
            if (z16) {
                return;
            }
            if (!kotlin.jvm.internal.o.b(size, this.f279447c) || this.f279447c == null) {
                this.f279447c = size;
                kVar.a(30);
            }
        }
    }

    public final void d() {
        kd4.b bVar;
        if (this.f279453i) {
            this.f279453i = false;
            j jVar = id4.c.f269444d;
            if (jVar != null) {
                long j16 = this.f279452h;
                boolean z16 = x8.f182599a;
                jVar.m(false, System.currentTimeMillis() - j16);
            }
        }
        if (this.f279455k) {
            this.f279455k = false;
            d dVar = id4.c.f269445e;
            if (dVar != null) {
                long j17 = this.f279454j;
                boolean z17 = x8.f182599a;
                dVar.b(System.currentTimeMillis() - j17);
            }
        }
        if (this.f279451g) {
            this.f279451g = false;
            j jVar2 = id4.c.f269444d;
            if (jVar2 != null) {
                long j18 = this.f279450f;
                boolean z18 = x8.f182599a;
                jVar2.m(true, System.currentTimeMillis() - j18);
            }
        }
        j jVar3 = id4.c.f269444d;
        if (jVar3 != null) {
            jVar3.j(false);
        }
        j jVar4 = id4.c.f269444d;
        if (jVar4 != null) {
            jVar4.j(true);
        }
        e eVar = id4.c.f269442b;
        if (eVar == null || (bVar = (kd4.b) eVar.f279390a.get(eVar.f279392c)) == null) {
            return;
        }
        bVar.b();
    }
}
