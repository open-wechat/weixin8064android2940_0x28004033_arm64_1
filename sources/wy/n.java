package wy;

import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final List a(List arrMenuItem) {
        o oVar;
        kotlin.jvm.internal.o.g(arrMenuItem, "arrMenuItem");
        ArrayList arrayList = new ArrayList();
        Iterator it = arrMenuItem.iterator();
        while (it.hasNext()) {
            JSONObject jsonObject = (JSONObject) it.next();
            kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
            int iOptInt = jsonObject.optInt(d4.COL_ID, -1);
            boolean z16 = jsonObject.optInt("disable") > 0;
            b bVar = b.f418080f;
            if (iOptInt == 1) {
                oVar = new o(bVar, null, z16, 2, null);
            } else {
                b bVar2 = b.f418081g;
                if (iOptInt == 2) {
                    oVar = new o(bVar2, null, z16, 2, null);
                } else {
                    b bVar3 = b.f418082h;
                    if (iOptInt == 3) {
                        oVar = new o(bVar3, null, z16, 2, null);
                    } else {
                        b bVar4 = b.f418083i;
                        if (iOptInt == 4) {
                            oVar = new o(bVar4, null, z16, 2, null);
                        } else {
                            oVar = iOptInt == 5 ? new o(b.f418084m, null, false, 6, null) : null;
                        }
                    }
                }
            }
            if (oVar != null) {
                arrayList.add(oVar);
            }
        }
        return arrayList;
    }
}
