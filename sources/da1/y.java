package da1;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;

/* loaded from: classes8.dex */
public class y implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f209419a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ModulePkgInfo f209420b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f209421c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f209422d;

    public y(f0 f0Var, boolean z16, ModulePkgInfo modulePkgInfo, c cVar) {
        this.f209422d = f0Var;
        this.f209419a = z16;
        this.f209420b = modulePkgInfo;
        this.f209421c = cVar;
    }

    @Override // da1.c
    public void b(f fVar) {
        if (f.OK == fVar && this.f209419a) {
            ModulePkgInfo modulePkgInfo = this.f209420b;
            boolean z16 = modulePkgInfo.independent;
            f0 f0Var = this.f209422d;
            if (!z16) {
                f0Var.j(ModulePkgInfo.MAIN_MODULE_NAME, "options.injectModuleJS");
            }
            f0Var.j(modulePkgInfo.name, "options.injectModuleJS");
        }
        c cVar = this.f209421c;
        if (cVar != null) {
            cVar.b(fVar);
        }
    }
}
