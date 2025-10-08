package rq0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class ea implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ la f347908d;

    public ea(la laVar) {
        this.f347908d = laVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC$subtitleTipView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        la laVar = this.f347908d;
        js0.m7 m7Var = (js0.m7) laVar.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.c5(m7Var, null), 3, null);
        la.Q3(laVar);
        c5 c5VarW3 = laVar.W3();
        zp0.v0 v0Var = (zp0.v0) ((oh5.n) laVar.f348127y).getValue();
        dq0.f fVar = dq0.f.f215438g;
        HashMap map = new HashMap();
        map.put("KEY_PANEL_ARGS", new zp0.a(fVar, true));
        c5.z4(c5VarW3, v0Var, map, false, kq0.b.f293544e, 4, null);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC$subtitleTipView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
