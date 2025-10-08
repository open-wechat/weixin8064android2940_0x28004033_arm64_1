package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class s2 extends c0 implements is2.j {

    /* renamed from: q */
    public ws2.z f129848q;

    /* renamed from: r */
    public final q3 f129849r;

    public s2(t0 t0Var, String str, int i16) {
        super(t0Var);
        this.f129849r = new q3();
        ws2.z zVar = new ws2.z(t0Var.getContext(), this, i16);
        this.f129848q = zVar;
        zVar.f416935p = str;
    }

    public void a(is2.k kVar, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSServiceNotifyAdapter", "on data ready, is success: %b", Boolean.valueOf(z16));
        if (z16) {
            p(kVar.j(0));
        } else {
            p(0);
        }
        notifyDataSetChanged();
        l(this.f129714g, true);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        js2.g gVarB = this.f129848q.b(i16);
        if (gVarB != null) {
            gVarB.f283908f = 7;
        }
        return gVarB;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        this.f129848q.g(this.f129715h, this.f129849r, new HashSet(), 0L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSServiceNotifyAdapter", "do search %s", this.f129715h);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        return false;
    }
}
