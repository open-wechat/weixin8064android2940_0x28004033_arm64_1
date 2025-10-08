package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class b5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f97422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97423e;

    public b5(w5 w5Var, c75.s0 s0Var) {
        this.f97422d = w5Var;
        this.f97423e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tn2.n nVar = this.f97422d.f99161e.f100482o;
        if (nVar != null) {
            int height = nVar.s().getRecyclerView().getHeight();
            c75.s0 s0Var = this.f97423e;
            double height2 = (((height - s0Var.itemView.getHeight()) * 0.3d) + s0Var.itemView.getHeight()) - (nVar.q().getHeight() / 2);
            View viewFindViewById = nVar.p().findViewById(R.id.rge);
            if (viewFindViewById != null) {
                viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) height2, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
            }
        }
    }
}
