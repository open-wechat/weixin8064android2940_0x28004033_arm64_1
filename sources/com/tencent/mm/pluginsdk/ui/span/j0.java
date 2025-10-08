package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public class j0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f180775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f180776e;

    public j0(boolean z16, Context context) {
        this.f180775d = z16;
        this.f180776e = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        boolean z16 = this.f180775d;
        Context context = this.f180776e;
        if (z16) {
            g4Var.f(1, context.getString(R.string.b1k));
        }
        g4Var.f(2, context.getString(R.string.b1j));
        g4Var.f(3, context.getString(R.string.b1l));
    }
}
