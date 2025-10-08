package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class pl0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f107868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ul0 f107869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f107870f;

    public pl0(View view, ul0 ul0Var, i iVar) {
        this.f107868d = view;
        this.f107869e = ul0Var;
        this.f107870f = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f107868d;
        View viewFindViewById = view.findViewById(R.id.f41350fm5);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ol0(viewFindViewById, this.f107869e, view, this.f107870f));
    }
}
