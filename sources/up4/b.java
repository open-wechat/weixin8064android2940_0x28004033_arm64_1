package up4;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.Map;
import s.e;

/* loaded from: classes.dex */
public enum b {
    ;

    public static String a(Map map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "null";
            }
            sb6.append(str);
            sb6.append(" : ");
            List<String> list = (List) entry.getValue();
            if (list != null && list.size() > 0) {
                for (String str2 : list) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb6.append(str2);
                    sb6.append("|");
                }
            }
            sb6.append("\n");
        }
        return sb6.toString();
    }

    public static b valueOf(String str) {
        e.a(Enum.valueOf(b.class, str));
        return null;
    }
}
