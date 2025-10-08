package x8;

import android.net.Uri;
import android.os.Handler;
import c8.x;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wcdb.core.Database;
import h9.c0;
import h9.e0;
import h9.i0;
import h9.j0;
import h9.k0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/* loaded from: classes15.dex */
public final class n implements c0 {

    /* renamed from: d, reason: collision with root package name */
    public final w8.g f421428d;

    /* renamed from: e, reason: collision with root package name */
    public final j0 f421429e;

    /* renamed from: f, reason: collision with root package name */
    public final int f421430f;

    /* renamed from: i, reason: collision with root package name */
    public final m f421433i;

    /* renamed from: o, reason: collision with root package name */
    public final t8.h f421436o;

    /* renamed from: p, reason: collision with root package name */
    public b f421437p;

    /* renamed from: q, reason: collision with root package name */
    public a f421438q;

    /* renamed from: r, reason: collision with root package name */
    public d f421439r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f421440s;

    /* renamed from: m, reason: collision with root package name */
    public final List f421434m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final i0 f421435n = new i0("HlsPlaylistTracker:MasterPlaylist");

    /* renamed from: g, reason: collision with root package name */
    public final IdentityHashMap f421431g = new IdentityHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Handler f421432h = new Handler();

    public n(Uri uri, w8.g gVar, t8.h hVar, int i16, m mVar, j0 j0Var) {
        this.f421428d = gVar;
        this.f421436o = hVar;
        this.f421430f = i16;
        this.f421433i = mVar;
        this.f421429e = j0Var;
    }

    @Override // h9.c0
    public int a(e0 e0Var, long j16, long j17, IOException iOException) {
        k0 k0Var = (k0) e0Var;
        boolean z16 = iOException instanceof x;
        this.f421436o.g(k0Var.f259975a, 4, j16, j17, k0Var.f259980f, iOException, z16);
        return z16 ? 3 : 0;
    }

    public d b(a aVar) {
        d dVar;
        IdentityHashMap identityHashMap = this.f421431g;
        d dVar2 = ((i) identityHashMap.get(aVar)).f421420g;
        if (dVar2 != null && aVar != this.f421438q && this.f421437p.f421362c.contains(aVar) && ((dVar = this.f421439r) == null || !dVar.f421385l)) {
            this.f421438q = aVar;
            ((i) identityHashMap.get(aVar)).c();
        }
        return dVar2;
    }

    @Override // h9.c0
    public void d(e0 e0Var, long j16, long j17, boolean z16) {
        k0 k0Var = (k0) e0Var;
        this.f421436o.c(k0Var.f259975a, 4, j16, j17, k0Var.f259980f);
    }

    @Override // h9.c0
    public void o(e0 e0Var, long j16, long j17) {
        k0 k0Var;
        b bVar;
        k0 k0Var2 = (k0) e0Var;
        e eVar = (e) k0Var2.f259978d;
        boolean z16 = eVar instanceof d;
        if (z16) {
            if (((d) eVar).f421385l) {
                t8.h hVar = this.f421436o;
                hVar.getClass();
                hVar.f362143a.post(new t8.g(hVar));
            }
            k0Var = k0Var2;
            List listSingletonList = Collections.singletonList(new a(eVar.f421390a, new Format("0", MimeTypes.APPLICATION_M3U8, null, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Database.DictDefaultMatchValue, null, null, null)));
            List listEmptyList = Collections.emptyList();
            bVar = new b(null, Collections.emptyList(), listSingletonList, listEmptyList, listEmptyList, null, null);
        } else {
            k0Var = k0Var2;
            bVar = (b) eVar;
        }
        this.f421437p = bVar;
        this.f421438q = (a) bVar.f421362c.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(bVar.f421362c);
        arrayList.addAll(bVar.f421363d);
        arrayList.addAll(bVar.f421364e);
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            a aVar = (a) arrayList.get(i16);
            this.f421431g.put(aVar, new i(this, aVar));
        }
        i iVar = (i) this.f421431g.get(this.f421438q);
        if (z16) {
            iVar.e((d) eVar);
        } else {
            iVar.c();
        }
        k0 k0Var3 = k0Var;
        this.f421436o.e(k0Var3.f259975a, 4, j16, j17, k0Var3.f259980f);
    }
}
