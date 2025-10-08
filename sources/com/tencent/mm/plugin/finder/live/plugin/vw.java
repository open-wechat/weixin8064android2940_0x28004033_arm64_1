package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class vw implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f108775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108776e;

    public vw(yw ywVar, int i16) {
        this.f108775d = ywVar;
        this.f108776e = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        g4Var.clear();
        yw ywVar = this.f108775d;
        Resources resources = ywVar.A;
        if (this.f108776e == 3) {
            g4Var.f(ywVar.f109185y, resources.getString(R.string.ehz));
        }
        g4Var.f(ywVar.f109183x, resources.getString(R.string.f47587dy4));
    }
}
