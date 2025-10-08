package dh3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;
import wq4.n65;

/* loaded from: classes13.dex */
public final class u0 implements gr.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f211580b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n65 f211581c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ch3.e f211582d;

    public u0(RadarViewController radarViewController, String str, n65 n65Var, ch3.e eVar) {
        this.f211579a = radarViewController;
        this.f211580b = str;
        this.f211581c = n65Var;
        this.f211582d = eVar;
    }

    @Override // gr.i
    public final void a() {
        RadarViewController.d(this.f211579a, this.f211580b, this.f211581c, this.f211582d);
    }
}
