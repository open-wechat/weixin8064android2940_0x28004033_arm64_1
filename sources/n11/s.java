package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.g37;
import wq4.s27;

/* loaded from: classes4.dex */
public final class s extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        g37 g37Var = (g37) obj;
        q11.j jVar = (q11.j) h9.Ma(q11.j.class);
        int i16 = g37Var.f399602e;
        int i17 = g37Var.f399601d.f409550f;
        int i18 = g37Var.f399603f;
        jVar.getClass();
        boolean zUpdate = false;
        if (!x8.K0(str)) {
            q11.i iVar = new q11.i();
            iVar.field_username = str;
            boolean z16 = jVar.get(iVar, new String[0]);
            iVar.field_appVersion = i16;
            iVar.field_reportId = i17;
            iVar.field_launchFallbackDirectlyMinVersion = i18;
            zUpdate = z16 ? jVar.update(iVar, new String[0]) : jVar.insert(iVar);
        }
        m2.j("MicroMsg.AppBrand.Predownload.CmdUpdateVersion", "call, username %s, version %d, reportId %d, update %b", str, Integer.valueOf(g37Var.f399602e), Integer.valueOf(g37Var.f399601d.f409550f), Boolean.valueOf(zUpdate));
        o11.f.INSTANCE.b(g37Var.f399601d.f409550f, zUpdate ? 155 : 156);
        return Boolean.valueOf(zUpdate);
    }

    @Override // n11.a
    public s27 d(Object obj) {
        return ((g37) obj).f399601d;
    }

    @Override // n11.a
    public String e() {
        return "CmdUpdateVersion";
    }
}
