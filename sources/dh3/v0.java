package dh3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;
import wq4.n65;

/* loaded from: classes13.dex */
public final class v0 implements gr.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f211584b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n65 f211585c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ch3.e f211586d;

    public v0(RadarViewController radarViewController, String str, n65 n65Var, ch3.e eVar) {
        this.f211583a = radarViewController;
        this.f211584b = str;
        this.f211585c = n65Var;
        this.f211586d = eVar;
    }

    @Override // gr.j
    public final void a(boolean z16) {
        ch3.e eVar = this.f211586d;
        n65 n65Var = this.f211585c;
        String str = this.f211584b;
        RadarViewController radarViewController = this.f211583a;
        if (!z16) {
            RadarViewController.d(radarViewController, str, n65Var, eVar);
            return;
        }
        ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).fa(radarViewController.getContext(), 3, str, new u0(radarViewController, str, n65Var, eVar));
    }
}
