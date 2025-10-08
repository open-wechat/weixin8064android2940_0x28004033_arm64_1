package gy1;

import android.util.Pair;
import com.tencent.mm.plugin.expt.hellhound.ext.session.config.c;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.d;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes14.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final d f257029a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f257030b;

    public static boolean a(String str) {
        String strA = c.f94238a.a(str);
        return "124".equals(strA) || "109".equals(strA);
    }

    public static void b(String str) {
        if ("com.tencent.mm.plugin.scanner.ui.BaseScanUI".equals(str)) {
            m2.j("HABBYGE-MALI.ScanSessionHandler", "ScanSessionHandler, startMonitor: %s", str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Pair.create("goBack", "()V"));
            HashMap map = new HashMap();
            map.put("com/tencent/mm/plugin/scanner/ui/BaseScanUI", arrayList);
            he0.a.h().l(map, f257029a);
        }
    }
}
