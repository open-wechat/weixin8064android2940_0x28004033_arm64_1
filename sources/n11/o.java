package n11;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.c37;
import wq4.lv3;
import wq4.s27;
import zc1.f0;

/* loaded from: classes4.dex */
public class o extends a {
    public static String g(List list) {
        if (list == null) {
            return "null";
        }
        if (x8.L0(list)) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder("{");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append(it.next().toString());
            sb6.append(',');
        }
        sb6.append("}");
        return sb6.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Boolean] */
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        c37 c37Var = (c37) obj;
        String str3 = c37Var.f396114e;
        if (x8.K0(str3)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdIssueLaunch", "call[%s | %s], empty base64", str, str2);
            return Boolean.FALSE;
        }
        LinkedList linkedList = c37Var.f396115f;
        if (x8.L0(linkedList)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdIssueLaunch", "call[%s | %s], empty sceneList", str, str2);
            return Boolean.FALSE;
        }
        try {
            byte[] bArrDecode = Base64.decode(str3, 0);
            lv3 lv3Var = new lv3();
            lv3Var.parseFrom(bArrDecode);
            if (lv3Var.f404430e.f401144d.f181696a.length == 0) {
                m2.e("MicroMsg.AppBrand.Predownload.CmdIssueLaunch", "call[%s | %s], parse pb, invalid foreground control bytes", str, str2);
                o11.f.INSTANCE.b(c37Var.f396113d.f409550f, 105);
                str = Boolean.FALSE;
            } else {
                o11.f fVar = o11.f.INSTANCE;
                fVar.b(c37Var.f396113d.f409550f, 104);
                long jB = f0.b(c37Var.f396116g);
                long jB2 = f0.b(c37Var.f396117h);
                m2.j("MicroMsg.AppBrand.Predownload.CmdIssueLaunch", "call[%s| %s] WriteToStorage, sceneList %s, time[%d, %d]", str, str2, g(linkedList), Long.valueOf(jB), Long.valueOf(jB2));
                boolean zX0 = ((q11.e) h9.Ma(q11.e.class)).x0(bArrDecode, str2, linkedList, jB, jB2);
                fVar.b(c37Var.f396113d.f409550f, zX0 ? 107 : 108);
                str = Boolean.valueOf(zX0);
            }
            return str;
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.Predownload.CmdIssueLaunch", e16, "call[%s | %s], decode base64", str, str2);
            return Boolean.FALSE;
        }
    }

    @Override // n11.a
    public s27 d(Object obj) {
        return ((c37) obj).f396113d;
    }

    @Override // n11.a
    public String e() {
        return "CmdIssueLaunch";
    }
}
