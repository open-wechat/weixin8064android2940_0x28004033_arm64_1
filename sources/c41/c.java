package c41;

import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import nt0.i2;

/* loaded from: classes8.dex */
public class c implements w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f19492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f19493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i2 f19495g;

    public c(d dVar, t tVar, boolean z16, int i16, i2 i2Var) {
        this.f19492d = tVar;
        this.f19493e = z16;
        this.f19494f = i16;
        this.f19495g = i2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        this.f19492d.q(this.f19493e).a(this.f19494f);
        this.f19495g.h();
        System.gc();
    }
}
