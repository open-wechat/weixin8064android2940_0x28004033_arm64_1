package cc4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class u0 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f22903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TrackCropView f22904e;

    public u0(TrackCropView trackCropView) {
        this.f22904e = trackCropView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/thumb/TrackCropView$onFinishInflate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        TrackCropView trackCropView = this.f22904e;
        m2.j(trackCropView.f165997d, "onScrollStateChanged: " + i16, null);
        if (i16 == 0) {
            TrackCropView.a(trackCropView);
            m2.j(trackCropView.f165997d, "onScrollStateChanged: " + trackCropView.f166006p + ", " + trackCropView.f166007q, null);
            t0 callback = trackCropView.getCallback();
            if (callback != null) {
                callback.b(trackCropView.f166006p, trackCropView.f166007q);
            }
            trackCropView.getClass();
            this.f22903d = false;
        } else if (i16 == 1) {
            if (!this.f22903d) {
                trackCropView.setDragCnt(trackCropView.getDragCnt() + 1);
            }
            this.f22903d = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/thumb/TrackCropView$onFinishInflate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/thumb/TrackCropView$onFinishInflate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        TrackCropView trackCropView = this.f22904e;
        TrackCropView.a(trackCropView);
        m2.j(trackCropView.f165997d, "onScroll: range: " + trackCropView.f166006p + ", " + trackCropView.f166007q, null);
        t0 callback = trackCropView.getCallback();
        if (callback != null) {
            callback.seekTo(trackCropView.f166006p);
        }
        trackCropView.setProgress(trackCropView.f166006p);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/thumb/TrackCropView$onFinishInflate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
