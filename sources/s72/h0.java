package s72;

import com.tencent.mm.plugin.finder.live.view.FinderLiveFeedExptCommentRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f352986d;

    public h0(j0 j0Var) {
        this.f352986d = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        od2.i2 i2Var;
        int itemCount;
        FinderLiveFeedExptCommentRecyclerView finderLiveFeedExptCommentRecyclerView;
        j0 j0Var = this.f352986d;
        kotlinx.coroutines.x0 x0Var = j0Var.f369882d.f369888g;
        if (!(x0Var != null && kotlinx.coroutines.y0.h(x0Var)) || (i2Var = j0Var.f353025h) == null || (itemCount = i2Var.getItemCount() - 1) < 0 || (finderLiveFeedExptCommentRecyclerView = j0Var.f353023f) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(itemCount));
        Collections.reverse(arrayList);
        ie0.a.d(finderLiveFeedExptCommentRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentUIController$renderRv$1$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        finderLiveFeedExptCommentRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(finderLiveFeedExptCommentRecyclerView, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentUIController$renderRv$1$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
