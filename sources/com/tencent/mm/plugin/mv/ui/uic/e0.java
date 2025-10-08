package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.MusicMvCommentFooter;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f142290d;

    public e0(k0 k0Var) {
        this.f142290d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvCommentUIC$bindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f142290d;
        com.tencent.mm.sdk.platformtools.m2.j(k0Var.f142418d, "click comment input", null);
        k0Var.f142426o = true;
        View view2 = k0Var.f142422h;
        if (view2 != null) {
            m8 m8Var = k0Var.f142425n;
            m8Var.a(view2);
            m8Var.b(ph5.z.y0(new Integer[]{Integer.valueOf(R.id.bpc), Integer.valueOf(R.id.blj), Integer.valueOf(R.id.gyy), Integer.valueOf(R.id.j7o), Integer.valueOf(R.id.os8)}));
        }
        k0Var.D3().setVisibility(0);
        ((MusicMvCommentFooter) ((oh5.n) k0Var.f142420f).getValue()).setVisibility(0);
        k0Var.D3().setAlpha(0.0f);
        k0Var.D3().animate().alpha(1.0f).setDuration(200L).start();
        View view3 = k0Var.f142424m;
        ViewGroup viewGroup = (ViewGroup) (view3 != null ? view3.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView(k0Var.f142424m);
        }
        ((ViewGroup) ((oh5.n) k0Var.f142421g).getValue()).addView(k0Var.f142424m);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvCommentUIC$bindView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
