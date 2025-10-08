package x8;

import android.os.SystemClock;
import c8.x;
import h9.c0;
import h9.e0;
import h9.i0;
import h9.k0;
import h9.z;
import j9.b0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import w8.o;

/* loaded from: classes15.dex */
public final class i implements c0, Runnable {

    /* renamed from: d */
    public final a f421417d;

    /* renamed from: e */
    public final i0 f421418e = new i0("HlsPlaylistTracker:MediaPlaylist");

    /* renamed from: f */
    public final k0 f421419f;

    /* renamed from: g */
    public d f421420g;

    /* renamed from: h */
    public long f421421h;

    /* renamed from: i */
    public long f421422i;

    /* renamed from: m */
    public long f421423m;

    /* renamed from: n */
    public long f421424n;

    /* renamed from: o */
    public boolean f421425o;

    /* renamed from: p */
    public IOException f421426p;

    /* renamed from: q */
    public final /* synthetic */ n f421427q;

    public i(n nVar, a aVar) {
        this.f421427q = nVar;
        this.f421417d = aVar;
        this.f421419f = new k0(((w8.b) nVar.f421428d).f389619a.createDataSource(), b0.c(nVar.f421437p.f421390a, aVar.f421360a), 4, nVar.f421429e);
    }

    @Override // h9.c0
    public int a(e0 e0Var, long j16, long j17, IOException iOException) {
        int i16;
        k0 k0Var = (k0) e0Var;
        boolean z16 = iOException instanceof x;
        this.f421427q.f421436o.g(k0Var.f259975a, 4, j16, j17, k0Var.f259980f, iOException, z16);
        if (z16) {
            return 3;
        }
        return (iOException instanceof z) && ((i16 = ((z) iOException).f260050d) == 404 || i16 == 410) ? b() : true ? 0 : 2;
    }

    public final boolean b() {
        a aVar;
        boolean z16;
        int iE;
        this.f421424n = SystemClock.elapsedRealtime() + 60000;
        n nVar = this.f421427q;
        ArrayList arrayList = (ArrayList) nVar.f421434m;
        int size = arrayList.size();
        int i16 = 0;
        while (true) {
            aVar = this.f421417d;
            if (i16 >= size) {
                break;
            }
            w8.j jVar = (w8.j) ((j) arrayList.get(i16));
            for (o oVar : jVar.f389671r) {
                w8.f fVar = oVar.f389686f;
                int iA = fVar.f389631f.a(aVar.f421361b);
                if (iA != -1 && (iE = ((g9.e) fVar.f389642q).e(iA)) != -1) {
                    ((g9.e) fVar.f389642q).d(iE, 60000L);
                }
            }
            if (jVar.f389670q != null) {
                jVar.f389668o.d(jVar);
            } else {
                o[] oVarArr = jVar.f389671r;
                for (o oVar2 : oVarArr) {
                    if (!oVar2.f389699v) {
                        oVar2.h(oVar2.E);
                    }
                }
            }
            i16++;
        }
        if (nVar.f421438q == aVar) {
            List list = nVar.f421437p.f421362c;
            int size2 = list.size();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i17 = 0;
            while (true) {
                if (i17 >= size2) {
                    z16 = false;
                    break;
                }
                i iVar = (i) nVar.f421431g.get(list.get(i17));
                if (jElapsedRealtime > iVar.f421424n) {
                    nVar.f421438q = iVar.f421417d;
                    iVar.c();
                    z16 = true;
                    break;
                }
                i17++;
            }
            if (!z16) {
                return true;
            }
        }
        return false;
    }

    public void c() {
        this.f421424n = 0L;
        if (this.f421425o) {
            return;
        }
        i0 i0Var = this.f421418e;
        if (i0Var.a()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = this.f421423m;
        n nVar = this.f421427q;
        if (jElapsedRealtime < j16) {
            this.f421425o = true;
            nVar.f421432h.postDelayed(this, j16 - jElapsedRealtime);
        } else {
            i0Var.d(this.f421419f, this, nVar.f421430f);
        }
    }

    @Override // h9.c0
    public void d(e0 e0Var, long j16, long j17, boolean z16) {
        k0 k0Var = (k0) e0Var;
        this.f421427q.f421436o.c(k0Var.f259975a, 4, j16, j17, k0Var.f259980f);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x027a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(x8.d r51) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.i.e(x8.d):void");
    }

    @Override // h9.c0
    public void o(e0 e0Var, long j16, long j17) {
        k0 k0Var = (k0) e0Var;
        e eVar = (e) k0Var.f259978d;
        if (!(eVar instanceof d)) {
            this.f421426p = new x("Loaded playlist has unexpected type.");
            return;
        }
        d dVar = (d) eVar;
        e(dVar);
        if (dVar.f421385l) {
            t8.h hVar = this.f421427q.f421436o;
            hVar.getClass();
            hVar.f362143a.post(new t8.g(hVar));
        }
        this.f421427q.f421436o.e(k0Var.f259975a, 4, j16, j17, k0Var.f259980f);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f421425o = false;
        this.f421418e.d(this.f421419f, this, this.f421427q.f421430f);
    }
}
