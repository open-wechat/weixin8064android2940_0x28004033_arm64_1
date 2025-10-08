package kb3;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class s extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvTracksEditView f288245d;

    public s(MvTracksEditView mvTracksEditView) {
        this.f288245d = mvTracksEditView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/widget/MvTracksEditView$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        m2.j("MicroMsg.MvTracksEditView", "onScrollStateChanged: newState=" + i16, null);
        if (i16 == 0) {
            int i17 = MvTracksEditView.F;
            MvTracksEditView mvTracksEditView = this.f288245d;
            boolean z16 = true;
            if (!mvTracksEditView.f143202s) {
                if (!(mvTracksEditView.getDraggingIndex() != -1)) {
                    if (!(mvTracksEditView.getSelectedIndex() != -1)) {
                        z16 = false;
                    }
                }
            }
            if (!z16) {
                mvTracksEditView.setVideoProgress(mvTracksEditView.B);
                mvTracksEditView.getVideoProgress();
                u callback = mvTracksEditView.getCallback();
                if (callback != null) {
                    long videoProgress = mvTracksEditView.getVideoProgress();
                    m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "onSeek: " + videoProgress, null);
                    ((eb3.h) callback).f220101g.G3(videoProgress);
                    ca3.t.g().a().c((int) videoProgress);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/widget/MvTracksEditView$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/widget/MvTracksEditView$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i18 = MvTracksEditView.F;
        MvTracksEditView mvTracksEditView = this.f288245d;
        mvTracksEditView.a();
        mvTracksEditView.f143204u.f288196n = mvTracksEditView.B;
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/widget/MvTracksEditView$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
