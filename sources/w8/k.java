package w8;

import android.net.Uri;
import android.os.Handler;
import h9.j0;
import h9.k0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import t8.c0;
import t8.d0;
import t8.e0;
import t8.f0;

/* loaded from: classes15.dex */
public final class k implements f0, x8.m {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f389674a;

    /* renamed from: b, reason: collision with root package name */
    public final g f389675b;

    /* renamed from: c, reason: collision with root package name */
    public final int f389676c;

    /* renamed from: d, reason: collision with root package name */
    public final t8.h f389677d;

    /* renamed from: e, reason: collision with root package name */
    public final j0 f389678e;

    /* renamed from: f, reason: collision with root package name */
    public x8.n f389679f;

    /* renamed from: g, reason: collision with root package name */
    public d0 f389680g;

    static {
        HashSet hashSet = c8.q.f20605a;
        synchronized (c8.q.class) {
            if (c8.q.f20605a.add("goog.exo.hls")) {
                c8.q.f20606b += ", goog.exo.hls";
            }
        }
    }

    public k(Uri uri, h9.j jVar, Handler handler, t8.i iVar) {
        b bVar = new b(jVar);
        x8.g gVar = new x8.g();
        this.f389674a = uri;
        this.f389675b = bVar;
        this.f389676c = 3;
        this.f389678e = gVar;
        this.f389677d = new t8.h(handler, iVar);
    }

    @Override // t8.f0
    public void a() throws IOException {
        x8.n nVar = this.f389679f;
        nVar.f421435n.b();
        x8.a aVar = nVar.f421438q;
        if (aVar != null) {
            x8.i iVar = (x8.i) nVar.f421431g.get(aVar);
            iVar.f421418e.b();
            IOException iOException = iVar.f421426p;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // t8.f0
    public c0 b(e0 e0Var, h9.b bVar) {
        j9.a.a(e0Var.f362130a == 0);
        return new j(this.f389679f, this.f389675b, this.f389676c, this.f389677d, bVar);
    }

    @Override // t8.f0
    public void c(c8.i iVar, boolean z16, d0 d0Var) {
        j9.a.d(this.f389679f == null);
        Uri uri = this.f389674a;
        g gVar = this.f389675b;
        t8.h hVar = this.f389677d;
        int i16 = this.f389676c;
        j0 j0Var = this.f389678e;
        x8.n nVar = new x8.n(uri, gVar, hVar, i16, this, j0Var);
        this.f389679f = nVar;
        this.f389680g = d0Var;
        nVar.f421435n.d(new k0(((b) gVar).f389619a.createDataSource(), uri, 4, j0Var), nVar, i16);
    }

    @Override // t8.f0
    public void d(c0 c0Var) {
        j jVar = (j) c0Var;
        ((ArrayList) jVar.f389660d.f421434m).remove(jVar);
        jVar.f389667n.removeCallbacksAndMessages(null);
        for (o oVar : jVar.f389671r) {
            boolean zC = oVar.f389690m.c(oVar);
            if (oVar.f389699v && !zC) {
                for (t8.k0 k0Var : oVar.f389696s) {
                    k0Var.h();
                }
            }
            oVar.f389695r.removeCallbacksAndMessages(null);
            oVar.f389702y = true;
        }
    }

    @Override // t8.f0
    public void e() {
        x8.n nVar = this.f389679f;
        if (nVar != null) {
            nVar.f421435n.c(null);
            IdentityHashMap identityHashMap = nVar.f421431g;
            Iterator it = identityHashMap.values().iterator();
            while (it.hasNext()) {
                ((x8.i) it.next()).f421418e.c(null);
            }
            nVar.f421432h.removeCallbacksAndMessages(null);
            identityHashMap.clear();
            this.f389679f = null;
        }
        this.f389680g = null;
    }
}
