package ch3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f23838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f23839e;

    public j(m mVar, d3 d3Var) {
        this.f23838d = mVar;
        this.f23839e = d3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((RadarViewController) this.f23838d.f23848d).m(this.f23839e);
    }
}
