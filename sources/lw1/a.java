package lw1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import nw1.f;
import oy1.e;
import ym5.l;

/* loaded from: classes8.dex */
public abstract class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public f f301170a;

    /* renamed from: b, reason: collision with root package name */
    public int f301171b = 0;

    public void a(String str) {
        f fVar;
        if (l.e(str) || (fVar = this.f301170a) == null) {
            return;
        }
        fVar.remove(str);
    }

    public void b() {
        this.f301171b = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_edge_computing_cache_storage_mode, 0);
        f fVar = this.f301170a;
        if (fVar != null) {
            fVar.close();
        }
        this.f301170a = null;
        int i16 = this.f301171b;
        if (i16 == 0) {
            this.f301170a = new nw1.e(type());
        } else if (i16 == 1) {
            this.f301170a = new nw1.a(type());
        }
        f fVar2 = this.f301170a;
        if (fVar2 == null) {
            m2.e("EdgeComputingDataCacheBase", "[EdgeComputingDataCacheBase] reset illegal storageMode : " + this.f301171b, null);
        } else {
            fVar2.reset();
            m2.j("EdgeComputingDataCacheBase", "[EdgeComputingDataCacheBase] reset storageMode : " + this.f301171b, null);
        }
    }
}
