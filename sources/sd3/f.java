package sd3;

import android.os.Looper;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public class f extends w {

    /* renamed from: e, reason: collision with root package name */
    public vd3.b f354930e;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f354929d = new q3(Looper.getMainLooper());

    /* renamed from: f, reason: collision with root package name */
    public ud3.h f354931f = null;

    /* renamed from: g, reason: collision with root package name */
    public final List f354932g = new ArrayList();

    static {
        com.tencent.mm.wallet_core.a.h("ShowOrdersInfoProcess", e.class);
    }

    public static f aa() {
        return (f) n0.c(f.class);
    }

    public ud3.h da() {
        j1.b().c();
        if (aa().f354931f == null) {
            aa().f354931f = new ud3.h();
        }
        return aa().f354931f;
    }

    public vd3.b fa() {
        j1.b().c();
        if (aa().f354930e == null) {
            f fVarAa = aa();
            j1.i();
            fVarAa.f354930e = new vd3.b(j1.u().f345459f);
        }
        return aa().f354930e;
    }
}
