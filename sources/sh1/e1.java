package sh1;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.n8;

/* loaded from: classes7.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f356205e;

    public e1(com.tencent.mm.ui.widget.dialog.r3 r3Var, WeakReference weakReference) {
        this.f356204d = r3Var;
        this.f356205e = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        Object next;
        List listI = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.i(true);
        try {
            yg1.r rVar = new yg1.r();
            n8.e().g(new q53.i(rg0.j1.b().f345553k, 1, new yg1.b(new yg1.a(rVar))));
            com.tencent.mm.sdk.platformtools.m2.j("AutoBindHelper", "post NetSceneGetOnlineInfo into NetSceneQueue", null);
            Iterator it = lh1.b.f298093a.d().iterator();
            while (true) {
                i16 = 0;
                if (!it.hasNext()) {
                    break;
                }
                ih1.d dVar = (ih1.d) it.next();
                if (listI.isEmpty()) {
                    i16 = 1;
                } else {
                    Iterator it5 = listI.iterator();
                    while (it5.hasNext()) {
                        if (kotlin.jvm.internal.o.b(((ih1.d) it5.next()).f270026f, dVar.f270026f)) {
                            break;
                        }
                    }
                    i16 = 1;
                }
                if (i16 != 0) {
                    ((ArrayList) listI).add(dVar);
                }
            }
            Object obj = rVar.get();
            kotlin.jvm.internal.o.f(obj, "get(...)");
            for (ih1.d dVar2 : (Iterable) obj) {
                Iterator it6 = listI.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (kotlin.jvm.internal.o.b(dVar2.f270021a, ((ih1.d) next).f270021a)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ih1.d dVar3 = (ih1.d) next;
                if (dVar3 != null) {
                    dVar3.f270028h = true;
                } else {
                    ((ArrayList) listI).add(dVar2);
                }
            }
            int size = ((ArrayList) listI).size() - 1;
            while (i16 < size) {
                while (i16 < size && ((ih1.d) ((ArrayList) listI).get(i16)).f270028h) {
                    i16++;
                }
                while (i16 < size && !((ih1.d) ((ArrayList) listI).get(size)).f270028h) {
                    size--;
                }
                if (i16 < size) {
                    ArrayList arrayList = (ArrayList) listI;
                    ih1.d dVar4 = (ih1.d) arrayList.get(i16);
                    ArrayList arrayList2 = (ArrayList) listI;
                    arrayList2.set(i16, arrayList.get(size));
                    arrayList2.set(size, dVar4);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Start select device, devices.count=" + ((ArrayList) listI).size(), null);
        } catch (InterruptedException e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", e16.toString(), null);
        }
        ue.e.e(new d1(this.f356204d, this.f356205e, listI));
    }
}
