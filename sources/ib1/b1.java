package ib1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b1 implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandRuntime f269083a;

    public b1(AppBrandRuntime appBrandRuntime) {
        Objects.requireNonNull(appBrandRuntime);
        this.f269083a = appBrandRuntime;
    }

    @Override // ib1.c1
    public jb1.b a() {
        return (jb1.b) this.f269083a.T(jb1.b.class, false);
    }

    @Override // ib1.c1
    public ICommLibReader b() {
        ICommLibReader iCommLibReader = (ICommLibReader) this.f269083a.i1(ICommLibReader.class);
        Objects.requireNonNull(iCommLibReader);
        return iCommLibReader;
    }

    @Override // ib1.c1
    public r11.b c() {
        return this.f269083a.M.b();
    }

    @Override // ib1.c1
    public void d(String str, JSONObject jSONObject) {
        AppBrandRuntime appBrandRuntime = this.f269083a;
        if (appBrandRuntime.g0() != null) {
            appBrandRuntime.g0().e(str, jSONObject.toString(), 0);
        }
    }

    @Override // ib1.c1
    public AppRuntimeApiPermissionBundle e() {
        return (AppRuntimeApiPermissionBundle) this.f269083a.T(AppRuntimeApiPermissionBundle.class, false);
    }

    @Override // ib1.c1
    public n f() {
        return (n) this.f269083a.T(n.class, false);
    }

    @Override // ib1.c1
    public boolean g() {
        r11.f0 f0Var = this.f269083a.M.f341413a;
        int iOrdinal = f0Var.u().ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            return false;
        }
        return ((Boolean) new r11.p(f0Var, 1000L, Boolean.FALSE).a(new q3(f0Var.f255857e.getLooper()))).booleanValue();
    }
}
