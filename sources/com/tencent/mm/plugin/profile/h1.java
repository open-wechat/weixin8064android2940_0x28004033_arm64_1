package com.tencent.mm.plugin.profile;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class h1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f144624d;

    public h1(Context context) {
        this.f144624d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Context context = this.f144624d;
        g4Var.g(0, context.getResources().getString(R.string.bd7), R.raw.bottomsheet_icon_transmit);
        g4Var.g(1, context.getResources().getString(R.string.f46330sr), R.raw.bottomsheet_icon_moment);
    }
}
