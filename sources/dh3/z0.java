package dh3;

import android.view.View;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import wq4.n65;

/* loaded from: classes13.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f211593e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n65 f211594f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ch3.e f211595g;

    public z0(RadarViewController radarViewController, View view, n65 n65Var, ch3.e eVar) {
        this.f211592d = radarViewController;
        this.f211593e = view;
        this.f211594f = n65Var;
        this.f211595g = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RadarViewController radarViewController = this.f211592d;
        radarViewController.getMemberDetailView().d(this.f211593e, this.f211594f, this.f211595g);
        radarViewController.getWaveView().b();
    }
}
