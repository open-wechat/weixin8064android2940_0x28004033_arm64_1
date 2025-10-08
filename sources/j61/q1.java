package j61;

import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f277567d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277568e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f277569f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f277570g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f277571h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f277572i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r1 f277573m;

    public q1(r1 r1Var, t8 t8Var, int i16, String str, int i17, String str2, String str3) {
        this.f277573m = r1Var;
        this.f277567d = t8Var;
        this.f277568e = i16;
        this.f277569f = str;
        this.f277570g = i17;
        this.f277571h = str2;
        this.f277572i = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var = this.f277567d;
        u2 currentPage = t8Var.getRuntime().d0().getCurrentPage();
        boolean z16 = currentPage instanceof com.tencent.mm.plugin.appbrand.page.x1;
        r1 r1Var = this.f277573m;
        int i16 = this.f277568e;
        if (!z16) {
            t8Var.a(i16, r1Var.o("fail:not TabBar page"));
            return;
        }
        qe1.t tabBar = ((com.tencent.mm.plugin.appbrand.page.x1) currentPage).getTabBar();
        qe1.b0 b0Var = tabBar.f336054d;
        o1 o1Var = new o1(this, tabBar);
        String str = this.f277569f;
        int i17 = this.f277570g;
        tabBar.h(this.f277570g, this.f277571h, b0Var.a(str, o1Var, t8Var, i17), tabBar.f336054d.a(this.f277572i, new p1(this, tabBar), t8Var, i17), false);
        t8Var.a(i16, r1Var.o("ok"));
    }
}
