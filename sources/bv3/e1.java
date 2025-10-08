package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes4.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final e1 f18258a = new e1();

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f18259b = new ThreadLocal();

    public static final boolean a(z0 z0Var, String str) {
        z0 z0Var2;
        SnsMethodCalculate.markStartTimeMs("deleteNodeByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        if (z0Var == null) {
            SnsMethodCalculate.markEndTimeMs("deleteNodeByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return false;
        }
        oh5.l lVarE = f18258a.e(z0Var, str);
        Object obj = lVarE != null ? lVarE.f319908e : null;
        List listC = (lVarE == null || (z0Var2 = (z0) lVarE.f319907d) == null) ? null : z0Var2.c();
        if (obj == null || listC == null || !(obj instanceof z0)) {
            m2.e("AD.XMLUtil", "remove failed", null);
            SnsMethodCalculate.markEndTimeMs("deleteNodeByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return false;
        }
        boolean zRemove = listC.remove(obj);
        SnsMethodCalculate.markEndTimeMs("deleteNodeByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        return zRemove;
    }

    public static final z0 b(z0 z0Var) {
        SnsMethodCalculate.markStartTimeMs("findAdXml", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        if (z0Var == null) {
            SnsMethodCalculate.markEndTimeMs("findAdXml", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("findOneTagWithRoot$default", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        SnsMethodCalculate.markStartTimeMs("findOneTagWithRoot", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        try {
            if (kotlin.jvm.internal.o.b(z0Var.b(), gl.m.COL_ADXML)) {
                SnsMethodCalculate.markEndTimeMs("findOneTagWithRoot", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            } else {
                z0Var = f18258a.d(z0Var, gl.m.COL_ADXML, 0, 0);
                SnsMethodCalculate.markEndTimeMs("findOneTagWithRoot", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            }
        } catch (Throwable th6) {
            m2.n("AD.XMLUtil", th6, "findOneTag() called with: findTagName = adxml", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("findOneTagWithRoot", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            z0Var = null;
        }
        SnsMethodCalculate.markEndTimeMs("findOneTagWithRoot$default", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        SnsMethodCalculate.markEndTimeMs("findAdXml", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        return z0Var;
    }

    public static final z0 c(z0 z0Var, String str) {
        SnsMethodCalculate.markStartTimeMs("findByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        if (z0Var == null) {
            SnsMethodCalculate.markEndTimeMs("findByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return null;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("findByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return null;
        }
        oh5.l lVarE = f18258a.e(z0Var, str);
        Object obj = lVarE != null ? lVarE.f319908e : null;
        z0 z0Var2 = obj instanceof z0 ? (z0) obj : null;
        SnsMethodCalculate.markEndTimeMs("findByPath", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        return z0Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final bv3.z0 f(java.lang.String r9) {
        /*
            java.lang.String r0 = "readXmlNode"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.utils.XMLUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "readXmlNodeInternal"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            r3 = 0
            r4 = 0
            if (r9 != 0) goto L18
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L15:
            r5 = r3
            goto L89
        L18:
            kotlin.jvm.internal.h0 r5 = new kotlin.jvm.internal.h0     // Catch: java.lang.Throwable -> L7a
            r5.<init>()     // Catch: java.lang.Throwable -> L7a
            java.lang.ThreadLocal r6 = bv3.e1.f18259b     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r7 = r6.get()     // Catch: java.lang.Throwable -> L7a
            r5.f292782d = r7     // Catch: java.lang.Throwable -> L7a
            if (r7 != 0) goto L34
            org.xmlpull.v1.XmlPullParserFactory r7 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: java.lang.Throwable -> L7a
            org.xmlpull.v1.XmlPullParser r7 = r7.newPullParser()     // Catch: java.lang.Throwable -> L7a
            r5.f292782d = r7     // Catch: java.lang.Throwable -> L7a
            r6.set(r7)     // Catch: java.lang.Throwable -> L7a
        L34:
            java.lang.Object r6 = r5.f292782d     // Catch: java.lang.Throwable -> L7a
            r7 = r6
            org.xmlpull.v1.XmlPullParser r7 = (org.xmlpull.v1.XmlPullParser) r7     // Catch: java.lang.Throwable -> L7a
            if (r7 != 0) goto L3f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> L7a
            goto L15
        L3f:
            org.xmlpull.v1.XmlPullParser r6 = (org.xmlpull.v1.XmlPullParser) r6     // Catch: java.lang.Throwable -> L7a
            java.io.StringReader r7 = new java.io.StringReader     // Catch: java.lang.Throwable -> L7a
            r7.<init>(r9)     // Catch: java.lang.Throwable -> L7a
            r6.setInput(r7)     // Catch: java.lang.Throwable -> L7a
            kotlin.jvm.internal.f0 r6 = new kotlin.jvm.internal.f0     // Catch: java.lang.Throwable -> L7a
            r6.<init>()     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r7 = r5.f292782d     // Catch: java.lang.Throwable -> L7a
            org.xmlpull.v1.XmlPullParser r7 = (org.xmlpull.v1.XmlPullParser) r7     // Catch: java.lang.Throwable -> L7a
            int r7 = r7.getEventType()     // Catch: java.lang.Throwable -> L7a
            r6.f292775d = r7     // Catch: java.lang.Throwable -> L7a
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7a
            r7.<init>()     // Catch: java.lang.Throwable -> L7a
            g(r6, r5, r7)     // Catch: java.lang.Throwable -> L7a
            int r5 = r7.size()     // Catch: java.lang.Throwable -> L7a
            if (r5 <= 0) goto L76
            java.lang.Object r5 = r7.get(r4)     // Catch: java.lang.Throwable -> L7a
            boolean r6 = r5 instanceof bv3.z0     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L71
            bv3.z0 r5 = (bv3.z0) r5     // Catch: java.lang.Throwable -> L7a
            goto L72
        L71:
            r5 = r3
        L72:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> L7a
            goto L89
        L76:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> L7a
            goto L15
        L7a:
            r5 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.String r7 = "AD.XMLUtil"
            java.lang.String r8 = "readXmlNode() called"
            com.tencent.mm.sdk.platformtools.m2.n(r7, r5, r8, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L15
        L89:
            r2 = 1967(0x7af, float:2.756E-42)
            if (r5 != 0) goto Lb4
            com.tencent.mm.plugin.report.service.g0 r6 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r7 = 6
            r6.y(r2, r7)
            if (r9 == 0) goto L9d
            java.lang.String r2 = ","
            java.lang.String r3 = ";"
            java.lang.String r3 = wk5.i0.r(r9, r2, r3, r4)
        L9d:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = ""
            r9.<init>(r2)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            java.lang.String r2 = "report_xml_node_utils_error"
            java.lang.String r3 = "0"
            pw3.d0.b(r2, r3, r4, r4, r9)
            goto Lba
        Lb4:
            com.tencent.mm.plugin.report.service.g0 r9 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r3 = 7
            r9.y(r2, r3)
        Lba:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: bv3.e1.f(java.lang.String):bv3.z0");
    }

    public static final void g(kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var, List list) throws XmlPullParserException, IOException {
        LinkedHashMap linkedHashMap;
        Object a1Var;
        SnsMethodCalculate.markStartTimeMs("readXmlNodeInternal$readNode", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        while (f0Var.f292775d != 1) {
            int next = ((XmlPullParser) h0Var.f292782d).next();
            f0Var.f292775d = next;
            if (next != 2) {
                if (next == 3) {
                    String name = ((XmlPullParser) h0Var.f292782d).getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    a1Var = new a1(name);
                } else if (next != 4) {
                    a1Var = null;
                    m2.e("AD.XMLUtil", "readNode unknown type = " + f0Var.f292775d, null);
                } else {
                    String text = ((XmlPullParser) h0Var.f292782d).getText();
                    kotlin.jvm.internal.o.f(text, "getText(...)");
                    a1Var = new b1(text);
                }
                linkedHashMap = linkedHashMap2;
            } else {
                Integer num = (Integer) linkedHashMap2.get(((XmlPullParser) h0Var.f292782d).getName());
                int iIntValue = num != null ? num.intValue() + 1 : 1;
                String name2 = ((XmlPullParser) h0Var.f292782d).getName();
                kotlin.jvm.internal.o.f(name2, "getName(...)");
                linkedHashMap2.put(name2, Integer.valueOf(iIntValue));
                ArrayList arrayList = new ArrayList();
                int i16 = iIntValue - 1;
                String str = "";
                String strValueOf = i16 == 0 ? "" : String.valueOf(i16);
                String name3 = ((XmlPullParser) h0Var.f292782d).getName();
                kotlin.jvm.internal.o.f(name3, "getName(...)");
                Object element = h0Var.f292782d;
                kotlin.jvm.internal.o.f(element, "element");
                XmlPullParser xmlPullParser = (XmlPullParser) element;
                SnsMethodCalculate.markStartTimeMs("getAttributeList", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                ArrayList arrayList2 = new ArrayList();
                int attributeCount = xmlPullParser.getAttributeCount();
                int i17 = 0;
                while (i17 < attributeCount) {
                    String attributeName = xmlPullParser.getAttributeName(i17);
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    String str2 = attributeName == null ? str : attributeName;
                    String attributeValue = xmlPullParser.getAttributeValue(i17);
                    String str3 = str;
                    if (attributeValue != null) {
                        str = attributeValue;
                    }
                    arrayList2.add(new oh5.l(str2, str));
                    i17++;
                    linkedHashMap2 = linkedHashMap3;
                    str = str3;
                }
                linkedHashMap = linkedHashMap2;
                SnsMethodCalculate.markEndTimeMs("getAttributeList", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                z0 z0Var = new z0(name3, arrayList2, arrayList, ((XmlPullParser) h0Var.f292782d).getName() + strValueOf);
                g(f0Var, h0Var, arrayList);
                a1Var = z0Var;
            }
            if (a1Var != null) {
                list.add(a1Var);
                if (a1Var instanceof a1) {
                    SnsMethodCalculate.markEndTimeMs("readXmlNodeInternal$readNode", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                    return;
                }
            }
            linkedHashMap2 = linkedHashMap;
        }
        SnsMethodCalculate.markEndTimeMs("readXmlNodeInternal$readNode", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
    }

    public static final String h(z0 z0Var) {
        SnsMethodCalculate.markStartTimeMs("serialize", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        if (z0Var == null) {
            SnsMethodCalculate.markEndTimeMs("serialize", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringWriter stringWriter = new StringWriter();
            XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
            xmlSerializerNewSerializer.setOutput(stringWriter);
            f18258a.i(z0Var, new d1(xmlSerializerNewSerializer));
            xmlSerializerNewSerializer.endDocument();
            stringWriter.flush();
            stringWriter.close();
            m2.j("AD.XMLUtil", "cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            String str = "" + ((Object) stringWriter.getBuffer());
            SnsMethodCalculate.markEndTimeMs("serialize", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return str;
        } catch (Throwable th6) {
            m2.n("AD.XMLUtil", th6, "serialize() called", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("serialize", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return null;
        }
    }

    public final z0 d(z0 z0Var, String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("findTagInternal", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        if (i16 > 0 && i17 > i16) {
            SnsMethodCalculate.markEndTimeMs("findTagInternal", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return null;
        }
        List<c1> listC = z0Var.c();
        if (listC != null) {
            for (c1 c1Var : listC) {
                if (c1Var instanceof z0) {
                    z0 z0Var2 = (z0) c1Var;
                    if (kotlin.jvm.internal.o.b(z0Var2.b(), str)) {
                        SnsMethodCalculate.markEndTimeMs("findTagInternal", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                        return z0Var2;
                    }
                    z0 z0VarD = f18258a.d(z0Var2, str, i16, i17 + 1);
                    if (z0VarD != null) {
                        SnsMethodCalculate.markEndTimeMs("findTagInternal", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                        return z0VarD;
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("findTagInternal", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [oh5.l] */
    /* JADX WARN: Type inference failed for: r4v9, types: [bv3.c1] */
    public final oh5.l e(z0 z0Var, String str) {
        z0 z0Var2;
        boolean z16;
        List<??> listC;
        z0 z0Var3 = z0Var;
        SnsMethodCalculate.markStartTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        oh5.l lVar = null;
        z0 z0Var4 = null;
        if (z0Var3 == null) {
            SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
            return null;
        }
        int i16 = 0;
        try {
            if (str == null) {
                SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                return null;
            }
            boolean z17 = true;
            List listB0 = wk5.n0.b0(str, new String[]{"."}, false, 0, 6, null);
            try {
                if (listB0.isEmpty()) {
                    SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                    return null;
                }
                List listSubList = listB0.subList(1, listB0.size());
                if (!kotlin.jvm.internal.o.b(listSubList.get(0), z0Var.b())) {
                    SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                    return null;
                }
                if (listSubList.size() == 1) {
                    oh5.l lVar2 = new oh5.l(null, z0Var3);
                    SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                    return lVar2;
                }
                z0 z0Var5 = z0Var3;
                z0 z0Var6 = z0Var5;
                int i17 = 0;
                for (Object obj : listSubList) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str2 = (String) obj;
                    if (i17 == 0) {
                        z16 = z17;
                    } else {
                        if (z0Var6 == null || (listC = z0Var6.c()) == null) {
                            z0Var2 = null;
                        } else {
                            z0Var2 = z0Var4;
                            for (?? r46 : listC) {
                                if (r46 instanceof z0) {
                                    z0 z0Var7 = (z0) r46;
                                    z0Var7.getClass();
                                    SnsMethodCalculate.markStartTimeMs("getAliasName", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
                                    SnsMethodCalculate.markEndTimeMs("getAliasName", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
                                    if (kotlin.jvm.internal.o.b(z0Var7.f18365d, str2)) {
                                        z0Var2 = r46;
                                    }
                                }
                            }
                        }
                        if (z0Var2 == null && z0Var6 != null) {
                            SnsMethodCalculate.markStartTimeMs("getAttributeList", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
                            SnsMethodCalculate.markEndTimeMs("getAttributeList", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil$XmlNode$TagBegin");
                            List<??> list = z0Var6.f18363b;
                            if (list != null) {
                                for (?? r47 : list) {
                                    if (kotlin.jvm.internal.o.b('$' + ((String) r47.f319907d), str2)) {
                                        z0Var2 = r47;
                                    }
                                }
                            }
                        }
                        if (z0Var2 == null) {
                            SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                            return null;
                        }
                        z16 = true;
                        if (i17 == listSubList.size() - 1) {
                            z0Var3 = z0Var6;
                            z0Var5 = z0Var2;
                        }
                        if (z0Var2 instanceof z0) {
                            z0Var6 = z0Var2 instanceof z0 ? z0Var2 : null;
                        }
                    }
                    z17 = z16;
                    i17 = i18;
                    z0Var4 = null;
                }
                oh5.l lVar3 = new oh5.l(z0Var3, z0Var5);
                SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                return lVar3;
            } catch (Throwable th6) {
                th = th6;
                m2.n("AD.XMLUtil", th, "findByPathWithParent error !", new Object[i16]);
                SnsMethodCalculate.markEndTimeMs("findTagOrAttrByPathWithParent", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
                return lVar;
            }
        } catch (Throwable th7) {
            th = th7;
            lVar = null;
            i16 = 0;
        }
    }

    public final void i(c1 c1Var, di5.l f16) {
        SnsMethodCalculate.markStartTimeMs("traverse", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
        kotlin.jvm.internal.o.g(c1Var, "<this>");
        kotlin.jvm.internal.o.g(f16, "f");
        f16.invoke(c1Var);
        if (c1Var instanceof z0) {
            Iterator it = ((z0) c1Var).c().iterator();
            while (it.hasNext()) {
                f18258a.i((c1) it.next(), f16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("traverse", "com.tencent.mm.plugin.sns.ad.utils.XMLUtil");
    }
}
