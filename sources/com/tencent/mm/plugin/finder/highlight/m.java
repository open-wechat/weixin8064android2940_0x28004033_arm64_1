package com.tencent.mm.plugin.finder.highlight;

import androidx.recyclerview.widget.RecyclerView;
import c75.w0;
import c75.x0;
import c75.y0;
import ph5.c0;

/* loaded from: classes9.dex */
public final class m implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f105613a;

    public m(n nVar) {
        this.f105613a = nVar;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, w0 rvData) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(rvData, "rvData");
        n nVar = this.f105613a;
        nVar.getClass();
        int i16 = 0;
        for (Object obj : rvData.f20470i) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            c75.c cVar = ((x0) obj).f20472a;
            if (cVar instanceof d) {
                nVar.a(((d) cVar).f105592d, "view_exp");
            }
            i16 = i17;
        }
    }
}
