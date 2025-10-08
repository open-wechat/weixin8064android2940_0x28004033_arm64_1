package o10;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

@cv4.b
/* loaded from: classes6.dex */
public final class w extends ug0.o implements q10.r {

    /* renamed from: m, reason: collision with root package name */
    public static boolean f315928m;

    public boolean Ca() {
        boolean zL = qy1.d.g().l("clicfg_android_use_search_global_sug_stick_bottom", false, true, true);
        if (f315928m != zL) {
            m2.j("MicroMsg.FTSSearchFeatureService", "enableSearchGlobalSugStickBottom: " + f315928m + " -> " + zL, null);
            f315928m = zL;
        }
        return f315928m;
    }

    public void Fa(String query, long j16) {
        kotlin.jvm.internal.o.g(query, "query");
        if (!ug0.g.class.isAssignableFrom(ks2.e.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(getViewModel(), new ug0.e(this)).a(ks2.e.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ks2.e eVar = (ks2.e) ((ug0.g) c1VarA);
        com.tencent.mm.plugin.fts.t tVar = ((com.tencent.mm.plugin.fts.d0) n0.c(com.tencent.mm.plugin.fts.d0.class)).f129183d;
        if (tVar != null) {
            tVar.b(65536, new ks2.c(query, j16, eVar));
        }
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(ks2.e.class);
    }
}
