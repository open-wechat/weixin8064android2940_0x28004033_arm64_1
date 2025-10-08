package fo2;

import androidx.recyclerview.widget.e2;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;
import s65.o1;

/* loaded from: classes2.dex */
public final class d extends e2 {

    /* renamed from: a */
    public final /* synthetic */ FinderImageBanner f232333a;

    public d(FinderImageBanner finderImageBanner) {
        this.f232333a = finderImageBanner;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        FinderImageBanner finderImageBanner = this.f232333a;
        o1 indicator = finderImageBanner.getIndicator();
        if (indicator != null) {
            indicator.setCount(finderImageBanner.getImageAdapter().getItemCount());
        }
        o1 indicator2 = finderImageBanner.getIndicator();
        if ((indicator2 != null ? indicator2.getF200049i() : 0) > 0) {
            RecyclerHorizontalViewPager mediaView = finderImageBanner.getMediaView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(mediaView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/image/FinderImageBanner$dataObserver$1", "onChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
            mediaView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(mediaView, "com/tencent/mm/plugin/finder/view/image/FinderImageBanner$dataObserver$1", "onChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        FinderImageBanner finderImageBanner = this.f232333a;
        o1 indicator = finderImageBanner.getIndicator();
        if (indicator != null) {
            indicator.setCount(finderImageBanner.getImageAdapter().getItemCount());
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        FinderImageBanner finderImageBanner = this.f232333a;
        o1 indicator = finderImageBanner.getIndicator();
        if (indicator != null) {
            indicator.setCount(finderImageBanner.getImageAdapter().getItemCount());
        }
    }
}
