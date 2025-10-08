package t;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f360029a = Pattern.compile("(.*),(.*)\\|(.*)");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f360030b = Pattern.compile("(.*)\\.:(.*),(.*)\\|(.*)");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f360031c = Pattern.compile("(.*),(.*)-(.*),(.*)\\|(.*)");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f360032d = Pattern.compile("(.*)\\.:(.*),(.*)-(.*),(.*)\\|(.*)");

    public static a a(int i16, String str) {
        String[] strArr;
        String str2;
        a aVar;
        if (TextUtils.isEmpty(str)) {
            return a.f360024d;
        }
        String[] strArrSplit = str.split("\n");
        String str3 = ",";
        String str4 = "";
        int i17 = 2;
        int i18 = 1;
        if (i16 != 3) {
            HashMap map = new HashMap();
            if (strArrSplit.length <= 1) {
                Matcher matcher = f360029a.matcher(str);
                if (!matcher.matches() || 3 != matcher.groupCount()) {
                    return a.f360024d;
                }
                try {
                    String strGroup = matcher.group(3);
                    String[] strArrSplit2 = matcher.group(1).split(";");
                    map.put("onehost", Integer.valueOf(Integer.parseInt(matcher.group(2))));
                    return new a(i16, strGroup, strArrSplit2, map);
                } catch (Exception e16) {
                    g.b.a(5, e16, "Parse external response failed", new Object[0]);
                    return a.f360024d;
                }
            }
            ArrayList arrayList = new ArrayList();
            int length = strArrSplit.length;
            String str5 = "";
            int i19 = 0;
            while (i19 < length) {
                Matcher matcher2 = f360030b.matcher(strArrSplit[i19]);
                if (matcher2.matches() && 4 == matcher2.groupCount()) {
                    try {
                        String strGroup2 = matcher2.group(1);
                        String str6 = matcher2.group(4) + str3;
                        String[] strArrSplit3 = matcher2.group(2).split(";");
                        int length2 = strArrSplit3.length;
                        int i26 = 0;
                        while (i26 < length2) {
                            arrayList.add(strGroup2 + ":" + strArrSplit3[i26]);
                            i26++;
                            strArrSplit = strArrSplit;
                            str3 = str3;
                        }
                        strArr = strArrSplit;
                        str2 = str3;
                        map.put(strGroup2, Integer.valueOf(Integer.parseInt(matcher2.group(3))));
                        str5 = str6;
                    } catch (Exception e17) {
                        g.b.a(5, e17, "Parse external response failed", new Object[0]);
                        return a.f360024d;
                    }
                } else {
                    strArr = strArrSplit;
                    str2 = str3;
                }
                i19++;
                strArrSplit = strArr;
                str3 = str2;
            }
            return arrayList.size() == 0 ? a.f360024d : new a(i16, str5, (String[]) arrayList.toArray(new String[arrayList.size()]), map);
        }
        HashMap map2 = new HashMap();
        if (strArrSplit.length <= 1) {
            try {
                Matcher matcher3 = f360031c.matcher(strArrSplit[0]);
                if (matcher3.matches() && 5 == matcher3.groupCount()) {
                    String strGroup3 = matcher3.group(5);
                    String[] strArrSplit4 = matcher3.group(1).split(";");
                    String[] strArrSplit5 = matcher3.group(3).split(";");
                    map2.put("onehost", Integer.valueOf(Math.min(Integer.parseInt(matcher3.group(2)), Integer.parseInt(matcher3.group(4)))));
                    aVar = new a(strGroup3, strArrSplit4, strArrSplit5, map2);
                } else {
                    aVar = a.f360024d;
                }
                return aVar;
            } catch (Exception unused) {
                return a.f360024d;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length3 = strArrSplit.length;
        int i27 = 0;
        while (i27 < length3) {
            Matcher matcher4 = f360032d.matcher(strArrSplit[i27]);
            if (matcher4.matches() && 6 == matcher4.groupCount()) {
                try {
                    String strGroup4 = matcher4.group(i18);
                    String str7 = matcher4.group(6) + ",";
                    String[] strArrSplit6 = matcher4.group(i17).split(";");
                    String[] strArrSplit7 = matcher4.group(4).split(";");
                    map2.put(strGroup4, Integer.valueOf(Math.min(Integer.parseInt(matcher4.group(3)), Integer.parseInt(matcher4.group(5)))));
                    int i28 = 0;
                    for (int length4 = strArrSplit6.length; i28 < length4; length4 = length4) {
                        arrayList2.add(strGroup4 + ":" + strArrSplit6[i28]);
                        i28++;
                    }
                    for (String str8 : strArrSplit7) {
                        arrayList3.add(strGroup4 + ":" + str8);
                    }
                    str4 = str7;
                } catch (Exception e18) {
                    g.b.a(5, e18, "Parse external response failed", new Object[0]);
                    return a.f360024d;
                }
            }
            i27++;
            i17 = 2;
            i18 = 1;
        }
        return (arrayList2.size() == 0 && arrayList3.size() == 0) ? a.f360024d : new a(str4, (String[]) arrayList2.toArray(new String[arrayList2.size()]), (String[]) arrayList3.toArray(new String[arrayList3.size()]), map2);
    }
}
