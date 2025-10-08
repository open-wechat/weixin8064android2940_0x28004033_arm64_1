package j7;

import android.graphics.Matrix;
import android.util.Xml;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import gl.d4;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes14.dex */
public class r3 {

    /* renamed from: d */
    public int f277960d;

    /* renamed from: a */
    public t2 f277957a = null;

    /* renamed from: b */
    public w1 f277958b = null;

    /* renamed from: c */
    public boolean f277959c = false;

    /* renamed from: e */
    public boolean f277961e = false;

    /* renamed from: f */
    public o3 f277962f = null;

    /* renamed from: g */
    public StringBuilder f277963g = null;

    /* renamed from: h */
    public boolean f277964h = false;

    /* renamed from: i */
    public StringBuilder f277965i = null;

    public static b2 A(String str) {
        if (!str.startsWith("url(")) {
            return q(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new y0(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new y0(strTrim, strTrim2.length() > 0 ? q(strTrim2) : null);
    }

    public static void B(c2 c2Var, String str) throws g3 {
        b0 b0Var;
        p3 p3Var = new p3(str);
        p3Var.q();
        String strL = p3Var.l();
        if ("defer".equals(strL)) {
            p3Var.q();
            strL = p3Var.l();
        }
        a0 a0Var = (a0) ((HashMap) i3.f277826a).get(strL);
        p3Var.q();
        if (p3Var.f()) {
            b0Var = null;
        } else {
            String strL2 = p3Var.l();
            strL2.getClass();
            if (strL2.equals("meet")) {
                b0Var = b0.meet;
            } else {
                if (!strL2.equals("slice")) {
                    throw new g3("Invalid preserveAspectRatio definition: ".concat(str));
                }
                b0Var = b0.slice;
            }
        }
        c2Var.f277760n = new c0(a0Var, b0Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x0556  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void H(j7.r1 r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.r3.H(j7.r1, java.lang.String, java.lang.String):void");
    }

    public static int b(float f16) {
        if (f16 < 0.0f) {
            return 0;
        }
        if (f16 > 255.0f) {
            return 255;
        }
        return Math.round(f16);
    }

    public static int d(float f16, float f17, float f18) {
        float f19 = f16 % 360.0f;
        if (f16 < 0.0f) {
            f19 += 360.0f;
        }
        float f26 = f19 / 60.0f;
        float f27 = f17 / 100.0f;
        float f28 = f18 / 100.0f;
        if (f27 < 0.0f) {
            f27 = 0.0f;
        } else if (f27 > 1.0f) {
            f27 = 1.0f;
        }
        float f29 = f28 >= 0.0f ? f28 > 1.0f ? 1.0f : f28 : 0.0f;
        float f36 = f29 <= 0.5f ? (f27 + 1.0f) * f29 : (f29 + f27) - (f27 * f29);
        float f37 = (f29 * 2.0f) - f36;
        return b(e(f37, f36, f26 - 2.0f) * 256.0f) | (b(e(f37, f36, f26 + 2.0f) * 256.0f) << 16) | (b(e(f37, f36, f26) * 256.0f) << 8);
    }

    public static float e(float f16, float f17, float f18) {
        float f19;
        if (f18 < 0.0f) {
            f18 += 6.0f;
        }
        if (f18 >= 6.0f) {
            f18 -= 6.0f;
        }
        if (f18 < 1.0f) {
            f19 = (f17 - f16) * f18;
        } else {
            if (f18 < 3.0f) {
                return f17;
            }
            if (f18 >= 4.0f) {
                return f16;
            }
            f19 = (f17 - f16) * (4.0f - f18);
        }
        return f19 + f16;
    }

    public static j0 p(String str) throws g3 {
        long j16;
        int i16;
        long j17;
        long j18;
        if (str.charAt(0) == '#') {
            int length = str.length();
            y yVar = null;
            if (1 < length) {
                long j19 = 0;
                int i17 = 1;
                while (i17 < length) {
                    char cCharAt = str.charAt(i17);
                    if (cCharAt < '0' || cCharAt > '9') {
                        if (cCharAt >= 'A' && cCharAt <= 'F') {
                            j16 = j19 * 16;
                            i16 = cCharAt - 'A';
                        } else {
                            if (cCharAt < 'a' || cCharAt > 'f') {
                                break;
                            }
                            j16 = j19 * 16;
                            i16 = cCharAt - 'a';
                        }
                        j17 = j16 + i16;
                        j18 = 10;
                    } else {
                        j17 = j19 * 16;
                        j18 = cCharAt - '0';
                    }
                    j19 = j17 + j18;
                    if (j19 > KeyboardMap.kValueMask) {
                        break;
                    }
                    i17++;
                }
                if (i17 != 1) {
                    yVar = new y(j19, i17);
                }
            }
            if (yVar == null) {
                throw new g3("Bad hex colour value: ".concat(str));
            }
            long j26 = yVar.f278038b;
            int i18 = yVar.f278037a;
            if (i18 == 4) {
                int i19 = (int) j26;
                int i26 = i19 & 3840;
                int i27 = i19 & 240;
                int i28 = i19 & 15;
                return new j0(i28 | (i26 << 8) | (-16777216) | (i26 << 12) | (i27 << 8) | (i27 << 4) | (i28 << 4));
            }
            if (i18 != 5) {
                if (i18 == 7) {
                    return new j0(((int) j26) | (-16777216));
                }
                if (i18 == 9) {
                    return new j0((((int) j26) << 24) | (((int) j26) >>> 8));
                }
                throw new g3("Bad hex colour value: ".concat(str));
            }
            int i29 = (int) j26;
            int i36 = 61440 & i29;
            int i37 = i29 & 3840;
            int i38 = i29 & 240;
            int i39 = i29 & 15;
            return new j0((i39 << 24) | (i39 << 28) | (i36 << 8) | (i36 << 4) | (i37 << 4) | i37 | i38 | (i38 >> 4));
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (zStartsWith || lowerCase.startsWith("rgb(")) {
            p3 p3Var = new p3(str.substring(zStartsWith ? 5 : 4));
            p3Var.q();
            float fI = p3Var.i();
            if (!Float.isNaN(fI) && p3Var.d('%')) {
                fI = (fI * 256.0f) / 100.0f;
            }
            float fC = p3Var.c(fI);
            if (!Float.isNaN(fC) && p3Var.d('%')) {
                fC = (fC * 256.0f) / 100.0f;
            }
            float fC2 = p3Var.c(fC);
            if (!Float.isNaN(fC2) && p3Var.d('%')) {
                fC2 = (fC2 * 256.0f) / 100.0f;
            }
            if (!zStartsWith) {
                p3Var.q();
                if (Float.isNaN(fC2) || !p3Var.d(')')) {
                    throw new g3("Bad rgb() colour value: ".concat(str));
                }
                return new j0((b(fI) << 16) | (-16777216) | (b(fC) << 8) | b(fC2));
            }
            float fC3 = p3Var.c(fC2);
            p3Var.q();
            if (Float.isNaN(fC3) || !p3Var.d(')')) {
                throw new g3("Bad rgba() colour value: ".concat(str));
            }
            return new j0((b(fC3 * 256.0f) << 24) | (b(fI) << 16) | (b(fC) << 8) | b(fC2));
        }
        boolean zStartsWith2 = lowerCase.startsWith("hsla(");
        if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
            Integer num = (Integer) ((HashMap) j3.f277840a).get(lowerCase);
            if (num != null) {
                return new j0(num.intValue());
            }
            throw new g3("Invalid colour keyword: ".concat(lowerCase));
        }
        p3 p3Var2 = new p3(str.substring(zStartsWith2 ? 5 : 4));
        p3Var2.q();
        float fI2 = p3Var2.i();
        float fC4 = p3Var2.c(fI2);
        if (!Float.isNaN(fC4)) {
            p3Var2.d('%');
        }
        float fC5 = p3Var2.c(fC4);
        if (!Float.isNaN(fC5)) {
            p3Var2.d('%');
        }
        if (!zStartsWith2) {
            p3Var2.q();
            if (Float.isNaN(fC5) || !p3Var2.d(')')) {
                throw new g3("Bad hsl() colour value: ".concat(str));
            }
            return new j0(d(fI2, fC4, fC5) | (-16777216));
        }
        float fC6 = p3Var2.c(fC5);
        p3Var2.q();
        if (Float.isNaN(fC6) || !p3Var2.d(')')) {
            throw new g3("Bad hsla() colour value: ".concat(str));
        }
        return new j0((b(fC6 * 256.0f) << 24) | d(fI2, fC4, fC5));
    }

    public static b2 q(String str) {
        str.getClass();
        if (str.equals(LiteAppCenter.FRAMEWORK_TYPE_NONE)) {
            return j0.f277833f;
        }
        if (str.equals("currentColor")) {
            return k0.f277841d;
        }
        try {
            return p(str);
        } catch (g3 unused) {
            return null;
        }
    }

    public static float r(String str) throws g3 {
        int length = str.length();
        if (length != 0) {
            return s(str, 0, length);
        }
        throw new g3("Invalid float value (empty string)");
    }

    public static float s(String str, int i16, int i17) throws g3 {
        float fA = new z().a(str, i16, i17);
        if (!Float.isNaN(fA)) {
            return fA;
        }
        throw new g3("Invalid float value: " + str);
    }

    public static List t(String str) {
        p3 p3Var = new p3(str);
        ArrayList arrayList = null;
        do {
            String strK = p3Var.k();
            if (strK == null) {
                strK = p3Var.m(',', true);
            }
            if (strK == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strK);
            p3Var.p();
        } while (!p3Var.f());
        return arrayList;
    }

    public static j1 u(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return j1.Oblique;
            case "italic":
                return j1.Italic;
            case "normal":
                return j1.Normal;
            default:
                return null;
        }
    }

    public static String v(String str, String str2) {
        if (!str.equals(LiteAppCenter.FRAMEWORK_TYPE_NONE) && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static t0 w(String str) throws g3 {
        if (str.length() == 0) {
            throw new g3("Invalid length value (empty string)");
        }
        int length = str.length();
        q2 q2VarValueOf = q2.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            q2VarValueOf = q2.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                q2VarValueOf = q2.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new g3("Invalid length unit specifier: ".concat(str));
            }
        }
        try {
            return new t0(s(str, 0, length), q2VarValueOf);
        } catch (NumberFormatException e16) {
            throw new g3("Invalid length value: ".concat(str), e16);
        }
    }

    public static List x(String str) throws g3 {
        String str2;
        if (str.length() == 0) {
            throw new g3("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        p3 p3Var = new p3(str);
        p3Var.q();
        while (!p3Var.f()) {
            float fI = p3Var.i();
            if (Float.isNaN(fI)) {
                StringBuilder sb6 = new StringBuilder("Invalid length list value: ");
                int i16 = p3Var.f277914b;
                while (true) {
                    boolean zF = p3Var.f();
                    str2 = p3Var.f277913a;
                    if (zF || p3Var.g(str2.charAt(p3Var.f277914b))) {
                        break;
                    }
                    p3Var.f277914b++;
                }
                String strSubstring = str2.substring(i16, p3Var.f277914b);
                p3Var.f277914b = i16;
                sb6.append(strSubstring);
                throw new g3(sb6.toString());
            }
            q2 q2VarN = p3Var.n();
            if (q2VarN == null) {
                q2VarN = q2.px;
            }
            arrayList.add(new t0(fI, q2VarN));
            p3Var.p();
        }
        return arrayList;
    }

    public static t0 y(p3 p3Var) {
        return p3Var.e("auto") ? new t0(0.0f) : p3Var.j();
    }

    public static Float z(String str) {
        try {
            float fR = r(str);
            float f16 = 0.0f;
            if (fR < 0.0f) {
                fR = f16;
            } else {
                f16 = 1.0f;
                if (fR > 1.0f) {
                    fR = f16;
                }
            }
            return Float.valueOf(fR);
        } catch (g3 unused) {
            return null;
        }
    }

    public final Map C(p3 p3Var) {
        HashMap map = new HashMap();
        p3Var.q();
        String strM = p3Var.m('=', false);
        while (strM != null) {
            p3Var.d('=');
            map.put(strM, p3Var.k());
            p3Var.q();
            strM = p3Var.m('=', false);
        }
        return map;
    }

    public final Matrix D(String str) throws g3 {
        Matrix matrix = new Matrix();
        p3 p3Var = new p3(str);
        p3Var.q();
        while (!p3Var.f()) {
            String strSubstring = null;
            if (!p3Var.f()) {
                int i16 = p3Var.f277914b;
                String str2 = p3Var.f277913a;
                int iCharAt = str2.charAt(i16);
                while (true) {
                    if ((iCharAt >= 97 && iCharAt <= 122) || (iCharAt >= 65 && iCharAt <= 90)) {
                        iCharAt = p3Var.a();
                    }
                }
                int i17 = p3Var.f277914b;
                while (p3Var.g(iCharAt)) {
                    iCharAt = p3Var.a();
                }
                if (iCharAt == 40) {
                    p3Var.f277914b++;
                    strSubstring = str2.substring(i16, i17);
                } else {
                    p3Var.f277914b = i16;
                }
            }
            if (strSubstring == null) {
                throw new g3("Bad transform function encountered in transform list: ".concat(str));
            }
            switch (strSubstring) {
                case "matrix":
                    p3Var.q();
                    float fI = p3Var.i();
                    p3Var.p();
                    float fI2 = p3Var.i();
                    p3Var.p();
                    float fI3 = p3Var.i();
                    p3Var.p();
                    float fI4 = p3Var.i();
                    p3Var.p();
                    float fI5 = p3Var.i();
                    p3Var.p();
                    float fI6 = p3Var.i();
                    p3Var.q();
                    if (!Float.isNaN(fI6) && p3Var.d(')')) {
                        Matrix matrix2 = new Matrix();
                        matrix2.setValues(new float[]{fI, fI3, fI5, fI2, fI4, fI6, 0.0f, 0.0f, 1.0f});
                        matrix.preConcat(matrix2);
                        break;
                    } else {
                        throw new g3("Invalid transform list: ".concat(str));
                    }
                    break;
                case "rotate":
                    p3Var.q();
                    float fI7 = p3Var.i();
                    float fO = p3Var.o();
                    float fO2 = p3Var.o();
                    p3Var.q();
                    if (Float.isNaN(fI7) || !p3Var.d(')')) {
                        throw new g3("Invalid transform list: ".concat(str));
                    }
                    if (Float.isNaN(fO)) {
                        matrix.preRotate(fI7);
                        break;
                    } else if (!Float.isNaN(fO2)) {
                        matrix.preRotate(fI7, fO, fO2);
                        break;
                    } else {
                        throw new g3("Invalid transform list: ".concat(str));
                    }
                    break;
                case "scale":
                    p3Var.q();
                    float fI8 = p3Var.i();
                    float fO3 = p3Var.o();
                    p3Var.q();
                    if (!Float.isNaN(fI8) && p3Var.d(')')) {
                        if (!Float.isNaN(fO3)) {
                            matrix.preScale(fI8, fO3);
                            break;
                        } else {
                            matrix.preScale(fI8, fI8);
                            break;
                        }
                    } else {
                        throw new g3("Invalid transform list: ".concat(str));
                    }
                    break;
                case "skewX":
                    p3Var.q();
                    float fI9 = p3Var.i();
                    p3Var.q();
                    if (!Float.isNaN(fI9) && p3Var.d(')')) {
                        matrix.preSkew((float) Math.tan(Math.toRadians(fI9)), 0.0f);
                        break;
                    } else {
                        throw new g3("Invalid transform list: ".concat(str));
                    }
                    break;
                case "skewY":
                    p3Var.q();
                    float fI10 = p3Var.i();
                    p3Var.q();
                    if (!Float.isNaN(fI10) && p3Var.d(')')) {
                        matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fI10)));
                        break;
                    } else {
                        throw new g3("Invalid transform list: ".concat(str));
                    }
                    break;
                case "translate":
                    p3Var.q();
                    float fI11 = p3Var.i();
                    float fO4 = p3Var.o();
                    p3Var.q();
                    if (!Float.isNaN(fI11) && p3Var.d(')')) {
                        if (!Float.isNaN(fO4)) {
                            matrix.preTranslate(fI11, fO4);
                            break;
                        } else {
                            matrix.preTranslate(fI11, 0.0f);
                            break;
                        }
                    } else {
                        throw new g3("Invalid transform list: ".concat(str));
                    }
                    break;
                default:
                    throw new g3("Invalid transform list fn: " + strSubstring + ")");
            }
            if (p3Var.f()) {
                return matrix;
            }
            p3Var.p();
        }
        return matrix;
    }

    public final void E(InputStream inputStream) throws ParserConfigurationException, SAXException, IOException {
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            m3 m3Var = new m3(this, null);
            xMLReader.setContentHandler(m3Var);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", m3Var);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e16) {
            throw new g3("Stream error", e16);
        } catch (ParserConfigurationException e17) {
            throw new g3("XML parser problem", e17);
        } catch (SAXException e18) {
            throw new g3("SVG parse error", e18);
        }
    }

    public final void F(InputStream inputStream) throws XmlPullParserException, g3, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            q3 q3Var = new q3(this, xmlPullParserNewPullParser);
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            xmlPullParserNewPullParser.setInput(inputStream, null);
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                if (eventType == 0) {
                    this.f277957a = new t2();
                } else if (eventType == 8) {
                    p3 p3Var = new p3(xmlPullParserNewPullParser.getText());
                    String strL = p3Var.l();
                    C(p3Var);
                    strL.equals("xml-stylesheet");
                } else if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (xmlPullParserNewPullParser.getPrefix() != null) {
                        name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                    }
                    J(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, q3Var);
                } else if (eventType == 3) {
                    String name2 = xmlPullParserNewPullParser.getName();
                    if (xmlPullParserNewPullParser.getPrefix() != null) {
                        name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                    }
                    c(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                } else if (eventType == 4) {
                    int[] iArr = new int[2];
                    M(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                } else if (eventType == 5) {
                    L(xmlPullParserNewPullParser.getText());
                }
            }
        } catch (IOException e16) {
            throw new g3("Stream error", e16);
        } catch (XmlPullParserException e17) {
            throw new g3("XML parser problem", e17);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x00db, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(org.xml.sax.Attributes r7) throws j7.g3 {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.r3.G(org.xml.sax.Attributes):void");
    }

    public final void I(Attributes attributes) throws g3 {
        w1 w1Var = this.f277958b;
        if (w1Var == null) {
            throw new g3("Invalid document. Root element must be <svg>");
        }
        g1 g1Var = new g1();
        g1Var.f277728a = this.f277957a;
        g1Var.f277729b = w1Var;
        i(g1Var, attributes);
        l(g1Var, attributes);
        this.f277958b.i(g1Var);
        this.f277958b = g1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1108:0x0700, code lost:
    
        r23 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1397:0x0108, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1420:0x0431, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1479:0x0a02, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1511:0x0cb9, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x059d A[PHI: r11
  0x059d: PHI (r11v44 float) = (r11v16 float), (r11v17 float), (r11v17 float), (r11v17 float), (r11v17 float), (r11v16 float) binds: [B:1038:0x059b, B:1436:0x059d, B:1439:0x059d, B:1438:0x059d, B:1437:0x059d, B:1042:0x05af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1133:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:1448:0x07b6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(java.lang.String r25, java.lang.String r26, java.lang.String r27, org.xml.sax.Attributes r28) throws j7.g3 {
        /*
            Method dump skipped, instructions count: 3506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.r3.J(java.lang.String, java.lang.String, java.lang.String, org.xml.sax.Attributes):void");
    }

    public final void K(Attributes attributes) throws g3 {
        if (this.f277958b == null) {
            throw new g3("Invalid document. Root element must be <svg>");
        }
        boolean z16 = false;
        String str = FlattProperty.PROC_ALL;
        boolean zEquals = true;
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            String strTrim = attributes.getValue(i16).trim();
            int iOrdinal = n3.a(attributes.getLocalName(i16)).ordinal();
            if (iOrdinal == 38) {
                str = strTrim;
            } else if (iOrdinal == 77) {
                zEquals = strTrim.equals("text/css");
            }
        }
        if (zEquals) {
            h hVar = h.screen;
            f fVar = new f(str);
            fVar.q();
            Iterator it = ((ArrayList) x.c(fVar)).iterator();
            while (it.hasNext()) {
                h hVar2 = (h) it.next();
                if (hVar2 == h.all || hVar2 == hVar) {
                    z16 = true;
                    break;
                }
            }
            if (z16) {
                this.f277964h = true;
                return;
            }
        }
        this.f277959c = true;
        this.f277960d = 1;
    }

    public final void L(String str) {
        if (this.f277959c) {
            return;
        }
        if (this.f277961e) {
            if (this.f277963g == null) {
                this.f277963g = new StringBuilder(str.length());
            }
            this.f277963g.append(str);
        } else if (this.f277964h) {
            if (this.f277965i == null) {
                this.f277965i = new StringBuilder(str.length());
            }
            this.f277965i.append(str);
        } else if (this.f277958b instanceof l2) {
            a(str);
        }
    }

    public final void M(char[] cArr, int i16, int i17) {
        if (this.f277959c) {
            return;
        }
        if (this.f277961e) {
            if (this.f277963g == null) {
                this.f277963g = new StringBuilder(i17);
            }
            this.f277963g.append(cArr, i16, i17);
        } else if (this.f277964h) {
            if (this.f277965i == null) {
                this.f277965i = new StringBuilder(i17);
            }
            this.f277965i.append(cArr, i16, i17);
        } else if (this.f277958b instanceof l2) {
            a(new String(cArr, i16, i17));
        }
    }

    public final void a(String str) {
        u1 u1Var = (u1) this.f277958b;
        int size = u1Var.f277989i.size();
        a2 a2Var = size == 0 ? null : (a2) u1Var.f277989i.get(size - 1);
        if (!(a2Var instanceof p2)) {
            this.f277958b.i(new p2(str));
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        p2 p2Var = (p2) a2Var;
        sb6.append(p2Var.f277912c);
        sb6.append(str);
        p2Var.f277912c = sb6.toString();
    }

    public final void c(String str, String str2, String str3) throws g3 {
        if (this.f277959c) {
            int i16 = this.f277960d - 1;
            this.f277960d = i16;
            if (i16 == 0) {
                this.f277959c = false;
                return;
            }
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            o3 o3Var = (o3) ((HashMap) o3.f277906h).get(str2);
            if (o3Var == null) {
                o3Var = o3.UNSUPPORTED;
            }
            switch (o3Var) {
                case svg:
                case a:
                case clipPath:
                case defs:
                case g:
                case image:
                case linearGradient:
                case marker:
                case mask:
                case view:
                case view:
                case view:
                case view:
                case SWITCH:
                case view:
                case view:
                case view:
                case view:
                case view:
                case view:
                    Object obj = this.f277958b;
                    if (obj == null) {
                        throw new g3(String.format("Unbalanced end element </%s> found", str2));
                    }
                    this.f277958b = ((a2) obj).f277729b;
                    return;
                case circle:
                case ellipse:
                case line:
                case path:
                case view:
                case view:
                case view:
                case view:
                default:
                    return;
                case desc:
                case title:
                    this.f277961e = false;
                    if (this.f277963g != null) {
                        o3 o3Var2 = this.f277962f;
                        if (o3Var2 == o3.title || o3Var2 == o3.desc) {
                            this.f277957a.getClass();
                        }
                        this.f277963g.setLength(0);
                        return;
                    }
                    return;
                case view:
                    StringBuilder sb6 = this.f277965i;
                    if (sb6 != null) {
                        this.f277964h = false;
                        String string = sb6.toString();
                        x xVar = new x(h.screen, w.Document);
                        t2 t2Var = this.f277957a;
                        f fVar = new f(string);
                        fVar.q();
                        t2Var.f277981c.b(xVar.e(fVar));
                        this.f277965i.setLength(0);
                        return;
                    }
                    return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x00ae, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(org.xml.sax.Attributes r8) throws j7.g3 {
        /*
            r7 = this;
            j7.w1 r0 = r7.f277958b
            if (r0 == 0) goto Lc2
            j7.w0 r0 = new j7.w0
            r0.<init>()
            j7.t2 r1 = r7.f277957a
            r0.f277728a = r1
            j7.w1 r1 = r7.f277958b
            r0.f277729b = r1
            r7.i(r0, r8)
            r7.l(r0, r8)
            r7.h(r0, r8)
            r1 = 0
        L1b:
            int r2 = r8.getLength()
            if (r1 >= r2) goto Lba
            java.lang.String r2 = r8.getValue(r1)
            java.lang.String r2 = r2.trim()
            java.lang.String r3 = r8.getLocalName(r1)
            j7.n3 r3 = j7.n3.a(r3)
            int r3 = r3.ordinal()
            r4 = 25
            if (r3 == r4) goto La2
            r4 = 36
            java.lang.String r5 = "userSpaceOnUse"
            java.lang.String r6 = "objectBoundingBox"
            if (r3 == r4) goto L84
            r4 = 37
            if (r3 == r4) goto L66
            switch(r3) {
                case 81: goto L51;
                case 82: goto L4d;
                case 83: goto L49;
                default: goto L48;
            }
        L48:
            goto Lae
        L49:
            w(r2)
            goto Lae
        L4d:
            w(r2)
            goto Lae
        L51:
            j7.t0 r2 = w(r2)
            r0.f278023p = r2
            boolean r2 = r2.f()
            if (r2 != 0) goto L5e
            goto Lae
        L5e:
            j7.g3 r8 = new j7.g3
            java.lang.String r0 = "Invalid <mask> element. width cannot be negative"
            r8.<init>(r0)
            throw r8
        L66:
            boolean r3 = r6.equals(r2)
            if (r3 == 0) goto L71
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.f278021n = r2
            goto Lae
        L71:
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L7c
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.f278021n = r2
            goto Lae
        L7c:
            j7.g3 r8 = new j7.g3
            java.lang.String r0 = "Invalid value for attribute maskUnits"
            r8.<init>(r0)
            throw r8
        L84:
            boolean r3 = r6.equals(r2)
            if (r3 == 0) goto L8f
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.f278022o = r2
            goto Lae
        L8f:
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L9a
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.f278022o = r2
            goto Lae
        L9a:
            j7.g3 r8 = new j7.g3
            java.lang.String r0 = "Invalid value for attribute maskContentUnits"
            r8.<init>(r0)
            throw r8
        La2:
            j7.t0 r2 = w(r2)
            r0.f278024q = r2
            boolean r2 = r2.f()
            if (r2 != 0) goto Lb2
        Lae:
            int r1 = r1 + 1
            goto L1b
        Lb2:
            j7.g3 r8 = new j7.g3
            java.lang.String r0 = "Invalid <mask> element. height cannot be negative"
            r8.<init>(r0)
            throw r8
        Lba:
            j7.w1 r8 = r7.f277958b
            r8.i(r0)
            r7.f277958b = r0
            return
        Lc2:
            j7.g3 r8 = new j7.g3
            java.lang.String r0 = "Invalid document. Root element must be <svg>"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.r3.f(org.xml.sax.Attributes):void");
    }

    public t2 g(InputStream inputStream, boolean z16) throws IOException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i16 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i16 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            if (z16) {
                try {
                    inputStream.mark(4096);
                    byte[] bArr = new byte[4096];
                    String str = new String(bArr, 0, inputStream.read(bArr));
                    inputStream.reset();
                    if (str.indexOf("<!ENTITY ") >= 0) {
                        E(inputStream);
                        return this.f277957a;
                    }
                } catch (IOException unused2) {
                    F(inputStream);
                    t2 t2Var = this.f277957a;
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                    return t2Var;
                }
            }
            F(inputStream);
            t2 t2Var2 = this.f277957a;
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
            return t2Var2;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused5) {
            }
        }
    }

    public final void h(t1 t1Var, Attributes attributes) {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            String strTrim = attributes.getValue(i16).trim();
            int iOrdinal = n3.a(attributes.getLocalName(i16)).ordinal();
            if (iOrdinal != 73) {
                switch (iOrdinal) {
                    case 52:
                        p3 p3Var = new p3(strTrim);
                        HashSet hashSet = new HashSet();
                        while (!p3Var.f()) {
                            String strL = p3Var.l();
                            if (strL.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                                hashSet.add(strL.substring(35));
                            } else {
                                hashSet.add("UNSUPPORTED");
                            }
                            p3Var.q();
                        }
                        t1Var.h(hashSet);
                        break;
                    case 53:
                        t1Var.l(strTrim);
                        break;
                    case 54:
                        p3 p3Var2 = new p3(strTrim);
                        HashSet hashSet2 = new HashSet();
                        while (!p3Var2.f()) {
                            hashSet2.add(p3Var2.l());
                            p3Var2.q();
                        }
                        t1Var.k(hashSet2);
                        break;
                    case 55:
                        List listT = t(strTrim);
                        t1Var.b(listT != null ? new HashSet(listT) : new HashSet(0));
                        break;
                }
            } else {
                p3 p3Var3 = new p3(strTrim);
                HashSet hashSet3 = new HashSet();
                while (!p3Var3.f()) {
                    String strL2 = p3Var3.l();
                    int iIndexOf = strL2.indexOf(45);
                    if (iIndexOf != -1) {
                        strL2 = strL2.substring(0, iIndexOf);
                    }
                    hashSet3.add(new Locale(strL2, "", "").getLanguage());
                    p3Var3.q();
                }
                t1Var.d(hashSet3);
            }
        }
    }

    public final void i(y1 y1Var, Attributes attributes) throws g3 {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            String qName = attributes.getQName(i16);
            if (qName.equals(d4.COL_ID) || qName.equals("xml:id")) {
                y1Var.f278041c = attributes.getValue(i16).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i16).trim();
                if ("default".equals(strTrim)) {
                    y1Var.f278042d = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new g3("Invalid value for \"xml:space\" attribute: " + strTrim);
                    }
                    y1Var.f278042d = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public final void j(n0 n0Var, Attributes attributes) throws g3 {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            String strTrim = attributes.getValue(i16).trim();
            int iOrdinal = n3.a(attributes.getLocalName(i16)).ordinal();
            if (iOrdinal == 23) {
                n0Var.f277874j = D(strTrim);
            } else if (iOrdinal != 24) {
                if (iOrdinal != 26) {
                    if (iOrdinal != 60) {
                        continue;
                    } else {
                        try {
                            n0Var.f277875k = o0.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new g3("Invalid spreadMethod attribute. \"" + strTrim + "\" is not a valid value.");
                        }
                    }
                } else if ("".equals(attributes.getURI(i16)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i16))) {
                    n0Var.f277876l = strTrim;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                n0Var.f277873i = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new g3("Invalid value for attribute gradientUnits");
                }
                n0Var.f277873i = Boolean.TRUE;
            }
        }
    }

    public final void k(d1 d1Var, Attributes attributes, String str) throws g3 {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            if (n3.a(attributes.getLocalName(i16)) == n3.points) {
                p3 p3Var = new p3(attributes.getValue(i16));
                ArrayList arrayList = new ArrayList();
                p3Var.q();
                while (!p3Var.f()) {
                    float fI = p3Var.i();
                    if (Float.isNaN(fI)) {
                        throw new g3("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    p3Var.p();
                    float fI2 = p3Var.i();
                    if (Float.isNaN(fI2)) {
                        throw new g3("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    p3Var.p();
                    arrayList.add(Float.valueOf(fI));
                    arrayList.add(Float.valueOf(fI2));
                }
                d1Var.f277775o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    d1Var.f277775o[i17] = ((Float) it.next()).floatValue();
                    i17++;
                }
            }
        }
    }

    public final void l(y1 y1Var, Attributes attributes) {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            String strTrim = attributes.getValue(i16).trim();
            if (strTrim.length() != 0) {
                int iOrdinal = n3.a(attributes.getLocalName(i16)).ordinal();
                if (iOrdinal == 0) {
                    f fVar = new f(strTrim);
                    ArrayList arrayList = null;
                    while (!fVar.f()) {
                        String strL = fVar.l();
                        if (strL != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(strL);
                            fVar.q();
                        }
                    }
                    y1Var.f278045g = arrayList;
                } else if (iOrdinal != 72) {
                    if (y1Var.f278043e == null) {
                        y1Var.f278043e = new r1();
                    }
                    H(y1Var.f278043e, attributes.getLocalName(i16), attributes.getValue(i16).trim());
                } else {
                    f fVar2 = new f(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (!fVar2.f()) {
                        fVar2.q();
                        String strT = fVar2.t();
                        fVar2.q();
                        if (!fVar2.d(';')) {
                            if (!fVar2.d(':')) {
                                break;
                            }
                            fVar2.q();
                            String strU = fVar2.u();
                            if (strU != null) {
                                fVar2.q();
                                if (fVar2.f() || fVar2.d(';')) {
                                    if (y1Var.f278044f == null) {
                                        y1Var.f278044f = new r1();
                                    }
                                    H(y1Var.f278044f, strT, strU);
                                    fVar2.q();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void m(n2 n2Var, Attributes attributes) {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            String strTrim = attributes.getValue(i16).trim();
            int iOrdinal = n3.a(attributes.getLocalName(i16)).ordinal();
            if (iOrdinal == 9) {
                n2Var.f277883p = x(strTrim);
            } else if (iOrdinal == 10) {
                n2Var.f277884q = x(strTrim);
            } else if (iOrdinal == 82) {
                n2Var.f277881n = x(strTrim);
            } else if (iOrdinal == 83) {
                n2Var.f277882o = x(strTrim);
            }
        }
    }

    public final void n(r0 r0Var, Attributes attributes) {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            if (n3.a(attributes.getLocalName(i16)) == n3.transform) {
                r0Var.m(D(attributes.getValue(i16)));
            }
        }
    }

    public final void o(e2 e2Var, Attributes attributes) throws g3 {
        for (int i16 = 0; i16 < attributes.getLength(); i16++) {
            String strTrim = attributes.getValue(i16).trim();
            int iOrdinal = n3.a(attributes.getLocalName(i16)).ordinal();
            if (iOrdinal == 48) {
                B(e2Var, strTrim);
            } else if (iOrdinal != 80) {
                continue;
            } else {
                p3 p3Var = new p3(strTrim);
                p3Var.q();
                float fI = p3Var.i();
                p3Var.p();
                float fI2 = p3Var.i();
                p3Var.p();
                float fI3 = p3Var.i();
                p3Var.p();
                float fI4 = p3Var.i();
                if (Float.isNaN(fI) || Float.isNaN(fI2) || Float.isNaN(fI3) || Float.isNaN(fI4)) {
                    throw new g3("Invalid viewBox definition - should have four numbers");
                }
                if (fI3 < 0.0f) {
                    throw new g3("Invalid viewBox. width cannot be negative");
                }
                if (fI4 < 0.0f) {
                    throw new g3("Invalid viewBox. height cannot be negative");
                }
                e2Var.f277783o = new f0(fI, fI2, fI3, fI4);
            }
        }
    }
}
