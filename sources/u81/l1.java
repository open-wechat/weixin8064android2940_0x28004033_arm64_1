package u81;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f371382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t21.h f371383e;

    public l1(r4 r4Var, t21.h hVar, int i16) {
        this.f371382d = r4Var;
        this.f371383e = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r4 r4Var = this.f371382d;
        Set stringSet = r4Var.getStringSet("VideoCastDeviceManager.saveDevice", null);
        List listT0 = stringSet != null ? ph5.n0.T0(stringSet) : null;
        t21.h hVar = this.f371383e;
        t21.c cVar = hVar.f360317a;
        String str = cVar != null ? cVar.f360311i : null;
        if (listT0 == null) {
            t0.d dVar = new t0.d(0);
            dVar.add(str);
            r4Var.putStringSet("VideoCastDeviceManager.saveDevice", dVar);
            r4Var.putLong(str, System.currentTimeMillis());
            return;
        }
        if (listT0.contains(str)) {
            r4Var.putLong(str, System.currentTimeMillis());
            return;
        }
        if (listT0.size() >= 2) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(listT0, 10));
            Iterator it = listT0.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(r4Var.getLong((String) it.next(), 0L)));
            }
            ph5.n0.B0(arrayList);
            r4Var.R((String) listT0.get(0));
            listT0.set(0, str);
            r4Var.putLong(str, System.currentTimeMillis());
        }
        t21.c cVar2 = hVar.f360317a;
        listT0.add(cVar2 != null ? cVar2.f360311i : null);
        r4Var.putStringSet("VideoCastDeviceManager.saveDevice", ph5.n0.V0(listT0));
        r4Var.putLong(str, System.currentTimeMillis());
    }
}
