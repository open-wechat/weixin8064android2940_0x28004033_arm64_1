package v15;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.matrix.batterycanary.stats.k;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dh.s;
import dh.t1;
import dh.u1;
import f4.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import tw4.u7;
import wg.u;

/* loaded from: classes11.dex */
public class b implements j {
    public static void a(int i16, List list) {
        if (i16 == Process.myPid()) {
            b(list);
            c("Dump Thread, pid = " + i16 + ", tid = " + list.toString(), 1);
            return;
        }
        Iterator it = ((ArrayList) zg.c.n(a3.f181960a)).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (((Integer) dVar.f225778a).intValue() == i16) {
                String str = (String) dVar.f225779b;
                StringBuilder sb6 = new StringBuilder();
                for (Object obj : list) {
                    if (sb6.length() != 0) {
                        obj = "," + obj;
                    }
                    sb6.append(obj);
                }
                String string = sb6.toString();
                m2.j("MicroMsg.TopThreadDumpTask", "Dump remote process, name = " + str + ", pid = " + i16 + ", tids = " + string, null);
                d0.d(str, new IPCString(string), b.class, new b$$b());
                return;
            }
        }
    }

    public static void b(List list) {
        k kVar;
        u uVarE = nh.d.e();
        s cVar = uVarE != null ? uVarE.f391888h.f423264d.A : new nh.c();
        int iMyPid = Process.myPid();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            arrayList.add(new d(num, u1.e(iMyPid, num.intValue())));
        }
        xg.u uVar = new xg.u();
        uVar.i();
        uVar.a("| TOP_THREAD_DUMP\n");
        uVar.b("Proc");
        uVar.h("pid", String.valueOf(iMyPid));
        uVar.b("Stacks");
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            d dVar = (d) it5.next();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(((t1) dVar.f225779b).f211446a);
            sb6.append("(");
            Object obj = dVar.f225778a;
            sb6.append(obj);
            sb6.append(")");
            uVar.c(sb6.toString());
            String strA = cVar.a(((Integer) obj).intValue());
            linkedHashMap.put("stack_" + ((t1) dVar.f225779b).f211446a + "(" + obj + ")", strA);
            int i16 = 0;
            for (String str : strA.split("\n")) {
                uVar.f423316a.append((Object) (i16 == 0 ? "|   -> " : "|      "));
                uVar.f423316a.append((Object) str);
                uVar.a("\n");
                i16++;
            }
        }
        uVar.f();
        uVar.d();
        if (uVarE == null || (kVar = (k) uVarE.f391888h.i(k.class)) == null) {
            return;
        }
        kVar.k("MATRIX_TOP_DUMP", iMyPid, linkedHashMap);
    }

    public static void c(final String str, final int i16) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: v15.b$$a
            @Override // java.lang.Runnable
            public final void run() {
                u7.makeText(a3.f181960a, str, i16).show();
            }
        });
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        ArrayList arrayList = new ArrayList();
        for (String str : String.valueOf(((IPCString) obj).f64406d).split(",")) {
            String strTrim = str.trim();
            if (TextUtils.isDigitsOnly(strTrim)) {
                try {
                    arrayList.add(Integer.valueOf(Integer.parseInt(strTrim)));
                } catch (Throwable th6) {
                    m2.s("MicroMsg.TopThreadDumpTask", "parse tid failed: " + th6.getMessage(), null);
                }
            }
        }
        b(arrayList);
        rVar.a(IPCVoid.f64407d);
    }
}
