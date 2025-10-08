package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class f0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ Context f124162d;

    /* renamed from: e */
    public final /* synthetic */ h0 f124163e;

    public f0(Context context, h0 h0Var) {
        this.f124162d = context;
        this.f124163e = h0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            Context context = this.f124162d;
            g4Var.d(9, context.getResources().getColor(R.color.ac), context.getResources().getString(R.string.mg1));
            c0 c0Var = j0.f124413a;
            Context context2 = this.f124162d;
            h0 h0Var = this.f124163e;
            if (c0Var.a(context2, h0Var.f124288f, h0Var.f124287e.getUserName(), false, null)) {
                g4Var.d(10, context.getResources().getColor(R.color.ac), context.getResources().getString(R.string.ckg));
            }
        }
    }
}
