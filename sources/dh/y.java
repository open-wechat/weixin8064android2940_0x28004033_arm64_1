package dh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes6.dex */
public final class y {
    public y(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String stackTrace, int i16) {
        Collection collectionI0;
        kotlin.jvm.internal.o.g(stackTrace, "stackTrace");
        List listE = new wk5.t("\n").e(stackTrace, 0);
        if (listE.isEmpty()) {
            collectionI0 = ph5.p0.f327427d;
        } else {
            ListIterator listIterator = listE.listIterator(listE.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            collectionI0 = ph5.p0.f327427d;
        }
        ArrayList arrayList = (ArrayList) ph5.n0.T0(collectionI0);
        int size = arrayList.size();
        if (size <= i16) {
            i16 = size;
        }
        List<String> listSubList = arrayList.subList(0, i16);
        if ((listSubList instanceof Collection) && listSubList.isEmpty()) {
            return false;
        }
        for (String str : listSubList) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string = wk5.n0.q0(str).toString();
            oh5.g gVar = j0.f211379e;
            if (((wk5.t) j0.f211379e.getValue()).d(string)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(String stackTrace, int i16) {
        Collection collectionI0;
        kotlin.jvm.internal.o.g(stackTrace, "stackTrace");
        List listE = new wk5.t("\n").e(stackTrace, 0);
        if (listE.isEmpty()) {
            collectionI0 = ph5.p0.f327427d;
        } else {
            ListIterator listIterator = listE.listIterator(listE.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            collectionI0 = ph5.p0.f327427d;
        }
        ArrayList arrayList = (ArrayList) ph5.n0.T0(collectionI0);
        int size = arrayList.size();
        if (size <= i16) {
            i16 = size;
        }
        List<String> listSubList = arrayList.subList(0, i16);
        if ((listSubList instanceof Collection) && listSubList.isEmpty()) {
            return false;
        }
        for (String str : listSubList) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string = wk5.n0.q0(str).toString();
            oh5.g gVar = j0.f211379e;
            if (((wk5.t) j0.f211380f.getValue()).d(string)) {
                return true;
            }
        }
        return false;
    }
}
