package i02;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import rg0.j1;
import xu4.r;

/* loaded from: classes4.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public static final c f265978d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str = j1.u().h() + "/enFavorite.db";
        oy1.e eVar = (oy1.e) ((e0) n0.c(e0.class));
        int i16 = o.b(eVar.Ia("clicfg_wcdb2_perfopts_sync_checkpoint", "0"), "1") ? 16 : 0;
        int i17 = o.b(eVar.Ia("clicfg_wcdb2_perfopts_trace_sql", "0"), "1") ? 8 : 0;
        int i18 = i16 | 1 | i17;
        m2.j("MicroMsg.FavDBProvider", "Open enFavorite.db, syncCp: " + i16 + ", trace: " + i17, null);
        return r.a(str, f.f265985a, i18);
    }
}
