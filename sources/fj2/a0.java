package fj2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import ph5.n0;

/* loaded from: classes12.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f229702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f229703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f229704f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f229705g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f229706h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(LinkedList linkedList, g0 g0Var, LinkedList linkedList2, LinkedList linkedList3, List list) {
        super(0);
        this.f229702d = linkedList;
        this.f229703e = g0Var;
        this.f229704f = linkedList2;
        this.f229705g = linkedList3;
        this.f229706h = list;
    }

    @Override // di5.a
    public Object invoke() {
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119265vb).getValue()).p()).intValue();
        LinkedList linkedList = this.f229705g;
        LinkedList linkedList2 = this.f229704f;
        g0 g0Var = this.f229703e;
        LinkedList linkedList3 = this.f229702d;
        boolean z16 = true;
        if (iIntValue == 1) {
            Iterator it = linkedList3.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                dj2.m mVar = (dj2.m) next;
                if (!(g0Var.e(mVar, null, "mergePreload") == g.f229733e)) {
                    it.remove();
                    m2.j(g0Var.f229743h, "remove from  preloadList " + mVar, null);
                }
            }
            ph5.g0.s(linkedList3);
            dj2.m mVar2 = (dj2.m) n0.X(linkedList3);
            if (mVar2 != null) {
                Collection collectionValues = g0Var.f229739d.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                Collection collection = collectionValues;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it5 = collection.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        dj2.m mVar3 = (dj2.m) it5.next();
                        kotlin.jvm.internal.o.d(mVar3);
                        if (g0Var.k(mVar2, mVar3)) {
                            z16 = false;
                            break;
                        }
                    }
                }
                String str = g0Var.f229743h;
                if (z16) {
                    Collection<dj2.m> collectionValues2 = g0Var.f229739d.values();
                    kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
                    for (dj2.m mVar4 : collectionValues2) {
                        m2.j(str, "loadingMap add to removeLoadingList " + mVar4, null);
                        linkedList2.add(mVar4.Z1);
                    }
                } else {
                    m2.j(str, "preloadList remove " + mVar2 + " for loading.", null);
                    linkedList3.remove(mVar2);
                }
            }
            Iterator it6 = linkedList2.iterator();
            while (it6.hasNext()) {
                dj2.m mVarA = g0Var.a((String) it6.next(), false, "mergePreload");
                if (mVarA != null) {
                    linkedList.addFirst(mVarA);
                }
            }
        } else {
            Iterator it7 = linkedList3.iterator();
            kotlin.jvm.internal.o.f(it7, "iterator(...)");
            while (it7.hasNext()) {
                Object next2 = it7.next();
                kotlin.jvm.internal.o.f(next2, "next(...)");
                dj2.m mVar5 = (dj2.m) next2;
                dj2.m mVar6 = (dj2.m) g0Var.f229739d.get(mVar5.Z1);
                if (mVar6 != null) {
                    if (g0Var.k(mVar5, mVar6)) {
                        it7.remove();
                    } else {
                        linkedList2.add(mVar6.Z1);
                    }
                }
            }
            for (Map.Entry entry : g0Var.f229739d.entrySet()) {
                if (!this.f229706h.contains(entry.getValue())) {
                    linkedList2.add(((dj2.m) entry.getValue()).Z1);
                }
            }
            Iterator it8 = linkedList2.iterator();
            while (it8.hasNext()) {
                dj2.m mVarA2 = g0Var.a((String) it8.next(), false, "mergePreload");
                if (mVarA2 != null) {
                    linkedList.addFirst(mVarA2);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
