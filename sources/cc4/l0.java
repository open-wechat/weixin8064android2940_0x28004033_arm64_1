package cc4;

import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackRecyclerView;

/* loaded from: classes13.dex */
public final class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MultiTrackCropView f22879d;

    public l0(MultiTrackCropView multiTrackCropView) {
        this.f22879d = multiTrackCropView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiTrackCropView multiTrackCropView = this.f22879d;
        MultiTrackRecyclerView multiTrackRecyclerView = multiTrackCropView.f165967d;
        if (multiTrackRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        if (multiTrackRecyclerView.getWidth() <= 0) {
            MultiTrackRecyclerView multiTrackRecyclerView2 = multiTrackCropView.f165967d;
            if (multiTrackRecyclerView2 != null) {
                multiTrackRecyclerView2.post(multiTrackCropView.C);
                return;
            } else {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
        }
        multiTrackCropView.c(true);
        multiTrackCropView.f165973m = multiTrackCropView.f165984x / 2;
        c1 c1Var = multiTrackCropView.A;
        c1Var.f22835i = -2;
        MultiTrackRecyclerView multiTrackRecyclerView3 = multiTrackCropView.f165967d;
        if (multiTrackRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        c1Var.f22829c = multiTrackRecyclerView3.getWidth();
        c1 c1Var2 = multiTrackCropView.B;
        c1Var2.f22835i = -3;
        MultiTrackRecyclerView multiTrackRecyclerView4 = multiTrackCropView.f165967d;
        if (multiTrackRecyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        c1Var2.f22829c = multiTrackRecyclerView4.getWidth();
        multiTrackCropView.getTrackList().add(0, multiTrackCropView.A);
        multiTrackCropView.getTrackList().add(multiTrackCropView.B);
        multiTrackCropView.f165969f.v(-1);
        MultiTrackRecyclerView multiTrackRecyclerView5 = multiTrackCropView.f165967d;
        if (multiTrackRecyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView5.U1 = -1;
        multiTrackCropView.f165969f.w(multiTrackCropView.getTrackList());
        multiTrackCropView.f165969f.notifyDataSetChanged();
        MultiTrackRecyclerView multiTrackRecyclerView6 = multiTrackCropView.f165967d;
        if (multiTrackRecyclerView6 != null) {
            multiTrackRecyclerView6.post(new k0(multiTrackCropView));
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }
}
