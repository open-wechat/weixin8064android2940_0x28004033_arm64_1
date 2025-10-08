package ve1;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.luggage.sdk.jsapi.component.service.z;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJniParams;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.jsruntime.d2;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.vfs.w6;
import fk.q0;
import java.util.List;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.m f381254d;

    /* renamed from: e */
    public final /* synthetic */ List f381255e;

    /* renamed from: f */
    public final /* synthetic */ c0 f381256f;

    /* renamed from: g */
    public final /* synthetic */ q0 f381257g;

    /* renamed from: h */
    public final /* synthetic */ int f381258h;

    /* renamed from: i */
    public final /* synthetic */ boolean f381259i;

    /* renamed from: m */
    public final /* synthetic */ c f381260m;

    public i(c cVar, com.tencent.mm.plugin.appbrand.jsapi.m mVar, List list, c0 c0Var, q0 q0Var, int i16, boolean z16) {
        this.f381260m = cVar;
        this.f381254d = mVar;
        this.f381255e = list;
        this.f381256f = c0Var;
        this.f381257g = q0Var;
        this.f381258h = i16;
        this.f381259i = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar;
        com.tencent.luggage.sdk.jsapi.component.service.e eVar = new com.tencent.luggage.sdk.jsapi.component.service.e(new h(this, this.f381254d));
        AppBrandCommonBindingJniParams appBrandCommonBindingJniParams = new AppBrandCommonBindingJniParams();
        long isolatePtr = ((fk.a) this.f381257g.f230072b).f229916a.getIsolatePtr();
        long ptr = this.f381257g.e().getPtr();
        long uVLoopPtr = ((fk.a) this.f381257g.f230072b).f229916a.getUVLoopPtr();
        ((s) this.f381260m).getClass();
        String strA = d2.a();
        kotlin.jvm.internal.o.f(strA, "retrieve(...)");
        appBrandCommonBindingJniParams.wasmCachePath = strA;
        if (!TextUtils.isEmpty(strA)) {
            appBrandCommonBindingJniParams.wasmCachePath = w6.i(appBrandCommonBindingJniParams.wasmCachePath, true);
        }
        com.tencent.mm.plugin.appbrand.jsapi.m mVar = this.f381254d;
        if ((mVar instanceof x) && (zVar = ((x) mVar).L) != null) {
            appBrandCommonBindingJniParams.wasmOptState = zVar.S();
        }
        eVar.f28912a.notifyCreate(appBrandCommonBindingJniParams);
        eVar.f28912a.notifyBindTo(isolatePtr, ptr, uVLoopPtr);
        if (!(q0.f230070k != null)) {
            eVar.f28912a.notifyBindConsoleTo(isolatePtr, ptr, uVLoopPtr);
        }
        eVar.f28913b.a(((fk.a) this.f381257g.f230072b).f229916a.getIsolatePtr(), this.f381257g.e().getPtr());
        this.f381260m.f381232f.put(this.f381258h, eVar);
        if (!this.f381259i || this.f381260m.f381233g.get()) {
            eVar.f28912a.notifyRuntimeReady(((y) this.f381254d).getAppId(), this.f381260m.m(this.f381254d), this.f381260m.l(this.f381254d));
            return;
        }
        synchronized (this.f381260m.f381234h) {
            SparseArray sparseArray = this.f381260m.f381234h;
            int i16 = this.f381258h;
            sparseArray.put(i16, new k(i16, eVar, this.f381257g, this.f381254d));
        }
    }
}
