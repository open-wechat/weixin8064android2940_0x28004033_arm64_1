package ib1;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.LinkedList;
import org.json.JSONException;
import tq4.lf;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.plugin.appbrand.x {

    /* renamed from: d, reason: collision with root package name */
    public final k6 f269075d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.c0 f269076e;

    /* renamed from: f, reason: collision with root package name */
    public final r61.b f269077f;

    /* renamed from: g, reason: collision with root package name */
    public final SparseIntArray f269078g;

    public a(k6 k6Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var) {
        super(k6Var, c0Var, k6Var.O1);
        this.f269078g = new SparseIntArray();
        this.f269075d = k6Var;
        this.f269076e = c0Var;
        this.f269077f = k6Var.f79154b2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.k
    public void a(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, String str, String str2, int i16, String str3) {
        synchronized (this.f269078g) {
            this.f269078g.delete(i16);
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if ((lf.f366631l || lf.f366630k) && "fail:internal error invalid js component".equals(str3)) {
            throw new ClassCastException(String.format("Mismatch api(%s) component", j0Var.k()));
        }
        this.f269077f.b(i16, str3);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.k
    public boolean c(com.tencent.mm.plugin.appbrand.jsapi.j0 api, String str, String str2, int i16, com.tencent.mm.plugin.appbrand.jsapi.j jVar) throws JSONException {
        r61.b bVar = this.f269077f;
        com.tencent.mm.plugin.appbrand.jsapi.c0 component = this.f269076e;
        String currentUrl = "";
        k6 k6Var = this.f269075d;
        if (k6Var.L1()) {
            try {
                String str3 = k6Var.a0().f72853i;
                boolean z16 = x8.f182599a;
                if (str3 != null) {
                    currentUrl = str3;
                }
            } catch (Exception unused) {
            }
        } else {
            l5 l5VarD0 = k6Var.d0();
            currentUrl = l5VarD0 == null ? null : l5VarD0.getCurrentUrl();
        }
        bVar.getClass();
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(api, "api");
        if (!((HashSet) com.tencent.mm.plugin.appbrand.report.model.e0.f82844a).contains(api.k())) {
            r61.g gVar = (r61.g) bVar.f342748b.f342745a.poll();
            if (gVar == null) {
                gVar = new r61.g();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            gVar.f342765a = component;
            gVar.f342766b = api;
            gVar.f342767c = str;
            gVar.f342768d = jElapsedRealtime;
            gVar.f342769e = currentUrl;
            gVar.f342770f = 0;
            SparseArray sparseArray = bVar.f342747a;
            synchronized (sparseArray) {
                sparseArray.put(i16, gVar);
            }
        }
        com.tencent.mm.plugin.appbrand.jsapi.c0 env = this.f269076e;
        LinkedList linkedList = q1.f269138a;
        kotlin.jvm.internal.o.g(env, "env");
        if (q1.f269138a.contains(api.k()) ? !i9.PaymentAppbrandJsb.l(env.getF139119d(), new p1(jVar, api, env)) : false) {
            return true;
        }
        j jVarB = this.f86857a.b(this.f86859c, api, str, str2, i16, new com.tencent.mm.plugin.appbrand.w(this, jVar, api, str, str2, i16));
        int i17 = jVarB.f269122a;
        if (-2 != i17) {
            if (i17 == 0) {
                return false;
            }
            jVar.b(api.q(jVarB.f269123b, jVarB.f269124c, null));
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.k
    public void d(int i16, String str) {
        this.f269077f.b(i16, str);
    }

    public void f(final String str, final int i16) {
        this.f269076e.getAsyncHandler().post(new Runnable() { // from class: ib1.a$$a
            @Override // java.lang.Runnable
            public final void run() {
                boolean z16;
                a aVar = this.f269079d;
                int i17 = i16;
                String apiName = str;
                synchronized (aVar.f269078g) {
                    z16 = aVar.f269078g.get(i17, 0) == 1;
                }
                HashSet hashSet = tm4.f.f365895a;
                boolean z17 = !z16;
                kotlin.jvm.internal.o.g(apiName, "apiName");
                if (z17 || !tm4.f.f365895a.contains(apiName)) {
                    return;
                }
                tm4.i.f365905a.b("AppBrand-".concat(apiName), "2", "maybe not invoked");
            }
        });
    }

    public boolean g(String apiName, int i16) {
        HashSet hashSet = tm4.f.f365895a;
        kotlin.jvm.internal.o.g(apiName, "apiName");
        if (!tm4.f.f365895a.contains(apiName)) {
            return false;
        }
        synchronized (this.f269078g) {
            this.f269078g.put(i16, 1);
        }
        return true;
    }
}
