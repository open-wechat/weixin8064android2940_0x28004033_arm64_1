package bd2;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f14484d;

    public n(q qVar) {
        this.f14484d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f14484d;
        WxRecyclerView wxRecyclerViewC = qVar.c();
        int i16 = qVar.f14496j;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(wxRecyclerViewC, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$mount$3", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        wxRecyclerViewC.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(wxRecyclerViewC, "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$mount$3", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
