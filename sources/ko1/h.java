package ko1;

import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes10.dex */
public abstract class h {
    public static final b a(String str, int[] iArr, long j16, long j17, Boolean bool, int i16, boolean z16, boolean z17, CancellationSignal cancellationSignal, Map userTypeCache) {
        int[] iArrP0;
        kotlin.jvm.internal.o.g(userTypeCache, "userTypeCache");
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        ArrayList arrayList = new ArrayList(3);
        xl1.h hVar = new xl1.h();
        xl1.i iVarL = vl1.x.f384279a.l();
        if (iArr == null) {
            iArrP0 = null;
        } else {
            TreeSet treeSet = new TreeSet();
            for (int i17 : iArr) {
                treeSet.add(Integer.valueOf(i17));
            }
            if (treeSet.contains(23)) {
                treeSet.add(20);
            }
            if (treeSet.contains(3)) {
                treeSet.add(1);
            }
            iArrP0 = ph5.n0.P0(treeSet);
        }
        f fVar = new f(iVarL.v2(str, j17, j16, iArrP0, false, false, null, cancellationSignal), hashSet, iArr, hVar);
        arrayList.add(fVar);
        g gVar = new g(hashSet);
        if (iArr == null || xl1.h.F0(iArr, 23)) {
            arrayList.add(new j65.e(xl1.d.a("c2c_origin_image", null, iArr, xl1.b.f424660d), gVar));
        }
        if (iArr == null || xl1.h.F0(iArr, 3)) {
            arrayList.add(new j65.e(xl1.d.a("c2c_origin_video", null, iArr, xl1.c.f424661d), gVar));
        }
        return new e(fVar, arrayList, hVar, bool, z17, i16, userTypeCache, o3VarFa, z16, map, wVar);
    }
}
