package m42;

import com.tencent.mm.plugin.finder.storage.oc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f302306d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        oh5.g gVar = m.f302357a;
        int iT = oc0.f120146a.t();
        if (1 <= iT && iT < 3) {
            List list = i.f302316n;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ph5.h) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                i iVar = (i) next;
                if ((iVar == i.f302310e || iVar == i.f302311f || iVar == i.f302312g || iVar == i.f302313h || iVar == i.f302314i) ? false : true) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }
        if (3 <= iT && iT < 7) {
            List list2 = i.f302316n;
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = ((ph5.h) list2).iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                i iVar2 = (i) next2;
                if ((iVar2 == i.f302311f || iVar2 == i.f302312g || iVar2 == i.f302313h || iVar2 == i.f302314i) ? false : true) {
                    arrayList2.add(next2);
                }
            }
            return arrayList2;
        }
        if (7 <= iT && iT < 14) {
            List list3 = i.f302316n;
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = ((ph5.h) list3).iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                i iVar3 = (i) next3;
                if ((iVar3 == i.f302312g || iVar3 == i.f302313h || iVar3 == i.f302314i) ? false : true) {
                    arrayList3.add(next3);
                }
            }
            return arrayList3;
        }
        if (14 <= iT && iT < 30) {
            List list4 = i.f302316n;
            ArrayList arrayList4 = new ArrayList();
            Iterator it7 = ((ph5.h) list4).iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                i iVar4 = (i) next4;
                if ((iVar4 == i.f302313h || iVar4 == i.f302314i) ? false : true) {
                    arrayList4.add(next4);
                }
            }
            return arrayList4;
        }
        if (!(30 <= iT && iT < 60)) {
            return i.f302316n;
        }
        List list5 = i.f302316n;
        ArrayList arrayList5 = new ArrayList();
        Iterator it8 = ((ph5.h) list5).iterator();
        while (it8.hasNext()) {
            Object next5 = it8.next();
            if (((i) next5) != i.f302314i) {
                arrayList5.add(next5);
            }
        }
        return arrayList5;
    }
}
