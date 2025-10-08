package ha4;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import nt0.g9;
import wq4.nh5;
import wq4.sc6;

/* loaded from: classes4.dex */
public class g0 implements f {

    /* renamed from: a */
    public int f260285a = 0;

    /* renamed from: c */
    public final ArrayList f260287c = new ArrayList(1);

    /* renamed from: d */
    public final Queue f260288d = new LinkedList();

    /* renamed from: e */
    public final HashMap f260289e = new HashMap();

    /* renamed from: b */
    public final j0[] f260286b = new j0[1];

    public g0(c0 c0Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x010c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.g0.a():void");
    }

    public void b(int i16, int i17, int i18, String str, SparseArray sparseArray, LinkedList linkedList) {
        HashMap map;
        com.tencent.mm.protobuf.g gVar;
        this.f260285a--;
        if (linkedList == null || sparseArray.size() != linkedList.size()) {
            map = new HashMap();
            for (int i19 = 0; i19 < sparseArray.size(); i19++) {
                map.put(((f0) sparseArray.valueAt(i19)).f260273d, Integer.valueOf(((f0) sparseArray.valueAt(i19)).f260279j));
            }
        } else {
            map = null;
        }
        HashMap map2 = this.f260289e;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sc6 sc6Var = (sc6) it.next();
                f0 f0Var = (f0) sparseArray.get(sc6Var.f409799d);
                if (f0Var == null) {
                    m2.s("MicroMsg.TranslateServiceManager", "[onTranslateEnd] message is null! %s %s %s", Integer.valueOf(sc6Var.f409799d), Integer.valueOf(sc6Var.f409801f), x8.G1(sc6Var.f409800e));
                } else {
                    String strA = sc6Var.f409800e;
                    if (f0Var.f260278i == 1) {
                        String str2 = f0Var.f260281l;
                        strA = g9.A(strA, str2);
                        f0Var.f260270a = g9.A(f0Var.f260270a, str2);
                    }
                    f0Var.f260272c = strA;
                    f0Var.f260280k = sc6Var.f409801f;
                    f0Var.f260275f = sc6Var.f409802g;
                    nh5 nh5Var = sc6Var.f409803h;
                    f0Var.f260276g = (nh5Var == null || (gVar = nh5Var.f405660f) == null) ? null : gVar.f181696a;
                    f0Var.f260277h = sc6Var.f409804i;
                    String str3 = f0Var.f260273d;
                    map2.remove(str3);
                    if (map != null) {
                        map.remove(str3);
                    }
                }
            }
        } else {
            for (int i26 = 0; i26 < sparseArray.size(); i26++) {
                f0 f0Var2 = (f0) sparseArray.valueAt(i26);
                if (f0Var2.f260278i == 1) {
                    f0Var2.f260270a = g9.A(f0Var2.f260270a, f0Var2.f260281l);
                }
            }
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : map.entrySet()) {
                map2.remove(entry.getKey());
                entry.getKey();
                entry.getValue();
            }
        }
        Iterator it5 = this.f260287c.iterator();
        while (it5.hasNext()) {
            da4.f fVar = (da4.f) ((d0) it5.next());
            fVar.getClass();
            for (int i27 = 0; i27 < sparseArray.size(); i27++) {
                f0 f0Var3 = (f0) sparseArray.valueAt(i27);
                if (f0Var3 != null) {
                    fVar.f209561a.f209563e.a(new da4.e(fVar, i18, f0Var3));
                }
            }
        }
        a();
    }
}
