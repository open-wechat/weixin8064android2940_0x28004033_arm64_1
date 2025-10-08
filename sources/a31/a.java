package a31;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class a implements o0 {
    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (h9.Na() == null) {
            m2.s("MicroMsg.AppBrandSearchStorageChangeListener", "onNotifyChange by SysConfigStorage, but sLayoutStorage is null.", null);
            return;
        }
        int i16 = u0Var.f264843b;
        if (i16 == 2 || i16 == 3) {
            LinkedList linkedList = new LinkedList();
            if ("batch".equals(str)) {
                Object obj = u0Var.f264845d;
                if (obj == null || !(obj instanceof List)) {
                    return;
                }
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    linkedList.addAll(h9.Na().G0((String) it.next()));
                }
            } else {
                linkedList.addAll(h9.Na().G0(u0Var.f264845d.toString()));
            }
            if (linkedList.isEmpty()) {
                return;
            }
            h9.Na().doNotify("batch", 3, linkedList);
            return;
        }
        if (i16 != 5) {
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        if ("batch".equals(str)) {
            Object obj2 = u0Var.f264845d;
            if (obj2 == null || !(obj2 instanceof List)) {
                return;
            }
            Iterator it5 = ((List) obj2).iterator();
            while (it5.hasNext()) {
                linkedList2.addAll(h9.Na().G0((String) it5.next()));
            }
        } else {
            linkedList2.addAll(h9.Na().G0(u0Var.f264845d.toString()));
        }
        if (linkedList2.isEmpty()) {
            return;
        }
        h9.Na().doNotify("batch", 5, linkedList2);
    }
}
