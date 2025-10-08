package com.tencent.mm.rfx;

import android.content.res.AssetManager;
import android.util.Xml;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import qa5.k;

/* loaded from: classes11.dex */
public class RfxPagFont {
    private static final String DefaultLanguage = "zh-Hans";
    private static final String SystemFontConfigPath_JellyBean = "/system/etc/fallback_fonts.xml";
    private static final String SystemFontConfigPath_Lollipop = "/system/etc/fonts.xml";
    private static final String SystemFontPath = "/system/fonts/";
    public String fontFamily;
    public String fontStyle;
    private static final String[] FallbackFontFileNames = {"/system/fonts/NotoSansCJK-Regular.ttc", "/system/fonts/NotoSansSC-Regular.otf", "/system/fonts/DroidSansFallback.ttf"};
    private static final Pattern FILENAME_WHITESPACE_PATTERN = Pattern.compile("^[ \\n\\r\\t]+|[ \\n\\r\\t]+$");
    private static boolean systemFontLoaded = false;

    static {
        k.a("xlabeffect");
    }

    public RfxPagFont() {
        this.fontFamily = "";
        this.fontStyle = "";
    }

    private static void RegisterFallbackFonts() {
        if (systemFontLoaded) {
            return;
        }
        systemFontLoaded = true;
        int i16 = 0;
        c[] lollipop = new c[0];
        try {
            lollipop = new File(SystemFontConfigPath_Lollipop).exists() ? parseLollipop() : parseJellyBean();
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c fontByLanguage = getFontByLanguage(lollipop, DefaultLanguage);
        if (fontByLanguage != null) {
            addFont(fontByLanguage, arrayList, arrayList2);
        }
        for (String str : FallbackFontFileNames) {
            c cVar = new c(null);
            cVar.f181745b = str;
            addFont(cVar, arrayList, arrayList2);
        }
        for (c cVar2 : lollipop) {
            addFont(cVar2, arrayList, arrayList2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        int[] iArr = new int[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            iArr[i16] = ((Integer) it.next()).intValue();
            i16++;
        }
        SetFallbackFontPaths(strArr, iArr);
    }

    public static native RfxPagFont RegisterFont(AssetManager assetManager, String str, int i16, String str2, String str3);

    public static RfxPagFont RegisterFont(String str) {
        return RegisterFont(str, 0);
    }

    public static native RfxPagFont RegisterFont(String str, int i16, String str2, String str3);

    public static RfxPagFont RegisterFontBytes(byte[] bArr, int i16, int i17) {
        return RegisterFontBytes(bArr, i16, i17, "", "");
    }

    private static native RfxPagFont RegisterFontBytes(byte[] bArr, int i16, int i17, String str, String str2);

    private static native void SetFallbackFontPaths(String[] strArr, int[] iArr);

    public static void UnregisterFont(RfxPagFont rfxPagFont) {
        UnregisterFont(rfxPagFont.fontFamily, rfxPagFont.fontStyle);
    }

    private static native void UnregisterFont(String str, String str2);

    private static void addFont(c cVar, ArrayList<String> arrayList, ArrayList<Integer> arrayList2) {
        if (!arrayList.contains(cVar.f181745b) && new File(cVar.f181745b).exists()) {
            arrayList.add(cVar.f181745b);
            arrayList2.add(Integer.valueOf(cVar.f181746c));
        }
    }

    private static c getFontByLanguage(c[] cVarArr, String str) {
        String lowerCase = str.toLowerCase();
        for (c cVar : cVarArr) {
            if (cVar.f181744a.toLowerCase().equals(lowerCase)) {
                return cVar;
            }
        }
        return null;
    }

    private static c[] parseJellyBean() throws IOException {
        c[] cVarArr = new c[0];
        try {
            FileInputStream fileInputStream = new FileInputStream(SystemFontConfigPath_JellyBean);
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, null);
                xmlPullParserNewPullParser.nextTag();
                return readFamiliesJellyBean(xmlPullParserNewPullParser);
            } finally {
                fileInputStream.close();
            }
        } catch (IOException unused) {
            return cVarArr;
        }
    }

    private static c[] parseLollipop() throws IOException {
        c[] cVarArr = new c[0];
        try {
            FileInputStream fileInputStream = new FileInputStream(SystemFontConfigPath_Lollipop);
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, null);
                xmlPullParserNewPullParser.nextTag();
                return readFamilies(xmlPullParserNewPullParser);
            } finally {
                fileInputStream.close();
            }
        } catch (IOException unused) {
            return cVarArr;
        }
    }

    private static c[] readFamilies(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, null, "familyset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("family")) {
                    readFamily(xmlPullParser, arrayList);
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        c[] cVarArr = new c[arrayList.size()];
        arrayList.toArray(cVarArr);
        return cVarArr;
    }

    private static c[] readFamiliesJellyBean(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, null, "familyset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("family")) {
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            if (xmlPullParser.getName().equals("fileset")) {
                                readFileset(xmlPullParser, arrayList);
                            } else {
                                skip(xmlPullParser);
                            }
                        }
                    }
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        c[] cVarArr = new c[arrayList.size()];
        arrayList.toArray(cVarArr);
        return cVarArr;
    }

    private static void readFamily(XmlPullParser xmlPullParser, ArrayList<c> arrayList) throws XmlPullParserException, IOException {
        c cVar = null;
        xmlPullParser.getAttributeValue(null, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        String attributeValue = xmlPullParser.getAttributeValue(null, "lang");
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList2.add(readFont(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            c cVar2 = (c) it.next();
            if (cVar2.f181747d == 400) {
                cVar = cVar2;
                break;
            }
        }
        if (cVar == null) {
            cVar = (c) arrayList2.get(0);
        }
        if (cVar.f181745b.isEmpty()) {
            return;
        }
        if (attributeValue == null) {
            attributeValue = "";
        }
        cVar.f181744a = attributeValue;
        arrayList.add(cVar);
    }

    private static void readFileset(XmlPullParser xmlPullParser, ArrayList<c> arrayList) throws XmlPullParserException, IOException {
        c cVar;
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("file")) {
                    arrayList2.add(readFont(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                cVar = null;
                break;
            } else {
                cVar = (c) it.next();
                if (cVar.f181747d == 400) {
                    break;
                }
            }
        }
        if (cVar == null) {
            cVar = (c) arrayList2.get(0);
        }
        if (cVar.f181745b.isEmpty()) {
            return;
        }
        arrayList.add(cVar);
    }

    private static c readFont(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        c cVar = new c(null);
        String attributeValue = xmlPullParser.getAttributeValue(null, oa.b.INDEX);
        cVar.f181746c = attributeValue == null ? 0 : Integer.parseInt(attributeValue);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "weight");
        cVar.f181747d = attributeValue2 == null ? 400 : Integer.parseInt(attributeValue2);
        StringBuilder sb6 = new StringBuilder();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 4) {
                sb6.append(xmlPullParser.getText());
            }
            if (xmlPullParser.getEventType() == 2) {
                skip(xmlPullParser);
            }
        }
        cVar.f181745b = SystemFontPath + FILENAME_WHITESPACE_PATTERN.matcher(sb6).replaceAll("");
        return cVar;
    }

    private static void skip(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i16 = 1;
        while (i16 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i16++;
            } else if (next == 3) {
                i16--;
            }
        }
    }

    public static RfxPagFont RegisterFont(AssetManager assetManager, String str) {
        return RegisterFont(assetManager, str, 0);
    }

    public static RfxPagFont RegisterFont(AssetManager assetManager, String str, int i16) {
        return RegisterFont(assetManager, str, i16, "", "");
    }

    public RfxPagFont(String str, String str2) {
        this.fontFamily = str;
        this.fontStyle = str2;
    }

    public static RfxPagFont RegisterFont(String str, int i16) {
        return RegisterFont(str, i16, "", "");
    }
}
