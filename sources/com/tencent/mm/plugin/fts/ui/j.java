package com.tencent.mm.plugin.fts.ui;

import android.os.Looper;
import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class j extends c0 implements is2.j {

    /* renamed from: q */
    public final ws2.a f129785q;

    /* renamed from: r */
    public final q3 f129786r;

    public j(t0 t0Var) {
        super(t0Var);
        this.f129786r = new q3(Looper.getMainLooper());
        this.f129785q = new ws2.a(t0Var.getContext(), this, 0);
    }

    @Override // is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        int iJ = this.f129785q.j(0);
        p(iJ);
        notifyDataSetChanged();
        l(iJ, true);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        return this.f129785q.b(i16);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        this.f129785q.g(this.f129715h, this.f129786r, new HashSet(), 0L);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        return false;
    }
}
