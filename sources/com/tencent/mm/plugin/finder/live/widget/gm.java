package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;

/* loaded from: classes3.dex */
public final class gm implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ im f111903d;

    public gm(im imVar) {
        this.f111903d = imVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        di5.l lVar;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        im imVar = this.f111903d;
        ge2.r rVar = (ge2.r) ph5.n0.Y(imVar.f112106j, i16);
        if (rVar == null || (lVar = imVar.f112107k) == null) {
            return;
        }
        lVar.invoke(rVar);
    }
}
