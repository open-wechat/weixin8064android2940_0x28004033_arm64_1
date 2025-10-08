package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f318650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f318651e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f318652f;

    public w0(u0 u0Var, g1 g1Var, int i16) {
        this.f318650d = u0Var;
        this.f318651e = g1Var;
        this.f318652f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$bindSong$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f318650d.f318597h.setText("");
        g1 g1Var = this.f318651e;
        ArrayList arrayList2 = g1Var.f318174i;
        int i16 = this.f318652f;
        arrayList2.remove(i16);
        int i17 = g1Var.f318180r;
        if (i17 == i16) {
            g1Var.f318180r = -1;
        } else if (i17 > i16) {
            g1Var.f318180r = i17 - 1;
        }
        g1Var.notifyItemRemoved(i16);
        g1Var.notifyItemRangeChanged(i16, g1Var.f318174i.size() - i16, g1Var.f318171f);
        di5.l lVar = g1Var.f318177o;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(g1Var.f318174i.size() - 1));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$bindSong$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
