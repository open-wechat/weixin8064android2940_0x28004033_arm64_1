package h21;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.u03;
import wq4.x7;

/* loaded from: classes4.dex */
public class b1 implements e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f258113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f258114b;

    public b1(f1 f1Var, String str) {
        this.f258113a = f1Var;
        this.f258114b = str;
    }

    @Override // h21.e1
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        f1 f1Var = this.f258113a;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonConfigManager", "getConfig syncConfigFromServer, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            if (f1Var != null) {
                f1Var.a("");
                return;
            }
            return;
        }
        u03 u03Var = (u03) oVar.f66621b.f66604a;
        LinkedList linkedList = u03Var.f411211d;
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonConfigManager", "getConfig syncConfigFromServer, AppConfigList is empty", null);
            if (f1Var != null) {
                f1Var.a("");
                return;
            }
            return;
        }
        x7 x7Var = (x7) u03Var.f411211d.get(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonConfigManager", "getConfig syncConfigFromServer, the config is %s, the configVersion is %d", x7Var.f414064g, Integer.valueOf(x7Var.f414063f));
        if (x8.K0(x7Var.f414064g)) {
            if (f1Var != null) {
                f1Var.a("");
                return;
            }
            return;
        }
        int i18 = x7Var.f414062e;
        int i19 = x7Var.f414063f;
        String str2 = this.f258114b;
        d1.c(str2, i18, i19);
        d1.d(str2, x7Var.f414062e, x7Var.f414063f);
        int i26 = x7Var.f414062e;
        String str3 = x7Var.f414064g;
        if (h9.ya() != null) {
            h9.ya().x2(String.format("%s_%s_config", str2, Integer.valueOf(i26)), str3);
        }
        if (f1Var != null) {
            f1Var.a(x7Var.f414064g);
        }
    }
}
