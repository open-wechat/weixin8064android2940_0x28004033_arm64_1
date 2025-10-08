package dh;

import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import yg.a4;
import yg.d4;
import yg.e4;

/* loaded from: classes11.dex */
public class k2 implements a2 {
    @Override // dh.a2
    public Object a(Object obj, Method method, Object[] objArr) {
        return null;
    }

    @Override // dh.a2
    public void b(Method method, Object[] objArr) {
        if ("startScan".equals(method.getName())) {
            Iterator it = ((ArrayList) m2.f211406a).iterator();
            while (it.hasNext()) {
                e4 e4Var = ((a4) ((l2) it.next())).f436295a;
                String strB = e4Var.j() ? e4Var.f436284a.f423264d.A.b() : "";
                vi.j.c("Matrix.battery.WifiMonitorFeature", "#onStartScan, stack = " + strB, new Object[0]);
                d4 d4Var = e4Var.f436362b;
                d4Var.getClass();
                if (!TextUtils.isEmpty(strB)) {
                    d4Var.f436358c = strB;
                }
                d4Var.f436356a++;
            }
            return;
        }
        if ("getScanResults".equals(method.getName())) {
            Iterator it5 = ((ArrayList) m2.f211406a).iterator();
            while (it5.hasNext()) {
                e4 e4Var2 = ((a4) ((l2) it5.next())).f436295a;
                String strB2 = e4Var2.j() ? e4Var2.f436284a.f423264d.A.b() : "";
                vi.j.c("Matrix.battery.WifiMonitorFeature", "#onGetScanResults, stack = " + strB2, new Object[0]);
                d4 d4Var2 = e4Var2.f436362b;
                d4Var2.getClass();
                if (!TextUtils.isEmpty(strB2)) {
                    d4Var2.f436358c = strB2;
                }
                d4Var2.f436357b++;
            }
        }
    }
}
