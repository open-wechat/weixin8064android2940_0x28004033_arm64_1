package kk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes6.dex */
public abstract class y {

    /* renamed from: a */
    public static final Map f291109a = new HashMap();

    public static String a(Map map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        int iIntValue = ((Integer) Collections.max(map.keySet())).intValue();
        int iMin = Math.min(iIntValue, 200);
        StringBuffer stringBuffer = new StringBuffer();
        for (int iIntValue2 = ((Integer) Collections.min(map.keySet())).intValue(); iIntValue2 <= iMin; iIntValue2++) {
            Object obj = map.get(Integer.valueOf(iIntValue2));
            if (obj == null) {
                stringBuffer.append("");
            } else {
                stringBuffer.append(obj);
            }
            stringBuffer.append(",");
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(String str, z zVar) {
        if (x8.K0(str)) {
            return;
        }
        TreeMap treeMap = new TreeMap(new x());
        if (zVar != null) {
            Map mapK1 = zVar.K1();
            if (mapK1 != null) {
                treeMap.putAll(mapK1);
            }
            Map mapS5 = zVar.s5();
            if (mapS5 != null) {
                treeMap.putAll(mapS5);
            }
        }
        Map map = (Map) ((HashMap) f291109a).remove(str);
        if (map != 0) {
            map.putAll(treeMap);
            treeMap = map;
        }
        boolean zBooleanValue = treeMap.containsKey(1000) ? ((Boolean) treeMap.remove(1000)).booleanValue() : true;
        String strA = a(treeMap);
        m2.j("MicroMsg.GameWebReport", "report web performance. isReportNow: %b, reportData: [%s]", Boolean.valueOf(zBooleanValue), strA);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.e(16142, strA, zBooleanValue, false);
    }
}
