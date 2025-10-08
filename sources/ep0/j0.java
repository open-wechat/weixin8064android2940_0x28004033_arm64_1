package ep0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop.CropMaterialTimelineView;

/* loaded from: classes12.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropMaterialTimelineView f222601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f222602e;

    public j0(CropMaterialTimelineView cropMaterialTimelineView, double d16) {
        this.f222601d = cropMaterialTimelineView;
        this.f222602e = d16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = CropMaterialTimelineView.A;
        CropMaterialTimelineView cropMaterialTimelineView = this.f222601d;
        qr0.t scrollHelper = cropMaterialTimelineView.getScrollHelper();
        if (scrollHelper != null) {
            scrollHelper.c(this.f222602e);
        }
        cropMaterialTimelineView.j();
    }
}
