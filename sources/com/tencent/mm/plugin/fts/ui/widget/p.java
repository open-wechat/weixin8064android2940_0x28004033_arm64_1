package com.tencent.mm.plugin.fts.ui.widget;

import java.util.ArrayList;
import tw4.g4;
import tw4.o4;

/* loaded from: classes9.dex */
public final class p implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ts2.f f129968d;

    public p(ts2.f fVar) {
        this.f129968d = fVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        ts2.f fVar = this.f129968d;
        int size = ((ArrayList) fVar.f366805f).size();
        for (int i16 = 0; i16 < size; i16++) {
            ts2.i iVar = (ts2.i) ((ArrayList) fVar.f366805f).get(i16);
            kotlin.jvm.internal.o.d(g4Var);
            g4Var.f(i16, iVar.f366815a);
        }
    }
}
