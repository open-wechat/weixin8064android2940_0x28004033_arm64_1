package sn2;

import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.plugin.finder.view.base.MediaPlayBanner;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;
import s65.o1;

/* loaded from: classes9.dex */
public final class a extends e2 {

    /* renamed from: a */
    public final /* synthetic */ MediaPlayBanner f357622a;

    public a(MediaPlayBanner mediaPlayBanner) {
        this.f357622a = mediaPlayBanner;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        MediaPlayBanner mediaPlayBanner = this.f357622a;
        c2 adapter = mediaPlayBanner.getAdapter();
        if (adapter != null) {
            o1 indicator = mediaPlayBanner.getIndicator();
            if (indicator != null) {
                indicator.setCount(adapter.getItemCount());
            }
            o1 indicator2 = mediaPlayBanner.getIndicator();
            if ((indicator2 != null ? indicator2.getF200049i() : 0) > 0) {
                RecyclerHorizontalViewPager recyclerView = mediaPlayBanner.getRecyclerView();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/base/MediaPlayBanner$dataObserver$1", "onChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/view/base/MediaPlayBanner$dataObserver$1", "onChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        o1 indicator;
        MediaPlayBanner mediaPlayBanner = this.f357622a;
        c2 adapter = mediaPlayBanner.getAdapter();
        if (adapter == null || (indicator = mediaPlayBanner.getIndicator()) == null) {
            return;
        }
        indicator.setCount(adapter.getItemCount());
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        o1 indicator;
        MediaPlayBanner mediaPlayBanner = this.f357622a;
        c2 adapter = mediaPlayBanner.getAdapter();
        if (adapter == null || (indicator = mediaPlayBanner.getIndicator()) == null) {
            return;
        }
        indicator.setCount(adapter.getItemCount());
    }
}
