package com.tencent.mm.plugin.fts;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes9.dex */
public class f0 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f129208d;

    public f0(d0 d0Var) {
        this.f129208d = d0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.i();
        if (x8.q1((Integer) j1.u().d().l(15, null)) != 0) {
            j1.d().s(138, this.f129208d.f129193q);
            this.f129208d.f129186g = true;
            m2.j("MicroMsg.FTS.PluginFTS", "*** User has finished initializing.", null);
            this.f129208d.Mb(2);
        }
    }
}
