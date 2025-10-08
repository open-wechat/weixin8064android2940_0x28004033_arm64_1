package xz1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import wq4.jm0;

/* loaded from: classes3.dex */
public abstract class d {
    public static void a(Map map, jm0 jm0Var) {
        LinkedList linkedList;
        if (map == null || jm0Var == null) {
            m2.s("MicroMsg.FavTagParser", "maps is null or item is null", null);
            return;
        }
        jm0Var.f402530e.clear();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            linkedList = jm0Var.f402530e;
            if (i17 >= 1024) {
                break;
            }
            StringBuilder sb6 = new StringBuilder(".favitem.taglist.tag");
            sb6.append(i17 > 0 ? Integer.valueOf(i17) : "");
            String str = (String) map.get(sb6.toString());
            if (str == null) {
                break;
            }
            linkedList.add(str);
            i17++;
        }
        int i18 = 0;
        while (i18 < 1024) {
            StringBuilder sb7 = new StringBuilder(".favitem.tagidlist.tagid");
            sb7.append(i18 > 0 ? Integer.valueOf(i18) : "");
            int iO = x8.O((String) map.get(sb7.toString()), -1);
            if (iO > 0) {
                jm0Var.f402531f.add(Integer.valueOf(iO));
            }
            i18++;
        }
        linkedList.isEmpty();
        LinkedList linkedList2 = jm0Var.f402529d;
        linkedList2.clear();
        while (i16 < 1024) {
            StringBuilder sb8 = new StringBuilder(".favitem.recommendtaglist.tag");
            sb8.append(i16 > 0 ? Integer.valueOf(i16) : "");
            String str2 = (String) map.get(sb8.toString());
            if (str2 == null) {
                break;
            }
            linkedList2.add(str2);
            i16++;
        }
        linkedList2.isEmpty();
    }
}
