package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class rg implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ah f103068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f103069e;

    public rg(ah ahVar, MMActivity mMActivity) {
        this.f103068d = ahVar;
        this.f103069e = mMActivity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            this.f103068d.getClass();
            MMActivity mMActivity = this.f103069e;
            g4Var.d(1, mMActivity.getContext().getResources().getColor(R.color.f35373ac), mMActivity.getContext().getResources().getString(R.string.f47617e22));
        }
    }
}
