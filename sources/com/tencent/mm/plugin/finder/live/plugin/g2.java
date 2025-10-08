package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import wq4.j76;

/* loaded from: classes.dex */
public final class g2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106695d;

    public g2(l3 l3Var) {
        this.f106695d = l3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        if (((j76) ((oh5.l) obj).f319907d).getInteger(1) == 15) {
            this.f106695d.M1(false);
        }
    }
}
