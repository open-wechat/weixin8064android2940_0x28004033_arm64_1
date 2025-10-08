package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class q implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f127457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Resources f127458e;

    public q(w wVar, Resources resources) {
        this.f127457d = wVar;
        this.f127458e = resources;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            this.f127457d.getClass();
            Resources resources = this.f127458e;
            g4Var.d(10021, resources.getColor(R.color.f35373ac), resources.getString(R.string.f47219cn4));
        }
    }
}
