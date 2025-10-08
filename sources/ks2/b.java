package ks2;

import bv4.n0;
import com.tencent.mm.modelbase.f;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.t;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.a24;
import wq4.c24;
import wq4.hi4;

/* loaded from: classes6.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f293950a;

    public b(e eVar) {
        this.f293950a = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        f fVar = (f) obj;
        m2.j("MicroMsg.FTSQueryClickRecallPLC", "OnPardusSearchSceneEnd " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c, null);
        int i16 = fVar.f66520a;
        e eVar = this.f293950a;
        if (i16 == 0 && fVar.f66521b == 0) {
            c24 c24Var = (c24) fVar.f66523d;
            a24 a24Var = c24Var != null ? c24Var.f396097d : null;
            hi4 hi4Var = c24Var != null ? c24Var.f396098e : null;
            eVar.getClass();
            m2.j("MicroMsg.FTSQueryClickRecallPLC", "updateRecallDict", null);
            t tVar = ((d0) n0.c(d0.class)).f129183d;
            if (tVar != null) {
                tVar.b(65536, new d(eVar, a24Var, hi4Var));
            }
            eVar.f293965g = (((c24) fVar.f66523d) != null ? r7.f396099f : 0) * 1000;
        }
        eVar.f293966h = null;
        return f0.f319900a;
    }
}
