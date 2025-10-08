package tl4;

import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f365657a = new j();

    public final boolean a(d dataManager, WXRTEditText wXRTEditText, String inputText, List insertItems) {
        int recyclerItemPosition;
        kotlin.jvm.internal.o.g(dataManager, "dataManager");
        kotlin.jvm.internal.o.g(inputText, "inputText");
        kotlin.jvm.internal.o.g(insertItems, "insertItems");
        boolean z16 = false;
        if (wXRTEditText == null || (recyclerItemPosition = wXRTEditText.getRecyclerItemPosition()) >= dataManager.D()) {
            return false;
        }
        pl4.c cVarL = dataManager.l(recyclerItemPosition);
        pl4.p pVar = null;
        pl4.p pVar2 = cVarL instanceof pl4.p ? (pl4.p) cVarL : null;
        if (pVar2 == null) {
            return false;
        }
        int i16 = wXRTEditText.f177919p1;
        int iH = pVar2.h();
        if (i16 > 0 && i16 < iH) {
            pVar = new pl4.p();
            Iterator it = pVar2.f328387s.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            int i17 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                pl4.c cVar = (pl4.c) next;
                if (i17 >= i16) {
                    it.remove();
                    pVar.f328387s.addLast(cVar);
                }
                i17++;
            }
        }
        if (pVar != null) {
            pVar2.f328356b = false;
            z16 = true;
            pVar.f328356b = true;
            pVar.f328362h = true;
            if (kotlin.jvm.internal.o.b(inputText, "<br/>")) {
                dataManager.a(recyclerItemPosition + 1, pVar, true);
            } else {
                int i18 = recyclerItemPosition + 1;
                dataManager.a(i18, pVar, true);
                Iterator it5 = insertItems.iterator();
                while (it5.hasNext()) {
                    dataManager.a(i18, (pl4.c) it5.next(), true);
                    i18++;
                }
            }
        }
        return z16;
    }

    public final boolean b(int i16, List oriData) {
        kotlin.jvm.internal.o.g(oriData, "oriData");
        Object obj = oriData.get(i16);
        pl4.p pVar = obj instanceof pl4.p ? (pl4.p) obj : null;
        if (pVar == null) {
            return false;
        }
        if (!(pVar.h() > 3)) {
            return false;
        }
        Object objRemoveLast = pVar.f328387s.removeLast();
        kotlin.jvm.internal.o.f(objRemoveLast, "removeLast(...)");
        pl4.c cVar = (pl4.c) objRemoveLast;
        int i17 = i16 + 1;
        pl4.c cVar2 = oriData.size() > i17 ? (pl4.c) oriData.get(i17) : null;
        if (cVar2 instanceof pl4.p) {
            pl4.p pVar2 = (pl4.p) cVar2;
            pVar2.getClass();
            pVar2.f328387s.addFirst(cVar);
            b(i17, oriData);
        } else {
            pl4.p pVar3 = new pl4.p();
            pVar3.f(cVar);
            oriData.add(i17, pVar3);
        }
        return true;
    }

    public final List c(List oriDataList) {
        kotlin.jvm.internal.o.g(oriDataList, "oriDataList");
        LinkedList linkedList = new LinkedList();
        if (!oriDataList.isEmpty()) {
            Iterator it = oriDataList.iterator();
            while (it.hasNext()) {
                pl4.c cVar = (pl4.c) it.next();
                if (cVar instanceof pl4.p) {
                    Iterator it5 = ((pl4.p) cVar).f328387s.iterator();
                    while (it5.hasNext()) {
                        linkedList.add((pl4.c) it5.next());
                    }
                } else {
                    linkedList.add(cVar);
                }
            }
        }
        return linkedList;
    }

    public final boolean d(int i16, boolean z16, List oriData, ul4.e eVar, d noteDataManager) {
        int i17;
        kotlin.jvm.internal.o.g(oriData, "oriData");
        kotlin.jvm.internal.o.g(noteDataManager, "noteDataManager");
        pl4.c cVar = (pl4.c) oriData.get(i16);
        if (!(cVar instanceof pl4.p) || eVar == null || (i17 = eVar.f374081a) != eVar.f374083c || i17 != i16) {
            return false;
        }
        LinkedList linkedList = new LinkedList();
        int i18 = eVar.f374082b;
        int i19 = eVar.f374084d;
        pl4.p pVar = (pl4.p) cVar;
        Iterator it = pVar.f328387s.iterator();
        int i26 = 0;
        while (true) {
            if (!it.hasNext()) {
                pVar.getClass();
                LinkedList linkedList2 = pVar.f328387s;
                linkedList2.clear();
                linkedList2.addAll(linkedList);
                if (pVar.h() == 0) {
                    noteDataManager.z(i16, false, null);
                }
                return true;
            }
            Object next = it.next();
            int i27 = i26 + 1;
            if (i26 < 0) {
                ph5.c0.p();
                throw null;
            }
            pl4.c cVar2 = (pl4.c) next;
            if (!(i18 <= i26 && i26 < i19)) {
                linkedList.add(cVar2);
            }
            i26 = i27;
        }
    }
}
