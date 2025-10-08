package da1;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.pointers.PBool;
import java.util.List;

/* loaded from: classes8.dex */
public class w implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f209409a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PBool f209410b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f209411c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f209412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f209413e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f209414f;

    public w(f0 f0Var, c cVar, PBool pBool, d0 d0Var, zc1.e0 e0Var, zc1.e0 e0Var2) {
        this.f209414f = f0Var;
        this.f209409a = cVar;
        this.f209410b = pBool;
        this.f209411c = d0Var;
        this.f209412d = e0Var;
        this.f209413e = e0Var2;
    }

    @Override // da1.c
    public void a(List list) {
        c cVar = this.f209409a;
        if (cVar != null) {
            cVar.a(list);
        }
    }

    @Override // da1.c
    public void b(f fVar) {
        d0 d0Var;
        this.f209410b.value = true;
        if (f.OK == fVar && (d0Var = this.f209411c) != null && d0Var.f209372b) {
            if (!((ModulePkgInfo) this.f209412d.f443487a).independent) {
                this.f209414f.j(ModulePkgInfo.MAIN_MODULE_NAME, "options.injectModuleJS");
            }
            this.f209414f.j(((ModulePkgInfo) this.f209412d.f443487a).name, "options.injectModuleJS");
        }
        this.f209414f.f209383f.g1(new v(this));
        c cVar = this.f209409a;
        if (cVar != null) {
            cVar.b(fVar);
        }
    }
}
