package qo0;

import com.tencent.maas.material.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lo0.h;
import lo0.i;
import op0.j;
import ph5.n0;

/* loaded from: classes6.dex */
public abstract class e {
    public static final op0.d a(op0.d dVar, op0.c cVar, i iVar) {
        List listT0 = n0.T0(dVar.f321279a);
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (o.b(cVar.f321275a.f29674b, ((op0.c) it.next()).f321275a.f29674b)) {
                break;
            }
            i16++;
        }
        if (i16 >= 0) {
            arrayList.set(i16, op0.c.a((op0.c) arrayList.get(i16), null, null, iVar, false, 11, null));
        }
        return op0.d.b(dVar, listT0, null, new op0.i(i16, iVar), 2, null);
    }

    public static final vp0.a b(vp0.e eVar) {
        o.g(eVar, "<this>");
        return (vp0.a) n0.Y(eVar.f385298a, eVar.f385299b);
    }

    public static final d c(g gVar) {
        o.g(gVar, "<this>");
        return d.f338329e.a(gVar.f29698d);
    }

    public static final h d(h hVar, gp0.a clipData) {
        o.g(hVar, "<this>");
        o.g(clipData, "clipData");
        return new h(gp0.c.a((gp0.c) hVar.f298884a, null, null, new gp0.e(clipData), 3, null));
    }

    public static final h e(h hVar, vp0.a stickerData, i loadState, boolean z16) {
        vp0.g hVar2;
        o.g(hVar, "<this>");
        o.g(stickerData, "stickerData");
        o.g(loadState, "loadState");
        vp0.e eVar = (vp0.e) hVar.f298884a;
        Iterator it = eVar.f385298a.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (o.b(((vp0.a) it.next()).f385285a.f29674b, stickerData.f385285a.f29674b)) {
                break;
            }
            i16++;
        }
        if (i16 < 0) {
            return hVar;
        }
        List listT0 = n0.T0(eVar.f385298a);
        ArrayList arrayList = (ArrayList) listT0;
        arrayList.set(i16, vp0.a.a((vp0.a) arrayList.get(i16), null, loadState, false, 5, null));
        int i17 = eVar.f385299b;
        if (!z16 || (i17 >= 0 && i17 != i16)) {
            vp0.g gVar = new vp0.g(i16);
            i16 = i17;
            hVar2 = gVar;
        } else {
            hVar2 = new vp0.h(i16);
        }
        eVar.getClass();
        return new h(new vp0.e(listT0, i16, hVar2));
    }

    public static final op0.d f(op0.d dVar, op0.c cVar, i iVar) {
        List listT0 = n0.T0(dVar.f321279a);
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (o.b(cVar.f321275a.f29674b, ((op0.c) it.next()).f321275a.f29674b)) {
                break;
            }
            i16++;
        }
        if (i16 < 0) {
            return dVar;
        }
        arrayList.set(i16, op0.c.a((op0.c) arrayList.get(i16), null, null, i.f298887f, false, 11, null));
        return dVar.f321280b.f321283b == i16 ? op0.d.b(dVar, listT0, null, new j(i16, iVar), 2, null) : op0.d.b(dVar, listT0, null, new op0.i(i16, iVar), 2, null);
    }
}
