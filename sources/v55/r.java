package v55;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class r {
    public r(kotlin.jvm.internal.i iVar) {
    }

    public final s a(i8 i8Var, String str, String str2) {
        s sVar = new s();
        sVar.f378969a = p.f378948i.a(i8Var, null);
        String strI0 = i8Var != null ? i8Var.I0() : null;
        if (strI0 == null) {
            strI0 = "";
        }
        sVar.f378970b = strI0;
        if (str == null) {
            str = "";
        }
        sVar.f378971c = str;
        boolean zX = wk5.i0.x(str, "SERVERID://", false, 2, null);
        r rVar = s.f378968e;
        if (zX) {
            sVar.f378971c = rVar.b(sVar.f378971c, false);
        }
        if (str2 == null) {
            str2 = "";
        }
        sVar.f378972d = str2;
        if (wk5.i0.x(str2, "SERVERID://", false, 2, null)) {
            sVar.f378972d = rVar.b(sVar.f378972d, true);
        }
        return sVar;
    }

    public final String b(String svrIdName, boolean z16) {
        kotlin.jvm.internal.o.g(svrIdName, "svrIdName");
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            byte[] bytes = svrIdName.concat("_hd").getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            sb6.append(rj.k.g(bytes));
            sb6.append(ResourcesUtils.JPG);
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder();
        byte[] bytes2 = svrIdName.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        sb7.append(rj.k.g(bytes2));
        sb7.append(ResourcesUtils.JPG);
        return sb7.toString();
    }
}
