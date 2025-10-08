package s65;

import com.tencent.mm.view.MediaBanner;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f352617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBanner f352618e;

    public r2(androidx.recyclerview.widget.c2 c2Var, MediaBanner mediaBanner) {
        this.f352617d = c2Var;
        this.f352618e = mediaBanner;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.c2 c2Var = this.f352617d;
        uw4.d dVar = (uw4.d) c2Var;
        int itemCount = dVar.getItemCount() - 1;
        if (itemCount > 0 || itemCount < dVar.f376499d.size()) {
            dVar.f376499d.remove(itemCount);
            dVar.notifyItemRemoved(itemCount);
        }
        MediaBanner mediaBanner = this.f352618e;
        c2Var.registerAdapterDataObserver(mediaBanner.getDataObserver());
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = mediaBanner.pagerView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerHorizontalViewPager, arrayList.toArray(), "com/tencent/mm/view/MediaBanner", "selectViewAt", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerHorizontalViewPager.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerHorizontalViewPager, "com/tencent/mm/view/MediaBanner", "selectViewAt", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerHorizontalViewPager.f1(0, true, true);
        mediaBanner.b();
    }
}
