package vw1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.ce0;
import wq4.de0;
import wq4.ee0;
import wq4.je0;
import wq4.ke0;
import wq4.le0;
import wq4.me0;
import ym5.l;

/* loaded from: classes8.dex */
public abstract class c {
    public static List a(de0 de0Var) {
        if (de0Var == null) {
            return null;
        }
        LinkedList linkedList = de0Var.f397300d;
        if (linkedList.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ce0 ce0Var = (ce0) it.next();
            a aVar = new a();
            aVar.f387020s = ce0Var.f396348e;
            aVar.f387021t = ce0Var.f396349f;
            aVar.f387019r = ce0Var.f396347d;
            arrayList.add(aVar);
        }
        return arrayList;
    }

    public static Map b(ke0 ke0Var) {
        if (ke0Var == null) {
            return null;
        }
        LinkedList linkedList = ke0Var.f403071d;
        if (linkedList.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            je0 je0Var = (je0) it.next();
            if (!l.e(je0Var.f402295d)) {
                ww1.b bVar = new ww1.b();
                bVar.f417760a = je0Var.f402295d;
                bVar.f417761b = je0Var.f402296e;
                bVar.f417762c = je0Var.f402297f;
                bVar.f417763d = je0Var.f402298g;
                bVar.f417765f = je0Var.f402300i;
                bVar.f417769j = je0Var.f402307s;
                bVar.f417766g = je0Var.f402305q;
                bVar.f417767h = je0Var.f402304p;
                bVar.f417768i = je0Var.f402301m;
                bVar.f417770k = je0Var.f402302n;
                bVar.f417771l = je0Var.f402308t;
                bVar.f417773n = je0Var.f402306r;
                bVar.f417764e = new ArrayList();
                Iterator it5 = je0Var.f402299h.iterator();
                while (it5.hasNext()) {
                    ee0 ee0Var = (ee0) it5.next();
                    ww1.a aVar = new ww1.a();
                    aVar.f417757a = ee0Var.f398117d;
                    aVar.f417759c = ee0Var.f398119f;
                    aVar.f417758b = ee0Var.f398118e;
                    bVar.f417764e.add(aVar);
                }
                map.put(bVar.f417760a, bVar);
            }
        }
        return map;
    }

    public static Map c(me0 me0Var) {
        if (me0Var == null) {
            return null;
        }
        LinkedList linkedList = me0Var.f404862d;
        if (linkedList.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            le0 le0Var = (le0) it.next();
            if (!l.e(le0Var.f403991d)) {
                ww1.c cVar = new ww1.c();
                String str = le0Var.f403991d;
                cVar.f417774a = str;
                cVar.f417775b = le0Var.f403992e;
                cVar.f417776c = le0Var.f403993f;
                cVar.f417777d = le0Var.f403998n;
                cVar.f417781h = le0Var.f403996i;
                cVar.f417778e = le0Var.f403994g;
                cVar.f417779f = le0Var.f403997m;
                cVar.f417780g = le0Var.f403995h;
                map.put(str, cVar);
            }
        }
        return map;
    }
}
