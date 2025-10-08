package s72;

import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f353433d;

    public w(d0 d0Var) {
        this.f353433d = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = this.f353433d;
        MaxHeightWxRecyclerView maxHeightWxRecyclerViewN3 = d0Var.N3();
        if (maxHeightWxRecyclerViewN3 != null) {
            r72.d dVar = d0Var.f352872g;
            int itemCount = (dVar != null ? dVar.getItemCount() : 0) - 1;
            if (itemCount < 0) {
                itemCount = 0;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(itemCount));
            Collections.reverse(arrayList);
            ie0.a.d(maxHeightWxRecyclerViewN3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController$dealWithMsgList$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            maxHeightWxRecyclerViewN3.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(maxHeightWxRecyclerViewN3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController$dealWithMsgList$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
