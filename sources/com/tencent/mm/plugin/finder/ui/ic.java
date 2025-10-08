package com.tencent.mm.plugin.finder.ui;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ic implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f121687d;

    public ic(boolean z16) {
        this.f121687d = z16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.a(4000, R.string.f47892f00);
            g4Var.a(4001, R.string.f3d);
            if (this.f121687d) {
                g4Var.a(WearableStatusCodes.DATA_ITEM_TOO_LARGE, R.string.cnt);
            }
        }
    }
}
