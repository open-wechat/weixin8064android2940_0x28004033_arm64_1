package rq0;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes6.dex */
public final class m6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w6 f348142d;

    public m6(w6 w6Var) {
        this.f348142d = w6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC$initListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).da();
        mapDa.put("view_id", "mjpublisher_disable_bgm");
        ((kq1.a) vVar).Qb("mjpublisher_disable_bgm", null, mapDa, 6, false);
        po0.l lVar = this.f348142d.C;
        boolean z16 = false;
        if (lVar != null && lVar.f329148c) {
            z16 = true;
        }
        this.f348142d.W3(!z16);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC$initListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
