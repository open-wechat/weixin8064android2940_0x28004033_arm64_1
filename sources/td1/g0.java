package td1;

import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DragFeatureView f363646d;

    public g0(DragFeatureView dragFeatureView) {
        this.f363646d = dragFeatureView;
    }

    @Override // java.lang.Runnable
    public void run() {
        DragFeatureView dragFeatureView = this.f363646d;
        dragFeatureView.setVisibility(8);
        dragFeatureView.f85860o = null;
        dragFeatureView.B = null;
    }
}
