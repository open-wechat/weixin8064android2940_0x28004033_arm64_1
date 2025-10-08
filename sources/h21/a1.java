package h21;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.u03;
import wq4.x7;

/* loaded from: classes4.dex */
public class a1 implements e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f258099a;

    public a1(String str) {
        this.f258099a = str;
    }

    @Override // h21.e1
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonConfigManager", "setVersion syncConfigFromServer, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        u03 u03Var = (u03) oVar.f66621b.f66604a;
        LinkedList linkedList = u03Var.f411211d;
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonConfigManager", "setVersion syncConfigFromServer, AppConfigList is empty", null);
            return;
        }
        LinkedList linkedList2 = u03Var.f411211d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonConfigManager", "setVersion syncConfigFromServer appConfigList.size:%d", Integer.valueOf(linkedList2.size()));
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            x7 x7Var = (x7) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonConfigManager", "setVersion syncConfigFromServer, the config is %s, the configVersion is %d", x7Var.f414064g, Integer.valueOf(x7Var.f414063f));
            if (!x8.K0(x7Var.f414064g)) {
                int i18 = x7Var.f414062e;
                int i19 = x7Var.f414063f;
                String str2 = this.f258099a;
                d1.c(str2, i18, i19);
                d1.d(str2, x7Var.f414062e, x7Var.f414063f);
                int i26 = x7Var.f414062e;
                String str3 = x7Var.f414064g;
                if (h9.ya() != null) {
                    h9.ya().x2(String.format("%s_%s_config", str2, Integer.valueOf(i26)), str3);
                }
            }
        }
    }
}
