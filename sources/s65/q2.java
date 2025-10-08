package s65;

import com.tencent.mm.view.MediaBanner;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class q2 extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ MediaBanner f352587a;

    public q2(MediaBanner mediaBanner) {
        this.f352587a = mediaBanner;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        MediaBanner mediaBanner = this.f352587a;
        androidx.recyclerview.widget.c2 adapter = mediaBanner.getAdapter();
        if (adapter != null) {
            mediaBanner.getIndicator().setCount(adapter.getItemCount());
            if (mediaBanner.getIndicator().getF200049i() > 0) {
                RecyclerHorizontalViewPager pagerView = mediaBanner.getPagerView();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(pagerView, arrayList.toArray(), "com/tencent/mm/view/MediaBanner$dataObserver$1", "onChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
                pagerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(pagerView, "com/tencent/mm/view/MediaBanner$dataObserver$1", "onChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        MediaBanner mediaBanner = this.f352587a;
        androidx.recyclerview.widget.c2 adapter = mediaBanner.getAdapter();
        if (adapter != null) {
            mediaBanner.getIndicator().setCount(adapter.getItemCount());
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        MediaBanner mediaBanner = this.f352587a;
        androidx.recyclerview.widget.c2 adapter = mediaBanner.getAdapter();
        if (adapter != null) {
            mediaBanner.getIndicator().setCount(adapter.getItemCount());
        }
    }
}
