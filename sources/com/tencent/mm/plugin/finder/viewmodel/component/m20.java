package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderMixCellUI;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class m20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f127075e;

    public m20(t40 t40Var, TextView textView) {
        this.f127074d = t40Var;
        this.f127075e = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initMixCellView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f127074d;
        t40Var.I3();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MIX_CELL_TIPS_SHOWN_BOOLEAN, Boolean.TRUE);
        this.f127075e.setVisibility(8);
        t40Var.getClass();
        Intent intent = new Intent();
        fz.e(jz.f126821y1, t40Var.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        intent.setClass(t40Var.getActivity(), FinderMixCellUI.class);
        AppCompatActivity activity = t40Var.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "jumpMixCell", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "jumpMixCell", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).qc(t40Var.getActivity(), t40Var.F, t40Var.D, 2L, 10L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initMixCellView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
