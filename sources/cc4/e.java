package cc4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.mmsight.segment.EditSliderSeekBar;
import com.tencent.mm.plugin.vlog.ui.thumb.EditFrameListView;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackRecyclerView;

/* loaded from: classes13.dex */
public final class e implements com.tencent.mm.plugin.mmsight.segment.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f22855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f22856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f22857c;

    public e(c1 c1Var, f fVar, boolean z16, boolean z17, h hVar) {
        this.f22855a = c1Var;
        this.f22856b = fVar;
        this.f22857c = hVar;
    }

    public void a(boolean z16) {
        c1 c1Var = this.f22855a;
        c1Var.f22839m = z16;
        c1Var.f22838l = !z16;
        f fVar = this.f22856b;
        fVar.f22860f.a(c1Var, fVar.f22858d, true, true);
        fVar.f22861g.d(fVar.f22860f.getShowWidth() - (fVar.f22859e * 2), fVar.f22860f.getMinWidth(), fVar.f22859e);
        if (z16) {
            fVar.f22861g.f(true, fVar.f22859e + ((int) ((c1Var.f22830d / c1Var.d()) * fVar.f22860f.getTotalFrameWidth())));
            fVar.f22861g.f(false, fVar.f22859e + fVar.f22860f.getFrameWidth());
        } else {
            int iD = (int) (((c1Var.f22831e - c1Var.f22830d) / c1Var.d()) * fVar.f22860f.getTotalFrameWidth());
            fVar.f22861g.f(true, fVar.f22859e);
            fVar.f22861g.f(false, fVar.f22859e + iD);
        }
        EditSliderSeekBar editSliderSeekBar = fVar.f22861g;
        ViewGroup.LayoutParams layoutParams = editSliderSeekBar.getLayoutParams();
        layoutParams.width = fVar.f22860f.getShowWidth();
        editSliderSeekBar.setLayoutParams(layoutParams);
        View view = fVar.itemView;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.width = fVar.f22860f.getValidWidth();
        view.setLayoutParams(layoutParams2);
        EditFrameListView editFrameListView = fVar.f22860f;
        ViewGroup.LayoutParams layoutParams3 = editFrameListView.getLayoutParams();
        layoutParams3.width = fVar.f22860f.getShowWidth();
        editFrameListView.setLayoutParams(layoutParams3);
        fVar.itemView.setLayoutDirection(z16 ? 1 : 0);
        long j16 = c1Var.f22830d;
        c1Var.d();
        fVar.f22860f.getTotalWidth();
        int i16 = fVar.f22859e;
        g gVar = this.f22857c.f22868g;
        if (gVar != null) {
            int adapterPosition = fVar.getAdapterPosition();
            MultiTrackCropView multiTrackCropView = ((f0) gVar).f22863a;
            multiTrackCropView.f165983w = true;
            MultiTrackRecyclerView multiTrackRecyclerView = multiTrackCropView.f165967d;
            if (multiTrackRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            MultiTrackRecyclerView multiTrackRecyclerView2 = multiTrackCropView.f165967d;
            if (multiTrackRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            multiTrackRecyclerView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(multiTrackRecyclerView2.getHeight(), 1073741824));
            MultiTrackRecyclerView multiTrackRecyclerView3 = multiTrackCropView.f165967d;
            if (multiTrackRecyclerView3 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            int width = multiTrackRecyclerView3.getWidth();
            MultiTrackRecyclerView multiTrackRecyclerView4 = multiTrackCropView.f165967d;
            if (multiTrackRecyclerView4 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            multiTrackRecyclerView3.layout(0, 0, width, multiTrackRecyclerView4.getHeight());
            if (z16) {
                int i17 = adapterPosition - 1;
                long j17 = multiTrackCropView.getTrackList().get(adapterPosition).f22831e;
                c0 callback = multiTrackCropView.getCallback();
                if (callback != null) {
                    callback.b(i17, z16, 0L, multiTrackCropView.getTrackList().get(adapterPosition).f22831e);
                    return;
                }
                return;
            }
            int i18 = adapterPosition - 1;
            long j18 = multiTrackCropView.getTrackList().get(adapterPosition).f22830d;
            multiTrackCropView.getTrackList().get(adapterPosition).d();
            c0 callback2 = multiTrackCropView.getCallback();
            if (callback2 != null) {
                callback2.b(i18, z16, multiTrackCropView.getTrackList().get(adapterPosition).f22830d, multiTrackCropView.getTrackList().get(adapterPosition).d());
            }
        }
    }
}
