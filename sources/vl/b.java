package vl;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.cara.CaraCpp;
import com.tencent.wechat.aff.cara.CaraFeatureNativeImplOnLoader;
import com.tencent.wechat.aff.cara.CaraFoundationNativeImplOnLoader;
import qr.t0;
import rd5.u0;
import y20.i;

@cv4.b
/* loaded from: classes14.dex */
public class b extends w implements t0 {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.CaraFeatureService", "CaraFeatureNativeImplOnLoader setup", null);
        CaraFeatureNativeImplOnLoader.getInstance().registerCaraNativeAccountFeatureCenter(am.a.class);
        CaraFeatureNativeImplOnLoader.getInstance().registerCaraNativeFeatureCenter(am.e.class);
        CaraFeatureNativeImplOnLoader.getInstance().registerCaraNativeContactFeatureCenter(am.c.class);
        CaraFeatureNativeImplOnLoader.getInstance().registerCaraNativeLiveFeatureCenter(am.f.class);
        CaraFeatureNativeImplOnLoader.getInstance().registerCaraNativeDiscoverViewFeatureCenter(am.d.class);
        CaraFeatureNativeImplOnLoader.getInstance().registerCaraNativeSessionFeatureCenter(am.g.class);
        m2.j("MicroMsg.CaraFeatureService", "CaraFoundationNativeImplOnLoader setup", null);
        CaraFoundationNativeImplOnLoader.getInstance().registerCaraNativeApp(bm.a.class);
        CaraFoundationNativeImplOnLoader.getInstance().registerCaraNativeDevice(bm.c.class);
        CaraFoundationNativeImplOnLoader.getInstance().registerCaraUserContext(bm.b.class);
        CaraFoundationNativeImplOnLoader.getInstance().registerCaraAndroidSo(bm.d.class);
        if (!wl.a.a()) {
            m2.e("MicroMsg.CaraFeatureService", "CARA CLOSE", null);
            return;
        }
        ((s01.f) ((i) n0.c(i.class))).aa();
        m2.j("MicroMsg.CaraFeatureService", "CaraCpp launch start", null);
        CaraCpp.getInstance().launch();
        m2.j("MicroMsg.CaraFeatureService", "CaraCpp launch finish", null);
        u0 u0Var = rd5.t0.f344539d;
        a aVar = new a(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(aVar, 15000L, null);
    }
}
