package i02;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import iw1.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import xu4.r;
import xu4.w;

/* loaded from: classes10.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public static final b f265977d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        oy1.e eVar = (oy1.e) ((e0) n0.c(e0.class));
        boolean z16 = !o.b("0", eVar.Ia("clicfg_fav_use_wcdb2", "0"));
        m2.j("MicroMsg.FavDBProvider", "Use new WCDB: " + z16, null);
        if (z16) {
            w wVar = new w();
            wVar.f427847a = x8.F1(eVar.Ia("clicfg_wcdb2_perfopts_soft_heap_limit", "8388608"), 8388608L);
            wVar.f427848b = x8.D1(eVar.Ia("clicfg_wcdb2_perfopts_checkpoint_foreground", "100"), 100);
            wVar.f427849c = x8.D1(eVar.Ia("clicfg_wcdb2_perfopts_checkpoint_background", "300"), 300);
            wVar.f427850d = o.b("1", eVar.Ia("clicfg_wcdb2_perfopts_close_handles_background", "0"));
            m2.j("MicroMsg.FavDBProvider", "PerformanceOptions: softHeapLimit: " + wVar.f427847a + ", checkpointFg: " + wVar.f427848b + ", checkpointBg: " + wVar.f427849c + ", closeHandle: " + wVar.f427850d, null);
            r.f427841a = wVar;
            Database.setSoftHeapLimit(wVar.f427847a);
            Database.setAutoCheckpointMinFrames(r.f427842b ? wVar.f427849c : wVar.f427848b);
        }
        return Boolean.valueOf(z16);
    }
}
