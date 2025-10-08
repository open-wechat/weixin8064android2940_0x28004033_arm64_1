package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ad implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f163785d;

    public ad(Context context) {
        this.f163785d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        Context context = this.f163785d;
        g4Var.f(1, is4.a.r(context, R.string.f49113oa3));
        g4Var.f(2, is4.a.r(context, R.string.lp_));
    }
}
