package od2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class p7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f318466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f318467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y7 f318468f;

    public p7(int i16, sq1 sq1Var, y7 y7Var) {
        this.f318466d = i16;
        this.f318467e = sq1Var;
        this.f318468f = y7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RecyclerView recyclerView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("Top item position ");
        int i16 = this.f318466d;
        sb6.append(i16);
        sb6.append(", name ");
        sq1 sq1Var = this.f318467e;
        sb6.append(sq1Var.f410100o.f412736d.f411871e);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongPlayListAdapter", sb6.toString(), null);
        y7 y7Var = this.f318468f;
        RecyclerView recyclerView2 = y7Var.f318734n;
        RecyclerView.LayoutManager layoutManager = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.w()) : null;
        if (i16 != 0) {
            ((ArrayList) y7Var.f318736p).remove(i16);
            ((ArrayList) y7Var.f318736p).add(0, new j7(k7.f318335e, this.f318467e, null, 4, null));
            y7Var.notifyItemMoved(i16, 0);
            y7Var.notifyItemRangeChanged(0, i16 + 1);
            if (numValueOf != null && numValueOf.intValue() == 0 && (recyclerView = y7Var.f318734n) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$3", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$3", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
            }
            kotlinx.coroutines.x0 x0Var = y7Var.f318735o;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new o7(y7Var, sq1Var, null), 3, null);
            }
            y7 y7Var2 = this.f318468f;
            y7Var2.C(2, f9.f318159h, y7Var2.f318733m, 1, sq1Var.f410100o.f412736d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
