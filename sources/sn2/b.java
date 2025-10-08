package sn2;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.view.base.MediaPlayBanner;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f357623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaPlayBanner f357624e;

    public b(c2 c2Var, MediaPlayBanner mediaPlayBanner) {
        this.f357623d = c2Var;
        this.f357624e = mediaPlayBanner;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uw4.d dVar = (uw4.d) this.f357623d;
        int itemCount = dVar.getItemCount() - 1;
        if (itemCount > 0 || itemCount < dVar.f376499d.size()) {
            dVar.f376499d.remove(itemCount);
            dVar.notifyItemRemoved(itemCount);
        }
        MediaPlayBanner mediaPlayBanner = this.f357624e;
        dVar.registerAdapterDataObserver(mediaPlayBanner.f123868o);
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = mediaPlayBanner.recyclerView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerHorizontalViewPager, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/base/MediaPlayBanner", "selectViewAt", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerHorizontalViewPager.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerHorizontalViewPager, "com/tencent/mm/plugin/finder/view/base/MediaPlayBanner", "selectViewAt", "(IZ)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerHorizontalViewPager.f1(0, true, true);
        MediaPlayBanner.b(mediaPlayBanner, 0L, 1, null);
    }
}
