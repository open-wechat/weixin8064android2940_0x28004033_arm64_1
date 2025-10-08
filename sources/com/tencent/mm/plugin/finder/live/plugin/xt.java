package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class xt implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f109051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f109052e;

    public xt(bu buVar, int i16) {
        this.f109051d = buVar;
        this.f109052e = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        g4Var.clear();
        bu buVar = this.f109051d;
        Resources resources = buVar.B;
        if (this.f109052e == 3) {
            g4Var.f(buVar.f106168z, resources.getString(R.string.ehz));
        }
        g4Var.f(buVar.f106166y, resources.getString(R.string.f47587dy4));
    }
}
