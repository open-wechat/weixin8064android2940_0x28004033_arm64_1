package ho1;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.support.CancellationSignal;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class v implements io1.f0 {

    /* renamed from: a */
    public volatile k0 f263734a;

    /* renamed from: c */
    public jo1.f f263736c;

    /* renamed from: f */
    public long f263739f;

    /* renamed from: g */
    public long f263740g;

    /* renamed from: h */
    public long f263741h;

    /* renamed from: i */
    public long f263742i;

    /* renamed from: j */
    public long f263743j;

    /* renamed from: k */
    public long f263744k;

    /* renamed from: o */
    public boolean f263748o;

    /* renamed from: q */
    public final /* synthetic */ f0 f263750q;

    /* renamed from: b */
    public final ArrayList f263735b = new ArrayList();

    /* renamed from: d */
    public final CancellationSignal f263737d = new CancellationSignal();

    /* renamed from: e */
    public final HashSet f263738e = new HashSet();

    /* renamed from: l */
    public String f263745l = "";

    /* renamed from: m */
    public String f263746m = "";

    /* renamed from: n */
    public final AtomicBoolean f263747n = new AtomicBoolean(false);

    /* renamed from: p */
    public final r4 f263749p = r4.E("mmkv_compress_original_media_unfinished", rg0.j1.b().h(), 1);

    public v(f0 f0Var) {
        this.f263750q = f0Var;
    }

    public static /* synthetic */ void d(v vVar, boolean z16, boolean z17, int i16, Object obj) throws NoSuchAlgorithmException {
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        vVar.c(z16, z17);
    }

    public final void a(CancellationSignal cancellationSignal) {
        jo1.f fVar = new jo1.f();
        ((rd5.t0) rd5.t0.f344539d).a(new q(cancellationSignal, fVar, this));
        synchronized (this.f263735b) {
            this.f263735b.add(fVar);
        }
    }

    public final boolean b() {
        boolean z16;
        synchronized (this.f263735b) {
            ArrayList arrayList = this.f263735b;
            z16 = true;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!((Future) it.next()).isDone()) {
                        z16 = false;
                        break;
                    }
                }
            }
        }
        return z16;
    }

    public final void c(boolean z16, boolean z17) throws NoSuchAlgorithmException {
        List listQ0;
        long j16;
        long j17;
        long j18;
        synchronized (this.f263738e) {
            listQ0 = ph5.n0.Q0(this.f263738e);
        }
        boolean zIsCanceled = this.f263737d.isCanceled();
        boolean z18 = z16 && b();
        synchronized (this) {
            long j19 = this.f263740g + this.f263741h;
            j16 = this.f263739f;
            j17 = j19 + j16;
            j18 = ((this.f263744k - this.f263742i) - this.f263743j) + j19;
        }
        if (z16 && !z17) {
            this.f263749p.y("clean_cache_last_clean_size", j16);
        }
        if (z18 && !z17) {
            synchronized (this.f263735b) {
                this.f263735b.clear();
            }
            if (this.f263747n.compareAndSet(false, true)) {
                oh5.l lVarDa = this.f263750q.da();
                String str = (String) lVarDa.f319907d;
                String str2 = (String) lVarDa.f319908e;
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[7];
                lVarArr[0] = new oh5.l("storage_manage_sessionid", this.f263745l);
                lVarArr[1] = new oh5.l("cache_remove_sessionid", this.f263746m);
                lVarArr[2] = new oh5.l("cache_removed_size", Long.valueOf(j17));
                lVarArr[3] = new oh5.l("cache_remove_size", Long.valueOf(this.f263744k));
                lVarArr[4] = new oh5.l("cache_removed_content", str);
                lVarArr[5] = new oh5.l("cache_remove_content", str2);
                lVarArr[6] = new oh5.l("cache_remove_end_type", Integer.valueOf(zIsCanceled ? 2 : this.f263748o ? 1 : 0));
                ((kq1.a) vVar).lc("cache_remove_end", ph5.c1.j(lVarArr), 32903);
                r4 r4VarE = r4.E("mmkv_compress_original_media_unfinished", rg0.j1.b().h(), 1);
                long jP = r4VarE.p("clean_cache_cached_origin_image", 0L);
                long jP2 = r4VarE.p("clean_cache_cached_origin_video", 0L);
                io1.l0 l0Var = io1.l0.f271564a;
                r4 r4Var = io1.l0.f271578o;
                long jP3 = r4Var.p("mmkv_compress_original_media_report_send_img", 0L);
                long jP4 = r4Var.p("mmkv_compress_original_media_report_recv_img", 0L);
                long jP5 = r4Var.p("mmkv_compress_original_media_report_send_video", 0L);
                long jP6 = r4Var.p("mmkv_compress_original_media_report_recv_video", 0L);
                r4Var.d();
                long j26 = jP + jP2 + jP3 + jP4 + jP5 + jP6;
                long j27 = io1.l0.f271575l.getLong("mmkv_compress_original_last_task_start_time", 0L);
                vl1.x.q(36, (j26 <= 0 || j27 <= 0) ? -1L : System.currentTimeMillis() - j27, Long.valueOf(this.f263739f), Long.valueOf(j26), Long.valueOf(jP3), Long.valueOf(jP5), Long.valueOf(jP4 + jP), Long.valueOf(jP6 + jP2));
                r4VarE.C("clean_cache_reported", true);
            }
        }
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            ((o) it.next()).l4(z18, zIsCanceled, j17, j18);
        }
    }

    public final void e() {
        synchronized (this) {
            this.f263747n.set(this.f263749p.h("clean_cache_reported"));
            this.f263739f = this.f263749p.p("clean_cache_last_clean_size", 0L);
            this.f263744k = this.f263749p.p("clean_cache_estimated_size", 0L);
            io1.o0 o0VarH = io1.l0.f271564a.h();
            this.f263740g = o0VarH.f271622b;
            this.f263741h = o0VarH.f271623c;
            this.f263742i = o0VarH.f271624d;
            this.f263743j = o0VarH.f271625e;
            String strS = this.f263749p.s("clean_cache_session_id");
            if (strS == null) {
                strS = "";
            }
            this.f263746m = strS;
            String strS2 = this.f263749p.s("storage_session_id");
            if (strS2 == null) {
                strS2 = "";
            }
            this.f263745l = strS2;
            this.f263748o = false;
        }
        jo1.f fVar = new jo1.f();
        this.f263736c = fVar;
        synchronized (this.f263735b) {
            this.f263735b.add(fVar);
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = io1.l0.f271572i;
        concurrentLinkedDeque.add(this);
        if (io1.l0.f271570g) {
            return;
        }
        concurrentLinkedDeque.remove(this);
        this.f263736c = null;
        fVar.a(oh5.f0.f319900a);
        c(true, true);
    }

    @Override // io1.f0
    public void a(float f16, long j16, long j17, long j18, long j19, long j26, boolean z16) throws InterruptedException, NoSuchAlgorithmException {
        l0.g(2, null, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "progress from CompressOriginalMediaService: compressedSize: " + j16 + ", finished: " + z16, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "CleanPersistOriginalMedia task done.", null);
            jo1.f fVar = this.f263736c;
            if (fVar != null) {
                fVar.a(oh5.f0.f319900a);
            }
            io1.l0 l0Var = io1.l0.f271564a;
            io1.l0.f271572i.remove(this);
            this.f263736c = null;
        }
        synchronized (this) {
            long j27 = j19 - this.f263742i;
            long j28 = j26 - this.f263743j;
            long j29 = j27 + j28;
            this.f263740g = j17;
            this.f263741h = j18;
            this.f263742i = j19;
            this.f263743j = j26;
            k0 k0Var = this.f263734a;
            if (k0Var != null) {
                synchronized (k0Var) {
                    k0Var.f263676c -= j29;
                    k0Var.f263678e -= j29;
                    k0Var.f263683j -= j27;
                    k0Var.f263684k -= j28;
                    if (z16) {
                        k0Var.f263688o = null;
                    }
                }
            }
        }
        c(z16, false);
    }
}
