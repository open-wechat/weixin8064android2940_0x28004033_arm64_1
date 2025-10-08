package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ho implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ so f111994d;

    public ho(so soVar) {
        this.f111994d = soVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            so soVar = this.f111994d;
            g4Var.f(1, soVar.B3().getResources().getString(R.string.f47652e62));
            g4Var.f(2, soVar.B3().getResources().getString(R.string.f47651e61));
            g4Var.f(3, soVar.B3().getResources().getString(R.string.f47654e64));
        }
    }
}
