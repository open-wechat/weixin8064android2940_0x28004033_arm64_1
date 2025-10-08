package da1;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;

/* loaded from: classes8.dex */
public class e implements g {
    @Override // da1.g
    public void a(String str, c cVar, b bVar, boolean z16) {
        c(str, cVar);
    }

    @Override // da1.g
    public a b() {
        return new d(this);
    }

    @Override // da1.g
    public void c(String str, c cVar) {
        if (cVar != null) {
            cVar.b(f.OK);
        }
    }

    @Override // da1.g
    public String d(String str) {
        return ModulePkgInfo.MAIN_MODULE_NAME;
    }

    @Override // da1.g
    public boolean e() {
        return false;
    }
}
