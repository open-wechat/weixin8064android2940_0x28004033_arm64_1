package x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l.o;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f418618a = new HashMap();

    public static void a(kb5.f fVar) {
        String[] strArrSplit;
        if (fVar == null) {
            throw new IllegalArgumentException("lookupResult".concat(" can not be null"));
        }
        o oVar = fVar.f288287e;
        if (!(oVar instanceof nb5.c)) {
            g.b.e("lookupResult.stat is not instanceof StatisticsMerge", new Object[0]);
            return;
        }
        nb5.c cVar = (nb5.c) oVar;
        if (cVar.f309768r) {
            String[] strArrSplit2 = cVar.f309758e.split(",");
            String[] strArrSplit3 = cVar.f309759f.split(",");
            ArrayList arrayList = new ArrayList();
            List listAsList = Arrays.asList(strArrSplit3);
            for (String str : strArrSplit2) {
                if (!listAsList.contains(str)) {
                    arrayList.add(str);
                }
            }
            strArrSplit = (String[]) arrayList.toArray(new String[arrayList.size()]);
        } else {
            strArrSplit = cVar.f309758e.split(",");
        }
        for (String str2 : strArrSplit) {
            HashMap map = (HashMap) f418618a;
            if (map.containsKey(str2)) {
                Object[] objArr = (Object[]) map.get(str2);
                objArr[0] = Integer.valueOf(((Integer) objArr[0]).intValue() + cVar.f309763m.f309754f);
                if (cVar.f309765o) {
                    objArr[2] = Integer.valueOf(((Integer) objArr[2]).intValue() + 1);
                } else {
                    objArr[1] = Integer.valueOf(((Integer) objArr[1]).intValue() + 1);
                }
                map.put(str2, objArr);
            } else if (cVar.f309765o) {
                map.put(str2, new Object[]{Integer.valueOf(cVar.f309763m.f309754f), 0, 1});
            } else {
                map.put(str2, new Object[]{Integer.valueOf(cVar.f309763m.f309754f), 1, 0});
            }
        }
    }
}
