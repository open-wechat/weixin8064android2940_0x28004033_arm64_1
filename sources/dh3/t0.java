package dh3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;
import wq4.n65;

/* loaded from: classes13.dex */
public final class t0 implements gr.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211574a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f211575b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n65 f211576c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ch3.e f211577d;

    public t0(RadarViewController radarViewController, String str, n65 n65Var, ch3.e eVar) {
        this.f211574a = radarViewController;
        this.f211575b = str;
        this.f211576c = n65Var;
        this.f211577d = eVar;
    }

    @Override // gr.j
    public final void a(boolean z16) {
        ch3.e eVar = this.f211577d;
        n65 n65Var = this.f211576c;
        String str = this.f211575b;
        RadarViewController radarViewController = this.f211574a;
        if (!z16) {
            RadarViewController.a(radarViewController, str, n65Var, eVar);
            return;
        }
        ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).fa(radarViewController.getContext(), 1, str, new s0(radarViewController, str, n65Var, eVar));
    }
}
