package cc4;

import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackRecyclerView;

/* loaded from: classes13.dex */
public final class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MultiTrackCropView f22881d;

    /* renamed from: e */
    public final /* synthetic */ int f22882e;

    /* renamed from: f */
    public final /* synthetic */ c1 f22883f;

    public m0(MultiTrackCropView multiTrackCropView, int i16, c1 c1Var) {
        this.f22881d = multiTrackCropView;
        this.f22882e = i16;
        this.f22883f = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiTrackCropView multiTrackCropView = this.f22881d;
        MultiTrackRecyclerView multiTrackRecyclerView = multiTrackCropView.f165967d;
        if (multiTrackRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView.U1 = this.f22882e;
        multiTrackCropView.f165969f.v(this.f22883f.f22835i);
    }
}
