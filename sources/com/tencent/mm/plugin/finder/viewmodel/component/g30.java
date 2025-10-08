package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.FinderLikeFeedGridUI;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class g30 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126418d;

    public g30(t40 t40Var) {
        this.f126418d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f126418d;
        t40Var.I3();
        Intent intent = new Intent();
        fz.e(jz.f126821y1, t40Var.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        intent.setClass(t40Var.getActivity(), FinderLikeFeedGridUI.class);
        intent.putExtra("finder_username", np2.c.e(t40Var.getContext()));
        t40Var.getActivity().startActivityForResult(intent, 2);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).qc(t40Var.getActivity(), t40Var.F, t40Var.D, 2L, 2L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : t40Var.f127840e != null ? r0.getInteger(8) : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
