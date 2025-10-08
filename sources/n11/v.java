package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.z5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class v implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e65.b f308184a;

    /* renamed from: b */
    public final /* synthetic */ u f308185b;

    public v(u uVar, e65.b bVar) {
        this.f308185b = uVar;
        this.f308184a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            z5 z5Var = (z5) h9.Ma(z5.class);
            u uVar = this.f308185b;
            q11.c cVar = uVar.f308179a;
            boolean zH = n.h(z5Var.O0(cVar.field_appId, cVar.field_type, cVar.field_version), m.GET_CODE);
            q11.c cVar2 = uVar.f308179a;
            m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "record(%s %d %d) download ok, decryptResult %b", cVar2.field_appId, Integer.valueOf(cVar2.field_type), Integer.valueOf(cVar2.field_version), Boolean.valueOf(zH));
        }
        this.f308184a.resume();
        return null;
    }
}
