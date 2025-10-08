package od2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f318039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f318040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f318041f;

    public c1(g1 g1Var, u0 u0Var, int i16) {
        this.f318039d = g1Var;
        this.f318040e = u0Var;
        this.f318041f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$bindSong$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f318040e;
        Context context = u0Var.f318593d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        g1 g1Var = this.f318039d;
        if (g1Var.v(context)) {
            ArrayList arrayList2 = g1Var.f318174i;
            int i16 = this.f318041f;
            ((ee) arrayList2.get(i16)).f334313c = 3;
            g1Var.notifyItemChanged(i16);
            g1Var.f318181s = true;
            if (i16 < g1Var.f318175m) {
                g1Var.f318174i.add(new ee("", 0L, 1, false, false, false, false, null, 0, 504, null));
                di5.l lVar = g1Var.f318177o;
                if (lVar != null) {
                    lVar.invoke(Integer.valueOf(g1Var.f318174i.size() - 1));
                }
                g1Var.notifyItemInserted(g1Var.getItemCount());
                g1Var.notifyItemChanged(g1Var.getItemCount());
                u0Var.f318598i.setVisibility(8);
            } else {
                u0Var.f318598i.setVisibility(0);
                g1Var.getClass();
            }
            di5.l lVar2 = g1Var.f318179q;
            if (lVar2 != null) {
                lVar2.invoke(Integer.valueOf(g1Var.f318174i.size() - 1));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$bindSong$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
