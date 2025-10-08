package u21;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes8.dex */
public class f0 implements tn5.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w21.b f369122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f369123e;

    public f0(i0 i0Var, w21.b bVar) {
        this.f369123e = i0Var;
        this.f369122d = bVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        t21.c cVar = (t21.c) obj;
        if (cVar == null || cVar.f360308f == null || cVar.f360309g == null) {
            return;
        }
        i0 i0Var = this.f369123e;
        ((HashSet) i0Var.f369141g).remove(cVar.f360303a);
        t21.h hVar = new t21.h(cVar);
        boolean z16 = true;
        int i16 = 0;
        if (!((hVar.f360319c == null || hVar.f360320d == null) ? false : true)) {
            hVar = null;
        }
        if (hVar == null) {
            return;
        }
        String strC = i0Var.c(this.f369122d.a("USN"));
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        hVar.f360317a.getClass();
        t21.b bVarB = t21.b.b();
        if (bVarB.f360300a) {
            return;
        }
        HashMap map = (HashMap) bVarB.f360301b;
        if (map.containsKey(strC)) {
            t21.h hVar2 = (t21.h) map.get(strC);
            if (hVar2 != null && hVar2.equals(hVar)) {
                return;
            } else {
                z16 = false;
            }
        }
        map.put(strC, hVar);
        while (true) {
            ArrayList arrayList = (ArrayList) bVarB.f360302c;
            if (i16 >= arrayList.size()) {
                return;
            }
            t21.a aVar = (t21.a) arrayList.get(i16);
            if (aVar != null) {
                if (z16) {
                    aVar.z2(hVar);
                } else {
                    aVar.N2(hVar);
                }
                i16++;
            } else {
                arrayList.remove(i16);
            }
        }
    }
}
