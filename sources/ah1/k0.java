package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f3406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f3407e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3408f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(List list, a1 a1Var, long j16) {
        super(1);
        this.f3406d = list;
        this.f3407e = a1Var;
        this.f3408f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List<ih1.d> list;
        boolean z16;
        List onlineDevices = (List) obj;
        kotlin.jvm.internal.o.g(onlineDevices, "onlineDevices");
        Iterator it = onlineDevices.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Object obj2 = null;
            list = this.f3406d;
            if (!zHasNext) {
                break;
            }
            ih1.d dVar = (ih1.d) it.next();
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next = it5.next();
                if (kotlin.jvm.internal.o.b(dVar.f270021a, ((ih1.d) next).f270021a)) {
                    obj2 = next;
                    break;
                }
            }
            ih1.d dVar2 = (ih1.d) obj2;
            if (dVar2 != null) {
                dVar2.f270028h = true;
                String str = dVar.f270023c;
                if (str != null) {
                    dVar2.f270023c = str;
                }
            } else {
                list.add(dVar);
            }
        }
        int size = list.size() - 1;
        int i16 = 0;
        while (i16 < size) {
            while (i16 < size && ((ih1.d) list.get(i16)).f270028h) {
                i16++;
            }
            while (i16 < size && !((ih1.d) list.get(size)).f270028h) {
                size--;
            }
            if (i16 < size) {
                ih1.d dVar3 = (ih1.d) list.get(i16);
                list.set(i16, list.get(size));
                list.set(size, dVar3);
            }
        }
        a1 a1Var = this.f3407e;
        m2.j(a1Var.f3309a, "Start select device, devices.count=" + list.size() + " onlineDevices.count=" + onlineDevices.size(), null);
        List listB = kh1.v.f289500a.b();
        ArrayList arrayList = new ArrayList();
        for (ih1.d dVar4 : list) {
            if (dVar4.f270022b == ih1.g.f270036h) {
                ArrayList arrayList2 = (ArrayList) listB;
                if (arrayList2.isEmpty()) {
                    z16 = false;
                    dVar4.f270028h = z16;
                } else {
                    Iterator it6 = arrayList2.iterator();
                    while (it6.hasNext()) {
                        if (kotlin.jvm.internal.o.b(((ih1.d) it6.next()).f270026f, dVar4.f270026f)) {
                            z16 = true;
                            break;
                        }
                    }
                    z16 = false;
                    dVar4.f270028h = z16;
                }
            }
            arrayList.add(dVar4.e());
        }
        if (arrayList.size() > 0) {
            m2.j(a1Var.f3309a, "Start select device, devices.name=" + ((com.tencent.wechat.aff.affroam.t0) arrayList.get(0)).f202595g, null);
        }
        com.tencent.wechat.aff.affroam.g0 g0Var = a1Var.f3310b;
        if (g0Var != null) {
            g0Var.P(this.f3408f, arrayList);
        }
        return oh5.f0.f319900a;
    }
}
