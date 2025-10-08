package dh;

import android.bluetooth.le.ScanSettings;
import android.text.TextUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class p implements InvocationHandler {

    /* renamed from: a */
    public final /* synthetic */ Object f211419a;

    public p(Object obj) {
        this.f211419a = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        if ("registerScanner".equals(method.getName())) {
            Iterator it = ((ArrayList) r.f211431a).iterator();
            while (it.hasNext()) {
                yg.b0 b0Var = ((yg.x) ((q) it.next())).f436535a;
                String strB = b0Var.j() ? b0Var.f436284a.f423264d.A.b() : "";
                vi.j.c("Matrix.battery.BlueToothMonitorFeature", "#onRegisterScanner, stack = " + strB, new Object[0]);
                yg.a0 a0Var = b0Var.f436297b;
                a0Var.getClass();
                if (!TextUtils.isEmpty(strB)) {
                    a0Var.f436288d = strB;
                }
                a0Var.f436285a++;
            }
        } else if ("startScan".equals(method.getName())) {
            if (objArr.length > 0) {
                Object obj2 = objArr[0];
                iIntValue = obj2 instanceof Integer ? ((Integer) obj2).intValue() : -1;
                for (Object obj3 : objArr) {
                    if (obj3 instanceof ScanSettings) {
                    }
                }
            }
            Iterator it5 = ((ArrayList) r.f211431a).iterator();
            while (it5.hasNext()) {
                yg.x xVar = (yg.x) ((q) it5.next());
                xVar.getClass();
                vi.j.c("Matrix.battery.BlueToothMonitorFeature", "#onStartScan, id = " + iIntValue, new Object[0]);
                yg.a0 a0Var2 = xVar.f436535a.f436297b;
                a0Var2.f436287c = a0Var2.f436287c + 1;
            }
        } else if ("startScanForIntent".equals(method.getName())) {
            if (objArr != null) {
                for (Object obj4 : objArr) {
                    if (obj4 instanceof ScanSettings) {
                    }
                }
            }
            Iterator it6 = ((ArrayList) r.f211431a).iterator();
            while (it6.hasNext()) {
                yg.x xVar2 = (yg.x) ((q) it6.next());
                xVar2.getClass();
                vi.j.c("Matrix.battery.BlueToothMonitorFeature", "#onStartScanForIntent", new Object[0]);
                xVar2.f436535a.f436297b.f436287c++;
            }
        }
        try {
            return r.a(this.f211419a, method, objArr);
        } catch (Throwable th6) {
            vi.j.d("Matrix.battery.BluetoothHooker", th6, "invokeBluetoothGatt fail", new Object[0]);
            return null;
        }
    }
}
