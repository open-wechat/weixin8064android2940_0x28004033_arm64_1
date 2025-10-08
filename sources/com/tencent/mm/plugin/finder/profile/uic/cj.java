package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import wq4.e54;

/* loaded from: classes2.dex */
public final class cj implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f116669d;

    public cj(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC) {
        this.f116669d = finderProfileTingAudioWithCollectionUIC;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        nj2.b bVar = (nj2.b) holder.f20435i;
        e54 e54Var = new e54();
        e54Var.f397934d = bVar.f311858d.getString(14);
        e54Var.f397941n = 9;
        e54Var.K = true;
        FinderProfileTingAudioWithCollectionUIC.F3(this.f116669d, e54Var);
    }
}
