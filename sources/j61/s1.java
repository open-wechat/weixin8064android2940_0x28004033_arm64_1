package j61;

import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f277574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f277576f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f277577g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f277578h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f277579i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t1 f277580m;

    public s1(t1 t1Var, t8 t8Var, int i16, String str, String str2, String str3, String str4) {
        this.f277580m = t1Var;
        this.f277574d = t8Var;
        this.f277575e = i16;
        this.f277576f = str;
        this.f277577g = str2;
        this.f277578h = str3;
        this.f277579i = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var = this.f277574d;
        u2 currentPage = t8Var.getRuntime().d0().getCurrentPage();
        boolean z16 = currentPage instanceof com.tencent.mm.plugin.appbrand.page.x1;
        t1 t1Var = this.f277580m;
        int i16 = this.f277575e;
        if (!z16) {
            t8Var.a(i16, t1Var.o("fail:not TabBar page"));
            return;
        }
        qe1.t tabBar = ((com.tencent.mm.plugin.appbrand.page.x1) currentPage).getTabBar();
        String str = this.f277578h;
        String str2 = this.f277579i;
        String str3 = this.f277576f;
        String str4 = this.f277577g;
        tabBar.getClass();
        tabBar.e(new qe1.g(tabBar, str3, str4, str, str2));
        t8Var.a(i16, t1Var.o("ok"));
    }
}
