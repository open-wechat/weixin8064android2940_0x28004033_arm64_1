package l72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import qb2.h4;
import wq4.fv1;
import wq4.o76;
import xd2.p;
import zd2.d4;
import zd2.x0;

/* loaded from: classes3.dex */
public final class o extends d72.b implements h72.c {

    /* renamed from: m, reason: collision with root package name */
    public p f296386m;

    /* renamed from: n, reason: collision with root package name */
    public final List f296387n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f296387n = new ArrayList();
    }

    public final synchronized void N3(boolean z16) {
        Object next;
        Object next2;
        List list;
        Object next3;
        if (z16) {
            ArrayList arrayList = new ArrayList();
            h4 h4Var = ((d4) business(d4.class)).Y;
            if (h4Var != null && (list = h4Var.f334443j) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    LinkedList list2 = ((fv1) obj).getList(0);
                    kotlin.jvm.internal.o.f(list2, "getMembers(...)");
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next3 = it.next();
                            if (kotlin.jvm.internal.o.b(((o76) next3).getString(1), ((x0) business(x0.class)).f444316p.f411178n)) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    if (next3 == null) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    LinkedList list3 = ((fv1) it5.next()).getList(0);
                    kotlin.jvm.internal.o.f(list3, "getMembers(...)");
                    arrayList.addAll(list3);
                }
            }
            ((ArrayList) this.f296387n).clear();
            List list4 = this.f296387n;
            List list5 = ((d4) business(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list5, "<get-anchorPkMicUserList>(...)");
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list5) {
                p pVar = (p) obj2;
                Iterator it6 = arrayList.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next2 = it6.next();
                        if (kotlin.jvm.internal.o.b(((o76) next2).getString(1), pVar.f422719a)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (next2 != null) {
                    arrayList3.add(obj2);
                }
            }
            ((ArrayList) list4).addAll(arrayList3);
            m2.j("FinderLivePkGiftTargetPickerController", "refreshTargetInfo pkAnchorBucket.size=" + ((ArrayList) this.f296387n).size(), null);
            Iterator it7 = ((ArrayList) this.f296387n).iterator();
            while (it7.hasNext()) {
                p pVar2 = (p) it7.next();
                m2.j("FinderLivePkGiftTargetPickerController", "refreshTargetInfo nickname=" + pVar2.f422722d + ", sdkuserid=" + pVar2.f422719a, null);
            }
            if (this.f296386m != null) {
                Iterator it8 = this.f296387n.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it8.next();
                    String str = ((p) next).f422719a;
                    p pVar3 = this.f296386m;
                    if (kotlin.jvm.internal.o.b(str, pVar3 != null ? pVar3.f422719a : null)) {
                        break;
                    }
                }
                if (next == null) {
                    O3((p) n0.u0(this.f296387n, hi5.e.f262034d));
                    m2.j("FinderLivePkGiftTargetPickerController", "refreshTargetInfo replace to " + this.f296386m, null);
                } else {
                    m2.j("FinderLivePkGiftTargetPickerController", "refreshTargetInfo do not need replace. Now is " + this.f296386m, null);
                }
            } else {
                O3((p) n0.u0(this.f296387n, hi5.e.f262034d));
                m2.j("FinderLivePkGiftTargetPickerController", "refreshTargetInfo replace to " + this.f296386m, null);
            }
        } else {
            ((ArrayList) this.f296387n).clear();
            O3(null);
        }
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        n nVar = (n) controller(n.class);
        boolean z16 = false;
        if (nVar != null && nVar.f296385m) {
            z16 = true;
        }
        N3(z16);
    }

    public final void O3(p pVar) {
        Object next;
        Iterator it = this.f296387n.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((p) next).f422719a, pVar != null ? pVar.f422719a : null)) {
                    break;
                }
            }
        }
        if (next != null) {
            m2.j("FinderLivePkGiftTargetPickerController", "set currentPickUser find it. " + pVar, null);
        } else {
            m2.j("FinderLivePkGiftTargetPickerController", "set currentPickUser not found, set null. " + pVar, null);
            pVar = null;
        }
        this.f296386m = pVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }
}
