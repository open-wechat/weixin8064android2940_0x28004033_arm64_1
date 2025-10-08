package td1;

import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f363643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DragFeatureView f363644e;

    public f0(DragFeatureView dragFeatureView, boolean z16) {
        this.f363644e = dragFeatureView;
        this.f363643d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f363643d;
        m2.j("MicroMsg.DragFeatureView", "handleAttachEdge isTop: %b", Boolean.valueOf(z16));
        DragFeatureView dragFeatureView = this.f363644e;
        m2.j("MicroMsg.DragFeatureView", "handleAttachEdge canScroll: %b", Boolean.valueOf(dragFeatureView.getRecyclerView().canScrollVertically(z16 ? -10 : 10)));
        dragFeatureView.getRecyclerView().scrollBy(0, z16 ? -20 : 20);
        dragFeatureView.post(this);
    }
}
