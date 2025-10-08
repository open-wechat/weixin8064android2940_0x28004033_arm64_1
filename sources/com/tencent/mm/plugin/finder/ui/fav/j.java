package com.tencent.mm.plugin.finder.ui.fav;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f121498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f121499e;

    public j(o oVar, Context context) {
        this.f121498d = oVar;
        this.f121499e = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            int i16 = this.f121498d.f121515n;
            Context context = this.f121499e;
            g4Var.d(i16, context.getResources().getColor(R.color.f35373ac), context.getResources().getString(R.string.f46338t0));
        }
    }
}
