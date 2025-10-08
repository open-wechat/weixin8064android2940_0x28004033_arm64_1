package t81;

import android.provider.Settings;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class n extends gi5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f362305b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Object obj, u uVar) {
        super(obj);
        this.f362305b = uVar;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((Boolean) obj).booleanValue();
        u uVar = this.f362305b;
        if (zBooleanValue) {
            if (((Boolean) ((gi5.b) uVar.f362328d).a(uVar, u.f362324m[0])).booleanValue()) {
                AppBrandRuntime appBrandRuntimeA = uVar.a();
                if (appBrandRuntimeA != null) {
                    appBrandRuntimeA.j(25, -1, uVar.f362333i);
                }
                AppBrandRuntime appBrandRuntimeA2 = uVar.a();
                if (appBrandRuntimeA2 != null) {
                    appBrandRuntimeA2.j(24, -1, uVar.f362334j);
                }
                uVar.getClass();
                a3.f181960a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, uVar.f362326b);
                return;
            }
        }
        AppBrandRuntime appBrandRuntimeA3 = uVar.a();
        if (appBrandRuntimeA3 != null) {
            appBrandRuntimeA3.Y0(uVar.f362333i);
        }
        AppBrandRuntime appBrandRuntimeA4 = uVar.a();
        if (appBrandRuntimeA4 != null) {
            appBrandRuntimeA4.Y0(uVar.f362334j);
        }
        uVar.getClass();
        a3.f181960a.getContentResolver().unregisterContentObserver(uVar.f362326b);
    }
}
