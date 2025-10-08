package as2;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8921e;

    public c1(l1 l1Var, int i16) {
        this.f8920d = l1Var;
        this.f8921e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f8920d.f8957n;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(this.f8921e));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/MsgWindow$smoothScrollTo$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow$smoothScrollTo$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
