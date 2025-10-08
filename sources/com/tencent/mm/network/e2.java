package com.tencent.mm.network;

import android.util.Xml;
import com.tencent.mars.mm.MMLogic;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes11.dex */
public abstract class e2 {
    public static void a(String str) {
        boolean z16;
        boolean z17;
        boolean zContains;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMDisasterInfoHandle", "onDisasterNodeNotify:\n" + str, null);
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        ArrayList arrayList = new ArrayList();
        try {
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            int eventType = xmlPullParserNewPullParser.getEventType();
            while (true) {
                z16 = true;
                if (eventType == 1) {
                    break;
                }
                if (eventType == 2 && "host".equals(xmlPullParserNewPullParser.getName())) {
                    arrayList.add(xmlPullParserNewPullParser.nextText());
                }
                eventType = xmlPullParserNewPullParser.next();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMDisasterInfoHandle", "host " + ((String) it.next()), null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMDisasterInfoHandle", "compareDisasterHost", null);
            if (arrayList.size() == 0) {
                return;
            }
            g1 g1VarC = u2.c();
            if (g1VarC == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMDisasterInfoHandle", "autoAuth is null", null);
                return;
            }
            AccInfo accInfo = g1VarC.f67861n;
            if (accInfo == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMDisasterInfoHandle", "accinfo is null", null);
                return;
            }
            if (accInfo.w0(FlattProperty.PROC_MM)) {
                String[] strArr = new String[20];
                MMLogic.getLocalHostList(strArr, FlattProperty.PROC_MM);
                ArrayList arrayList2 = new ArrayList(Arrays.asList(strArr));
                if (arrayList2.size() > 0) {
                    int size = arrayList2.size();
                    Iterator it5 = arrayList.iterator();
                    z17 = false;
                    while (it5.hasNext()) {
                        String str2 = (String) it5.next();
                        int i16 = 0;
                        while (true) {
                            if (i16 < size) {
                                if (arrayList2.get(i16) != null && ((String) arrayList2.get(i16)).equals(str2)) {
                                    z17 = true;
                                    break;
                                }
                                i16++;
                            } else {
                                break;
                            }
                        }
                    }
                } else {
                    z17 = false;
                }
            } else {
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    byte[] bytes = ((String) it6.next()).getBytes();
                    synchronized (accInfo.f67789x) {
                        zContains = accInfo.f67789x.contains(new String(bytes));
                    }
                    if (zContains) {
                        z17 = true;
                        break;
                    }
                }
                z17 = false;
            }
            if (z17) {
                accInfo.v0();
                try {
                    u2.e().post(new d2());
                } catch (Exception e16) {
                    boolean z18 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDisasterInfoHandle", "exception:%s", c4.c(e16));
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMDisasterInfoHandle", "main disaster disasterOccur ", null);
                ql3.f.INSTANCE.idkeyStat(148L, 124L, 1L, false);
                return;
            }
            if (accInfo.w0("axhost")) {
                String[] strArr2 = new String[20];
                MMLogic.getLocalHostList(strArr2, "axhost");
                ArrayList arrayList3 = new ArrayList(Arrays.asList(strArr2));
                int size2 = arrayList3.size();
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    String str3 = (String) it7.next();
                    int i17 = 0;
                    while (true) {
                        if (i17 < size2) {
                            if (arrayList3.get(i17) != null && ((String) arrayList3.get(i17)).equals(str3)) {
                                z17 = true;
                                break;
                            }
                            i17++;
                        } else {
                            break;
                        }
                    }
                }
            } else {
                Iterator it8 = arrayList.iterator();
                while (it8.hasNext()) {
                    if (accInfo.t((String) it8.next())) {
                        break;
                    }
                }
            }
            z16 = z17;
            if (z16) {
                accInfo.v0();
                u2.c().R("");
                ql3.f.INSTANCE.idkeyStat(148L, 125L, 1L, false);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMDisasterInfoHandle", "ax disaster disasterOccur ", null);
            }
        } catch (Exception e17) {
            boolean z19 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMDisasterInfoHandle", "exception:%s", c4.c(e17));
        }
    }
}
