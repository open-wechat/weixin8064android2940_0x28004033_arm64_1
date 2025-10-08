package vb1;

import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import ib1.c1;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class z implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f380797a;

    public z(b0 b0Var) {
        this.f380797a = b0Var;
    }

    @Override // ib1.c1
    public jb1.b a() {
        return null;
    }

    @Override // ib1.c1
    public ICommLibReader b() {
        ICommLibReader iCommLibReaderB = p7.b();
        kotlin.jvm.internal.o.f(iCommLibReaderB, "getReader(...)");
        return iCommLibReaderB;
    }

    @Override // ib1.c1
    public r11.b c() {
        return this.f380797a.f380745a.d().getAppState();
    }

    @Override // ib1.c1
    public void d(String str, JSONObject jSONObject) {
    }

    @Override // ib1.c1
    public AppRuntimeApiPermissionBundle e() {
        AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle = this.f380797a.f380745a.e().A.f28833d;
        kotlin.jvm.internal.o.f(appRuntimeApiPermissionBundle, "permissionBundle(...)");
        return appRuntimeApiPermissionBundle;
    }

    @Override // ib1.c1
    public ib1.n f() {
        return null;
    }

    @Override // ib1.c1
    public boolean g() {
        return false;
    }
}
