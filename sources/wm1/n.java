package wm1;

import android.content.Context;
import android.content.Intent;
import bv4.w;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.cast.service.ScreenCastForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes7.dex */
public final class n extends w implements i {

    /* renamed from: e, reason: collision with root package name */
    public static cn1.o f393561e;

    /* renamed from: d, reason: collision with root package name */
    public final m f393562d = new m(this);

    static {
        new j(null);
    }

    public void aa() {
        a3.f181960a.stopService(new Intent(a3.f181960a, (Class<?>) ScreenCastForegroundService.class));
        if (f393561e == null) {
            f393561e = new cn1.o();
        }
        cn1.o oVar = f393561e;
        if (oVar != null) {
            oVar.d();
        }
    }

    public boolean da() {
        if (f393561e == null) {
            f393561e = new cn1.o();
        }
        cn1.o oVar = f393561e;
        if (oVar != null) {
            return oVar.f25411k;
        }
        return false;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.PluginCast", "happened account release", null);
        x.INSTANCE.a(this.f393562d);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.PluginCast", "happened account release", null);
        aa();
        x.INSTANCE.p(this.f393562d);
    }
}
