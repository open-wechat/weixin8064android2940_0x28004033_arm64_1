package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class d00 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i00 f106303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rv1 f106304b;

    public d00(i00 i00Var, rv1 rv1Var) {
        this.f106303a = i00Var;
        this.f106304b = rv1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            w62.c cVar = w62.c.f389175a;
            tb2.e eVar = this.f106303a.f106928e;
            rv1 rv1Var = this.f106304b;
            String string = rv1Var.getString(4);
            if (string == null) {
                string = "";
            }
            ym2 ym2VarA = md2.o.a(rv1Var);
            w62.c.c(cVar, eVar, 1, 1, string, 0, ym2VarA != null ? ym2VarA.getString(1) : null, 0, 0, null, 0, o41.a.CTRL_INDEX, null);
        }
    }
}
