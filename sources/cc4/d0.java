package cc4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class d0 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ MultiTrackCropView f22854d;

    public d0(MultiTrackCropView multiTrackCropView) {
        this.f22854d = multiTrackCropView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView$onFinishInflate$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        m2.j("MicroMsg.MultiTrackCropView", "onScrollStateChanged: " + i16, null);
        if (i16 == 0) {
            MultiTrackCropView multiTrackCropView = this.f22854d;
            if (multiTrackCropView.f165982v) {
                m2.j("MicroMsg.MultiTrackCropView", "onScrollStateChanged: SCROLL_STATE_IDLE", null);
                multiTrackCropView.f165982v = false;
                multiTrackCropView.f165981u = true;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView$onFinishInflate$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView$onFinishInflate$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        MultiTrackCropView multiTrackCropView = this.f22854d;
        multiTrackCropView.f165976p = multiTrackCropView.f165976p + i16;
        if (!multiTrackCropView.f165981u && !multiTrackCropView.f165978r && !multiTrackCropView.f165983w) {
            long j16 = multiTrackCropView.f165975o;
            long j17 = multiTrackCropView.f165974n;
            long j18 = (((j16 - j17) * (r9 - multiTrackCropView.f165973m)) / multiTrackCropView.f165972i) + j17;
            c0 callback = multiTrackCropView.getCallback();
            if (callback != null) {
                callback.seekTo(j18);
            }
        }
        if (!multiTrackCropView.f165983w) {
            MultiTrackCropView.a(multiTrackCropView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/thumb/MultiTrackCropView$onFinishInflate$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
