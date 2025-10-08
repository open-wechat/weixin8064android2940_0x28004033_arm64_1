package d9;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes12.dex */
public final class b extends y8.b {

    /* renamed from: n */
    public static final Pattern f209108n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: o */
    public static final Pattern f209109o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: p */
    public static final Pattern f209110p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: q */
    public static final Pattern f209111q = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: r */
    public static final a f209112r = new a(30.0f, 1, 1);

    /* renamed from: m */
    public final XmlPullParserFactory f209113m;

    public b() throws XmlPullParserException {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f209113m = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e16) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e16);
        }
    }

    public static boolean h(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("smpte:image") || str.equals("smpte:data") || str.equals("smpte:information");
    }

    public static void i(String str, e eVar) throws y8.f {
        Matcher matcher;
        String strGroup;
        String[] strArrSplit = str.split("\\s+");
        int length = strArrSplit.length;
        Pattern pattern = f209110p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new y8.f("Invalid number of entries for fontSize: " + strArrSplit.length + ".");
            }
            matcher = pattern.matcher(strArrSplit[1]);
        }
        if (!matcher.matches()) {
            throw new y8.f("Invalid expression for fontSize: '" + str + "'.");
        }
        strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                eVar.f209140j = 3;
                break;
            case "em":
                eVar.f209140j = 2;
                break;
            case "px":
                eVar.f209140j = 1;
                break;
            default:
                throw new y8.f("Invalid unit for fontSize: '" + strGroup + "'.");
        }
        eVar.f209141k = Float.valueOf(matcher.group(1)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long n(java.lang.String r13, d9.a r14) throws y8.f, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.b.n(java.lang.String, d9.a):long");
    }

    @Override // y8.b
    public y8.d f(byte[] bArr, int i16, boolean z16) throws XmlPullParserException, y8.f, NumberFormatException, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f209113m.newPullParser();
            Map map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("", new d(null, Float.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
            int i17 = 0;
            InputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 0, i16);
            f fVar = null;
            xmlPullParserNewPullParser.setInput(byteArrayInputStream, null);
            LinkedList linkedList = new LinkedList();
            a aVarJ = f209112r;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) linkedList.peekLast();
                if (i17 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarJ = j(xmlPullParserNewPullParser);
                        }
                        if (!h(name)) {
                            xmlPullParserNewPullParser.getName();
                        } else if ("head".equals(name)) {
                            k(xmlPullParserNewPullParser, map, map2);
                        } else {
                            try {
                                c cVarL = l(xmlPullParserNewPullParser, cVar, map2, aVarJ);
                                linkedList.addLast(cVarL);
                                if (cVar != null) {
                                    if (cVar.f209124k == null) {
                                        cVar.f209124k = new ArrayList();
                                    }
                                    ((ArrayList) cVar.f209124k).add(cVarL);
                                }
                            } catch (y8.f unused) {
                            }
                        }
                        i17++;
                    } else if (eventType == 4) {
                        c cVarA = c.a(xmlPullParserNewPullParser.getText());
                        if (cVar.f209124k == null) {
                            cVar.f209124k = new ArrayList();
                        }
                        ((ArrayList) cVar.f209124k).add(cVarA);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            fVar = new f((c) linkedList.getLast(), map, map2);
                        }
                        linkedList.removeLast();
                    }
                } else if (eventType == 2) {
                    i17++;
                } else if (eventType == 3) {
                    i17--;
                }
                xmlPullParserNewPullParser.next();
            }
            return fVar;
        } catch (IOException e16) {
            throw new IllegalStateException("Unexpected error when reading input.", e16);
        } catch (XmlPullParserException e17) {
            throw new y8.f("Unable to decode source", e17);
        }
    }

    public final e g(e eVar) {
        return eVar == null ? new e() : eVar;
    }

    public final a j(XmlPullParser xmlPullParser) throws y8.f, NumberFormatException {
        float f16;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i16 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (attributeValue2.split(" ").length != 2) {
                throw new y8.f("frameRateMultiplier doesn't have 2 parts");
            }
            f16 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f16 = 1.0f;
        }
        a aVar = f209112r;
        int i17 = aVar.f209106b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i17 = Integer.parseInt(attributeValue3);
        }
        int i18 = aVar.f209107c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i18 = Integer.parseInt(attributeValue4);
        }
        return new a(i16 * f16, i17, i18);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map k(org.xmlpull.v1.XmlPullParser r12, java.util.Map r13, java.util.Map r14) throws org.xmlpull.v1.XmlPullParserException, y8.f, java.io.IOException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.b.k(org.xmlpull.v1.XmlPullParser, java.util.Map, java.util.Map):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final d9.c l(org.xmlpull.v1.XmlPullParser r23, d9.c r24, java.util.Map r25, d9.a r26) throws y8.f, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.b.l(org.xmlpull.v1.XmlPullParser, d9.c, java.util.Map, d9.a):d9.c");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:143:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final d9.e m(org.xmlpull.v1.XmlPullParser r12, d9.e r13) throws y8.f {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.b.m(org.xmlpull.v1.XmlPullParser, d9.e):d9.e");
    }
}
