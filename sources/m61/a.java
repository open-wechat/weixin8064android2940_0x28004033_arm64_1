package m61;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f302756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f302758f;

    public a(b bVar, t8 t8Var, int i16) {
        this.f302758f = bVar;
        this.f302756d = t8Var;
        this.f302757e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        g3 g3VarD0;
        t8 t8Var = this.f302756d;
        b bVar = this.f302758f;
        bVar.getClass();
        try {
            g3VarD0 = t8Var.getRuntime().d0();
        } catch (Throwable unused) {
            g3VarD0 = null;
        }
        int i16 = this.f302757e;
        if (g3VarD0 == null) {
            m2.e("MicroMsg.JsApiHideToast", "hideToast uiThread NULL page", null);
            t8Var.a(i16, bVar.o("fail:page don't exist"));
            return;
        }
        try {
            AppBrandRuntime runtime = t8Var.getRuntime();
            boolean z16 = false;
            if (runtime != null) {
                if (!s4.a()) {
                    throw new RuntimeException("Should be called on main-thread");
                }
                le1.g gVar = (le1.g) runtime.Y(le1.g.class);
                if (gVar != null) {
                    boolean zB = false;
                    while (true) {
                        LinkedList linkedList = gVar.f297956d;
                        if (linkedList.isEmpty()) {
                            break;
                        } else {
                            zB |= ((p5) linkedList.poll()).V.b(false);
                        }
                    }
                    z16 = zB;
                }
            }
            if (z16) {
                t8Var.a(i16, bVar.o("ok"));
            } else {
                t8Var.a(i16, bVar.o("fail:toast can't be found"));
            }
        } catch (Throwable unused2) {
            t8Var.a(i16, bVar.o("fail:internal error"));
        }
    }
}
