package ha2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends t2 {

    /* renamed from: d */
    public final /* synthetic */ c f260233d;

    public a(c cVar) {
        this.f260233d = cVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/preview/FinderLiveMicAnchorAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            m2.j("FinderLiveMicAnchorAutoPlayManager", "onScrollStateChanged: SCROLL_STATE_IDLE, checking auto play", null);
            c.a(this.f260233d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/preview/FinderLiveMicAnchorAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/preview/FinderLiveMicAnchorAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/preview/FinderLiveMicAnchorAutoPlayManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
