package da1;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.sdk.platformtools.m2;
import wd1.a2;
import wd1.g1;

/* loaded from: classes8.dex */
public class x implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f209415a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f209416b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f209417c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f209418d;

    public x(f0 f0Var, zc1.e0 e0Var, b bVar, zc1.e0 e0Var2) {
        this.f209418d = f0Var;
        this.f209415a = e0Var;
        this.f209416b = bVar;
        this.f209417c = e0Var2;
    }

    @Override // da1.b
    public void a(WxaPkgLoadProgress wxaPkgLoadProgress) {
        if (m2.g() <= 1) {
            String str = this.f209418d.f209383f.f70470m;
            String str2 = ((ModulePkgInfo) this.f209415a.f443487a).name;
        }
        b bVar = this.f209416b;
        if (bVar != null) {
            bVar.a(wxaPkgLoadProgress);
        }
        k kVar = (k) this.f209417c.f443487a;
        if (kVar != null) {
            int i16 = wxaPkgLoadProgress.f71033d;
            kVar.getClass();
            int iMax = Math.max(Math.min(i16, 100), 0);
            kVar.f209395h = iMax;
            a2 a2Var = kVar.f209393f;
            if (a2Var instanceof g1) {
                ((g1) a2Var).setProgress(iMax);
            }
        }
    }
}
