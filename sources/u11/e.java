package u11;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.appbrand.report.AppBrandRecommendStatObj;
import z30.i;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f368936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f368937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f368938f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandRecommendStatObj f368939g;

    public e(int i16, long j16, long j17, AppBrandRecommendStatObj appBrandRecommendStatObj) {
        this.f368936d = i16;
        this.f368937e = j16;
        this.f368938f = j17;
        this.f368939g = appBrandRecommendStatObj;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f368936d;
        if (i16 != 1) {
            new d(this, i16, this.f368937e, this.f368938f, this.f368939g).j();
            return;
        }
        o oVarA = f.p(i16, this.f368937e, this.f368938f, this.f368939g).a();
        ((i) ((x) n0.c(x.class))).aa(oVarA, new c(this));
    }
}
