package ch3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f23836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f23837e;

    public i(m mVar, d3 d3Var) {
        this.f23836d = mVar;
        this.f23837e = d3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((RadarViewController) this.f23836d.f23848d).l(this.f23837e);
    }
}
