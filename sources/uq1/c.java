package uq1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class c implements sj.c {
    public void a(View view, Map map) {
        Map map2;
        if (view == null || map == null) {
            return;
        }
        String strM = br1.a.m(view);
        if (!ym5.l.e(strM)) {
            map.put("view_id", strM);
        }
        cr1.c cVarL = br1.a.l(view, false);
        if (cVarL == null || (map2 = cVarL.f205527c) == null) {
            map2 = null;
        }
        if (map2 != null && !((ConcurrentHashMap) map2).isEmpty()) {
            map.putAll(map2);
        }
        String[] strArr = {"view_clk", "view_double_tap", "view_long_press", "view_scroll", "view_exp", "view_unexp"};
        for (int i16 = 0; i16 < 6; i16++) {
            Map mapB = er1.b.b(strArr[i16], br1.a.l(view, false));
            if (mapB != null && !((HashMap) mapB).isEmpty()) {
                map.putAll(mapB);
            }
        }
    }

    public List b() {
        qr1.e eVarFa = qr1.e.fa();
        eVarFa.getClass();
        ArrayList arrayList = new ArrayList();
        bs1.a aVar = eVarFa.f339251f;
        aVar.iterator();
        while (aVar.hasNext()) {
            arrayList.add((View) aVar.next());
        }
        return arrayList;
    }
}
