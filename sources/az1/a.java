package az1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import wq4.ng3;
import wq4.qi6;

/* loaded from: classes4.dex */
public class a implements u0 {

    /* renamed from: d */
    public final /* synthetic */ String f10452d;

    /* renamed from: e */
    public final /* synthetic */ b f10453e;

    public a(b bVar, String str) {
        this.f10453e = bVar;
        this.f10452d = str;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws NumberFormatException {
        boolean z16;
        m2.j("MicroMsg.ExtControlProviderOpenApi", "[handleGetSimpleWxaInfo] errType:%d  errCode:%d  errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ng3 ng3Var = ((zy1.a) n1Var).f448197i;
        b bVar = this.f10453e;
        if (ng3Var == null) {
            bVar.c(xo4.a.a(4301));
            return;
        }
        Iterator it = ng3Var.f405638e.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            qi6 qi6Var = (qi6) it.next();
            if ("snsapi_wxaapp_info".equals(qi6Var.f408312d) && qi6Var.f408313e == 1) {
                z16 = true;
                break;
            }
        }
        ExtControlProviderOpenApi extControlProviderOpenApi = bVar.f10455i;
        String[] strArr = ExtControlProviderOpenApi.f94321t;
        m2.j("MicroMsg.ExtControlProviderOpenApi", "[handleGetSimpleWxaInfo] appid:%s  pkgName:%s  signatureMd5:%s hasPermission:%b", extControlProviderOpenApi.f94337g, extControlProviderOpenApi.d(), this.f10452d, Boolean.valueOf(z16));
        if (!z16) {
            bVar.c(xo4.a.a(4301));
            return;
        }
        try {
            int i18 = Integer.parseInt(bVar.f10454h[1]);
            bVar.f10454h[1] = Math.min(i18, ng3Var.f405639f) + "";
        } catch (NumberFormatException unused) {
        }
        bVar.c(bVar.f10455i.n(bVar.f10454h, true));
    }
}
