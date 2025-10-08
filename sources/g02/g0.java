package g02;

import android.content.Context;
import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import com.tencent.mm.autogen.mmdata.rpt.FavAddQualityStruct;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import vz1.g2;
import vz1.i3;

/* loaded from: classes13.dex */
public final class g0 extends ug0.g implements i3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        I3();
    }

    @Override // ug0.g
    public void G3() {
        ug0.o service = this.f372752d;
        kotlin.jvm.internal.o.g(service, "service");
        if (!ug0.g.class.isAssignableFrom(f0.class)) {
            throw new IllegalArgumentException(service.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(service.getViewModel(), new ug0.e(service)).a(f0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((LifecycleScope) ((oh5.n) ((f0) ((ug0.g) c1VarA)).f234592h).getValue()).onDestroy();
    }

    public void I3() {
        m2.j("MicroMsg.Fav.FavCheckCdnProxyFSC", "run", null);
        FavAddQualityStruct favAddQualityStructB = g2.f387336a.b();
        if (favAddQualityStructB != null) {
            favAddQualityStructB.f53437k = 1;
        }
        ug0.o service = this.f372752d;
        kotlin.jvm.internal.o.g(service, "service");
        if (!ug0.g.class.isAssignableFrom(f0.class)) {
            throw new IllegalArgumentException(service.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(service.getViewModel(), new ug0.e(service)).a(f0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        f0 f0Var = (f0) ((ug0.g) c1VarA);
        us4.i.d((LifecycleScope) ((oh5.n) f0Var.f234592h).getValue(), null, new c0(f0Var, null), 1, null);
    }
}
