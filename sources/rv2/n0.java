package rv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.widget.GameGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes6.dex */
public class n0 extends RecyclerView {
    public final int U1;
    public final int V1;
    public View W1;
    public k0 X1;
    public boolean Y1;
    public boolean Z1;

    /* renamed from: a2 */
    public final Set f349909a2;

    public n0(Context context, int i16, int i17) {
        super(context, null);
        this.f349909a2 = new HashSet();
        this.U1 = i16;
        this.V1 = i17;
        this.X1 = new k0(this, getContext());
        GameGridLayoutManager gameGridLayoutManager = new GameGridLayoutManager(getContext(), 2, 1, false);
        gameGridLayoutManager.B = new h0(this);
        setLayoutManager(gameGridLayoutManager);
        N(new l0());
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bfv, (ViewGroup) this, false);
        this.W1 = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameHaowanRecycleView", "addLoadMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/game/media/GameHaowanRecycleView", "addLoadMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k0 k0Var = this.X1;
        k0Var.f349867h.add(this.W1);
        setAdapter(this.X1);
    }

    public void f1(LinkedList linkedList, boolean z16, boolean z17) {
        this.Y1 = z16;
        this.Z1 = z17;
        View view = this.W1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameHaowanRecycleView", "hideLoadMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GameHaowanRecycleView", "hideLoadMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k0 k0Var = this.X1;
        LinkedList linkedList2 = k0Var.f349868i;
        linkedList2.clear();
        linkedList2.addAll(linkedList);
        k0Var.notifyDataSetChanged();
    }

    public boolean g1(int i16) {
        int iY = ((LinearLayoutManager) getLayoutManager()).y();
        if (i16 != 0 || !this.Y1 || iY < this.X1.getItemCount() - 2) {
            return false;
        }
        View view = this.W1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameHaowanRecycleView", "showLoadMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GameHaowanRecycleView", "showLoadMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    public void setOnItemClickListener(me1.p pVar) {
        this.X1.f349869m = pVar;
    }
}
