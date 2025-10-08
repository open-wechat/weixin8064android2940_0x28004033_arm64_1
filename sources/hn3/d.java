package hn3;

import com.tencent.mm.plugin.scanner.model.l0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f263449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f263450e;

    public d(int i16, b bVar) {
        this.f263449d = i16;
        this.f263450e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = e.f263452e;
        int i16 = this.f263449d;
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(i16));
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(Integer.valueOf(i16), arrayList);
        }
        b bVar = this.f263450e;
        if (bVar != null) {
            arrayList.add(bVar);
        }
        HashMap map2 = e.f263453f;
        if (map2.containsKey(Integer.valueOf(i16))) {
            m2.s("MicroMsg.ScanServerConfigManager", "syncScanConfig netScene is running and ignore", null);
            return;
        }
        j1.d().a(1812, e.f263451d);
        l0 l0Var = new l0(i16);
        j1.d().g(l0Var);
        map2.put(Integer.valueOf(i16), l0Var);
    }
}
