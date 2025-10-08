package dh3;

import com.tencent.mm.plugin.radar.ui.RadarViewController;
import wq4.n65;

/* loaded from: classes13.dex */
public final class s0 implements gr.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211569a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f211570b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n65 f211571c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ch3.e f211572d;

    public s0(RadarViewController radarViewController, String str, n65 n65Var, ch3.e eVar) {
        this.f211569a = radarViewController;
        this.f211570b = str;
        this.f211571c = n65Var;
        this.f211572d = eVar;
    }

    @Override // gr.i
    public final void a() {
        RadarViewController.a(this.f211569a, this.f211570b, this.f211571c, this.f211572d);
    }
}
