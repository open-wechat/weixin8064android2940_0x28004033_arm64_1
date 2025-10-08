package cb1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public class g extends r2 implements f {

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandRuntime f21540e;

    /* renamed from: f, reason: collision with root package name */
    public final w0 f21541f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f21542g;

    /* renamed from: h, reason: collision with root package name */
    public int f21543h = Integer.MIN_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public int f21544i = Integer.MIN_VALUE;

    public g(AppBrandRuntime appBrandRuntime, w0 w0Var) {
        this.f21540e = appBrandRuntime;
        this.f21541f = w0Var;
    }

    @Override // cb1.f
    public w0 a(d dVar, e eVar, String str) {
        int i16 = dVar.f21515d;
        w0 w0VarN = n(eVar, 0);
        final l2 l2Var = (l2) w0VarN;
        l2Var.f21600g = str;
        l2Var.f(dVar.ordinal(), false);
        final int i17 = dVar.f21516e;
        Runnable runnable = new Runnable() { // from class: cb1.l2$$a
            @Override // java.lang.Runnable
            public final void run() {
                Context contextU;
                int i18 = i17;
                l2 l2Var2 = l2Var;
                AppBrandRuntime appBrandRuntime = ((g) l2Var2.f21605o).f21540e;
                try {
                    contextU = appBrandRuntime.d0().getCurrentPage().getCurrentPageView().H.getContext();
                } catch (NullPointerException unused) {
                    contextU = appBrandRuntime.U();
                }
                if (contextU == null) {
                    contextU = com.tencent.mm.sdk.platformtools.a3.f181960a;
                }
                try {
                    Object obj = u3.j.f369215a;
                    l2Var2.c(u3.e.b(contextU, i18));
                } catch (Resources.NotFoundException unused2) {
                    l2Var2.c(null);
                }
            }
        };
        r2 r2Var = l2Var.f21605o;
        r2Var.m(runnable);
        r2Var.m(new o2(l2Var, i16));
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AppBrandCapsuleBarBlinkHelper", "new blinkCapsuleBar", null);
        return w0VarN;
    }

    @Override // cb1.f
    public int d() {
        return this.f21544i;
    }

    @Override // cb1.f
    public void g(String str) {
        LinkedList linkedList = new LinkedList();
        while (true) {
            LinkedList linkedList2 = this.f21662d;
            if (linkedList2.peekFirst() == null) {
                linkedList2.addAll(linkedList);
                return;
            } else if (((l2) linkedList2.peekFirst()).f21600g.equals(str)) {
                linkedList2.remove(linkedList2.peekFirst());
            } else {
                linkedList.addLast((l2) linkedList2.pollFirst());
            }
        }
    }

    @Override // cb1.f
    public w0 h(Map map, e eVar, String str) {
        w0 w0VarN = n(eVar, 1);
        l2 l2Var = (l2) w0VarN;
        l2Var.f21600g = str;
        l2Var.f(((a) map.get("key_type")).ordinal(), true);
        l2Var.e(map);
        return w0VarN;
    }

    @Override // cb1.f
    public w0 i(d dVar) {
        return a(dVar, e.LOW, "");
    }

    @Override // cb1.f
    public int k() {
        return this.f21543h;
    }

    @Override // cb1.g0
    public void m(Runnable runnable) {
        this.f21540e.g1(runnable);
    }

    public final boolean p() {
        AppBrandRuntime appBrandRuntime = this.f21540e;
        return appBrandRuntime == null || appBrandRuntime.q0() || this.f21540e.R || this.f21540e.f70493y == null;
    }
}
