package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    public String f149482b;

    /* renamed from: c, reason: collision with root package name */
    public int f149483c;

    /* renamed from: d, reason: collision with root package name */
    public String f149484d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f149485e;

    /* renamed from: a, reason: collision with root package name */
    public int f149481a = 1;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f149486f = new LinkedList();

    public static a a(Map map, String str) {
        int iO = x8.O((String) map.get(str + ".$type"), 0);
        a aVar = new a(iO);
        aVar.f149453a = iO;
        String str2 = (String) map.get(str + ".statid");
        if (str2 == null) {
            str2 = "";
        }
        aVar.f149466n = str2;
        String str3 = (String) map.get(str + ".name");
        if (str3 == null) {
            str3 = "";
        }
        aVar.f149454b = str3;
        String str4 = (String) map.get(str + ".desc");
        if (str4 == null) {
            str4 = "";
        }
        aVar.f149455c = str4;
        String str5 = (String) map.get(str + ".digest");
        if (str5 == null) {
            str5 = "";
        }
        aVar.f149459g = str5;
        aVar.f149460h = x8.O((String) map.get(str + ".showtype"), 0);
        String str6 = (String) map.get(str + ".image");
        if (str6 == null) {
            str6 = "";
        }
        aVar.f149461i = str6;
        String str7 = (String) map.get(str + ".$key");
        if (str7 == null) {
            str7 = "";
        }
        aVar.f149472t = str7;
        String str8 = (String) map.get(str + ".iconurl");
        if (str8 == null) {
            str8 = "";
        }
        aVar.f149475w = str8;
        if (iO == 1) {
            String str9 = (String) map.get(str + ".link");
            aVar.f149456d = str9 != null ? str9 : "";
            return aVar;
        }
        if (iO == 2) {
            String str10 = (String) map.get(str + ".username");
            if (str10 == null) {
                str10 = "";
            }
            aVar.f149457e = str10;
            String str11 = (String) map.get(str + ".nickname");
            if (str11 == null) {
                str11 = "";
            }
            aVar.f149458f = str11;
            String str12 = (String) map.get(str + ".strbeforefollow");
            if (str12 == null) {
                str12 = "";
            }
            aVar.f149470r = str12;
            String str13 = (String) map.get(str + ".strafterfollow");
            aVar.f149471s = str13 != null ? str13 : "";
            return aVar;
        }
        if (iO == 3) {
            String str14 = (String) map.get(str + ".thumburl");
            if (str14 == null) {
                str14 = "";
            }
            aVar.f149462j = str14;
            String str15 = (String) map.get(str + ".link");
            aVar.f149456d = str15 != null ? str15 : "";
            return aVar;
        }
        if (iO == 4) {
            String str16 = (String) map.get(str + ".thumburl");
            if (str16 == null) {
                str16 = "";
            }
            aVar.f149462j = str16;
            String str17 = (String) map.get(str + ".username");
            if (str17 == null) {
                str17 = "";
            }
            aVar.f149457e = str17;
            String str18 = (String) map.get(str + ".nickname");
            aVar.f149458f = str18 != null ? str18 : "";
            return aVar;
        }
        if (iO == 5) {
            String str19 = (String) map.get(str + ".wifiurl");
            if (str19 == null) {
                str19 = "";
            }
            aVar.f149463k = str19;
            String str20 = (String) map.get(str + ".wapurl");
            if (str20 == null) {
                str20 = "";
            }
            aVar.f149464l = str20;
            String str21 = (String) map.get(str + ".weburl");
            aVar.f149465m = str21 != null ? str21 : "";
            if (x8.K0(aVar.f149463k) && x8.K0(aVar.f149464l) && x8.K0(aVar.f149465m)) {
                return null;
            }
            return aVar;
        }
        if (iO == 6) {
            return aVar;
        }
        if (iO == 7) {
            String str22 = (String) map.get(str + ".thumburl");
            aVar.f149462j = str22 != null ? str22 : "";
            return aVar;
        }
        if (iO == 9) {
            String str23 = (String) map.get(str + ".productid");
            aVar.f149467o = str23 != null ? str23 : "";
            return aVar;
        }
        if (iO == 8) {
            String str24 = (String) map.get(str + ".cardext");
            if (str24 == null) {
                str24 = "";
            }
            aVar.f149468p = str24;
            String str25 = (String) map.get(str + ".cardid");
            aVar.f149469q = str25 != null ? str25 : "";
            return aVar;
        }
        if (iO == 10) {
            String str26 = (String) map.get(str + ".id");
            aVar.f149467o = str26 != null ? str26 : "";
            return aVar;
        }
        if (iO == 12) {
            String str27 = (String) map.get(str + ".image");
            if (str27 == null) {
                str27 = "";
            }
            aVar.f149462j = str27;
            String str28 = (String) map.get(str + ".link");
            aVar.f149456d = str28 != null ? str28 : "";
            return aVar;
        }
        if (iO != 22) {
            if (iO == 21) {
                String str29 = (String) map.get(str + ".referkey");
                aVar.f149474v = str29 != null ? str29 : "";
                return aVar;
            }
            String str30 = (String) map.get(str + ".link");
            aVar.f149456d = str30 != null ? str30 : "";
            return aVar;
        }
        String str31 = (String) map.get(str + ".content");
        if (str31 == null) {
            str31 = "";
        }
        aVar.f149473u = str31;
        String str32 = (String) map.get(str + ".link");
        if (str32 == null) {
            str32 = "";
        }
        aVar.f149456d = str32;
        String str33 = (String) map.get(str + ".nickname");
        if (str33 == null) {
            str33 = "";
        }
        aVar.f149458f = str33;
        String str34 = (String) map.get(str + ".image");
        aVar.f149462j = str34 != null ? str34 : "";
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0170, code lost:
    
        r6.f149485e = r13;
        r1.add(r6);
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.LinkedList b(java.util.Map r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.b.b(java.util.Map, java.lang.String):java.util.LinkedList");
    }
}
