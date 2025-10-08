package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ba implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116626d;

    public ba(lb lbVar) {
        this.f116626d = lbVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            lb lbVar = this.f116626d;
            g4Var.d(CdnLogic.kMediaTypeBeatificFile, lbVar.getResources().getColor(R.color.f35373ac), lbVar.getResources().getString(R.string.eog));
        }
    }
}
