package om;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import km.l0;

/* loaded from: classes7.dex */
public class f implements s53.a0 {
    @Override // s53.a0
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        ArrayList arrayList;
        boolean z16;
        boolean zUpdate;
        if (e0Var == null || d0Var == null || !"delete".equals(d0Var.f351945b) || (arrayList = d0Var.f351946c) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (l0.a((i8) it.next())) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            rm.i iVarGa = ((nm.j) n0.c(nm.j.class)).ga();
            String str = d0Var.f351944a;
            rm.h hVarX0 = iVarGa.x0(str);
            if (hVarX0 == null || hVarX0.field_queryState == 0) {
                zUpdate = false;
            } else {
                hVarX0.field_queryState = 0;
                zUpdate = ((nm.j) n0.c(nm.j.class)).ga().update(hVarX0, new String[0]);
            }
            Object[] objArr = new Object[3];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            objArr[1] = hVarX0 == null ? "null" : "not_null";
            objArr[2] = Boolean.valueOf(zUpdate);
            m2.j("ChatroomUIMsgListener", "onNotifyChange roomName:%s groupTools:%s result:%s", objArr);
        }
    }
}
