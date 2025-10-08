package ep0;

import android.view.ViewTreeObserver;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop.CropMaterialTimelineView;

/* loaded from: classes6.dex */
public final class s implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ CropMaterialTimelineView f222625d;

    /* renamed from: e */
    public final /* synthetic */ g0 f222626e;

    /* renamed from: f */
    public final /* synthetic */ pq0.a0 f222627f;

    /* renamed from: g */
    public final /* synthetic */ ClipSegment f222628g;

    public s(CropMaterialTimelineView cropMaterialTimelineView, g0 g0Var, pq0.a0 a0Var, ClipSegment clipSegment) {
        this.f222625d = cropMaterialTimelineView;
        this.f222626e = g0Var;
        this.f222627f = a0Var;
        this.f222628g = clipSegment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        CropMaterialTimelineView cropMaterialTimelineView = this.f222625d;
        cropMaterialTimelineView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f222626e.q4(cropMaterialTimelineView, this.f222627f, this.f222628g);
    }
}
