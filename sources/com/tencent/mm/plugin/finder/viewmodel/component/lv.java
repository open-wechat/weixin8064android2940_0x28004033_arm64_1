package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class lv implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ov f127052d;

    public lv(ov ovVar) {
        this.f127052d = ovVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ov ovVar = this.f127052d;
        ovVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostQualityUIC", "showBottomSheet", null);
        if (np2.c.e(ovVar.getActivity()).length() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostQualityUIC", "showBottomSheet return ,finder account exit", null);
            return;
        }
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(ovVar.getActivity());
        w2Var.f(R.layout.aiu);
        w2Var.f125216f.findViewById(R.id.gqz).setOnClickListener(new nv(w2Var));
        ((ImageView) w2Var.f125216f.findViewById(R.id.f41637gr1)).setImageResource(com.tencent.mm.ui.oj.C() ? R.drawable.cif : R.drawable.cie);
        w2Var.i();
        ovVar.f127325d = null;
    }
}
