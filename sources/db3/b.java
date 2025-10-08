package db3;

import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.d3;
import com.tencent.mm.plugin.mv.ui.uic.f3;
import com.tencent.mm.plugin.mv.ui.uic.g3;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f209765d;

    /* renamed from: e */
    public final /* synthetic */ int f209766e;

    /* renamed from: f */
    public final /* synthetic */ xa3.q f209767f;

    /* renamed from: g */
    public final /* synthetic */ s0 f209768g;

    public b(d dVar, int i16, xa3.q qVar, s0 s0Var) {
        this.f209765d = dVar;
        this.f209766e = i16;
        this.f209767f = qVar;
        this.f209768g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d3 d3Var = this.f209765d.f209778e;
        View itemView = this.f209768g.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        f3 f3Var = (f3) d3Var;
        f3Var.getClass();
        xa3.q item = this.f209767f;
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("onRollback: ");
        int i16 = this.f209766e;
        sb6.append(i16);
        m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", sb6.toString(), null);
        h4 h4Var = f3Var.f142309a;
        ArrayList arrayList2 = h4Var.f142347f;
        if (i16 < arrayList2.size()) {
            Object obj = arrayList2.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            xa3.q qVar = (xa3.q) obj;
            qVar.f421953h = item.f421953h;
            item.f421957o = null;
            h4Var.f142346e.set(i16, qVar);
            h4Var.E3().notifyItemChanged(i16);
            h4Var.J3(i16);
        }
        g3 g3Var = h4Var.f142356r;
        if (g3Var != null) {
            bb3.c0 c0Var = (bb3.c0) g3Var;
            if (!c0Var.f14005b.C3()) {
                MusicMvMakerUI.M6(c0Var.f14004a);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
