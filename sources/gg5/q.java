package gg5;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* loaded from: classes6.dex */
public abstract class q {
    public static String a(File file, int i16, String str) {
        FileInputStream fileInputStream;
        byte[] bArr;
        try {
            bArr = new byte[i16];
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th6) {
            th = th6;
            fileInputStream = null;
        }
        try {
            int i17 = fileInputStream.read(bArr, 0, i16);
            if (i17 != i16) {
                return null;
            }
            String str2 = new String(bArr, 0, i17);
            int iIndexOf = str2.indexOf(str);
            if (iIndexOf < 0) {
                return null;
            }
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str2.substring(iIndexOf).getBytes());
            if (bArrDigest != null && bArrDigest.length != 0) {
                StringBuilder sb6 = new StringBuilder(bArrDigest.length);
                for (byte b16 : bArrDigest) {
                    String hexString = Integer.toHexString(b16 & 255);
                    if (hexString.length() == 1) {
                        sb6.append(0);
                    }
                    sb6.append(hexString);
                }
                return sb6.toString().toUpperCase();
            }
            return null;
        } catch (Throwable th7) {
            th = th7;
            try {
                w3.c("ConfigParser", "getConfigCheckValue error:" + th);
                return null;
            } finally {
                v.l(fileInputStream);
            }
        }
    }

    public static l[] b(Element element) {
        NodeList elementsByTagName = element.getElementsByTagName("Patch");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            return null;
        }
        l[] lVarArr = new l[elementsByTagName.getLength()];
        for (int i16 = 0; i16 < elementsByTagName.getLength(); i16++) {
            l lVar = new l();
            Element element2 = (Element) elementsByTagName.item(i16);
            lVar.f246990b = element2.getAttribute("url");
            lVar.f246989a = k(element2, "targetVersion");
            lVar.f246991c = element2.getAttribute("md5");
            lVar.f246992d = h(element2, "useCellular");
            lVar.f246993e = h(element2, "useCdn");
            if (!element2.hasAttribute("patchType")) {
                lVar.f246994f = 1;
            } else if (element2.getAttribute("patchType").equals("1")) {
                lVar.f246994f = 1;
            } else {
                if (!element2.getAttribute("patchType").equals("2")) {
                    w3.c("ConfigParser", "getPatches, error, unknown patchType");
                    return null;
                }
                lVar.f246994f = 2;
            }
            lVarArr[i16] = lVar;
        }
        return lVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static j c(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3;
        FileInputStream fileInputStream4;
        FileInputStream fileInputStream5;
        FileInputStream fileInputStream6;
        j jVar;
        Element documentElement;
        FileInputStream fileInputStream7 = null;
        if (str == null) {
            w3.a("ConfigParser", "parse config failed, path is empty");
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            w3.a("ConfigParser", "parse config failed, file not exist");
            return null;
        }
        String strA = a(file, (int) file.length(), "<Versions>");
        w3.f("ConfigParser", "parse base config, file:" + file.getAbsolutePath());
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        try {
            try {
                fileInputStream4 = new FileInputStream(file);
            } catch (IOException e16) {
                e = e16;
                fileInputStream3 = null;
            } catch (ParserConfigurationException e17) {
                e = e17;
                fileInputStream2 = null;
            } catch (SAXException e18) {
                e = e18;
                fileInputStream = null;
            }
            try {
                try {
                    jVar = new j();
                } catch (IOException e19) {
                    e = e19;
                } catch (ParserConfigurationException e26) {
                    e = e26;
                } catch (SAXException e27) {
                    e = e27;
                }
                try {
                    documentElement = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(fileInputStream4).getDocumentElement();
                } catch (IOException e28) {
                    e = e28;
                    fileInputStream7 = jVar;
                    fileInputStream3 = fileInputStream7;
                    fileInputStream7 = fileInputStream4;
                    w3.a("ConfigParser", "parse config failed, IOException:" + e);
                    fileInputStream5 = fileInputStream3;
                    v.l(fileInputStream7);
                    fileInputStream6 = fileInputStream5;
                    return fileInputStream6;
                } catch (ParserConfigurationException e29) {
                    e = e29;
                    fileInputStream7 = jVar;
                    fileInputStream2 = fileInputStream7;
                    fileInputStream7 = fileInputStream4;
                    w3.a("ConfigParser", "parse config failed, ParserConfigurationException:" + e);
                    fileInputStream5 = fileInputStream2;
                    v.l(fileInputStream7);
                    fileInputStream6 = fileInputStream5;
                    return fileInputStream6;
                } catch (SAXException e36) {
                    e = e36;
                    fileInputStream7 = jVar;
                    fileInputStream = fileInputStream7;
                    fileInputStream7 = fileInputStream4;
                    w3.a("ConfigParser", "parse config failed, SAXException:" + e);
                    fileInputStream5 = fileInputStream;
                    v.l(fileInputStream7);
                    fileInputStream6 = fileInputStream5;
                    return fileInputStream6;
                }
                if (documentElement == null) {
                    w3.a("ConfigParser", "parse config failed, xml is corrupted");
                } else {
                    jVar.f246952a = documentElement.getAttribute("checkvalue");
                    jVar.f246953b = documentElement.getAttribute("signature");
                    String str2 = jVar.f246952a;
                    if (str2 == null || !str2.equalsIgnoreCase(strA)) {
                        t0.d(34L, 1);
                        w3.a("ConfigParser", "parse config failed, checkValue not match");
                    } else {
                        if (t.a(jVar.f246952a, jVar.f246953b, "MHYwEAYHKoZIzj0CAQYFK4EEACIDYgAElTrKAIIFSlvo+nwaPfs/mOUwWxBMLvtZ\nLJzLBPmZsBp5JhCEf91FTaJTAnxQN77mxuzil4rN7YLV5S2h3nNOlKKfEnf4lpc4\nzsCGoyHQX0gGYYTAHPmL+qUv6MO4YMAn")) {
                            jVar.f246954c = documentElement.getAttribute("configVer");
                            jVar.f246956e = d(documentElement);
                            g(jVar, documentElement);
                            v.l(fileInputStream4);
                            fileInputStream6 = jVar;
                            return fileInputStream6;
                        }
                        t0.d(95L, 1);
                        w3.a("ConfigParser", "parse config failed, signature not match");
                    }
                }
                v.l(fileInputStream4);
                return null;
            } catch (Throwable th6) {
                th = th6;
                v.l(fileInputStream4);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            fileInputStream4 = null;
        }
    }

    public static i[] d(Element element) {
        if (element == null) {
            return null;
        }
        try {
            NodeList elementsByTagName = element.getElementsByTagName("command");
            StringBuilder sb6 = new StringBuilder("parseCommandList, size:");
            sb6.append(elementsByTagName != null ? elementsByTagName.getLength() : 0);
            w3.b("ConfigParser", sb6.toString());
            if (elementsByTagName != null && elementsByTagName.getLength() != 0) {
                i[] iVarArr = new i[elementsByTagName.getLength()];
                for (int i16 = 0; i16 < elementsByTagName.getLength(); i16++) {
                    i iVar = new i();
                    Element element2 = (Element) elementsByTagName.item(i16);
                    iVar.f246946b = element2.getAttribute("optype");
                    iVar.f246947c = element2.getAttribute("opvalue");
                    iVar.f246948d = element2.getAttribute("module");
                    e(iVar.f246945a, element2);
                    iVarArr[i16] = iVar;
                }
                return iVarArr;
            }
        } catch (Throwable th6) {
            w3.d("ConfigParser", "parseCommandList error", th6);
        }
        return null;
    }

    public static void e(k kVar, Element element) {
        kVar.f246965c = k(element, "apkMin");
        kVar.f246966d = k(element, "apkMax");
        kVar.f246967e = k(element, "usingApkMin");
        kVar.f246968f = k(element, "usingApkMax");
        kVar.f246969g = k(element, "preDownApkMin");
        kVar.f246970h = k(element, "preDownApkMax");
        kVar.f246963a = k(element, "sdkMin");
        kVar.f246964b = k(element, "sdkMax");
        kVar.f246971i = k(element, "apiMin");
        kVar.f246972j = k(element, "apiMax");
        kVar.f246973k = k(element, "targetApiMin");
        kVar.f246974l = k(element, "targetApiMax");
        kVar.f246975m = element.getAttribute("forbidDeviceRegex");
        kVar.f246976n = element.getAttribute("whiteDeviceRegex");
        kVar.f246986x = element.getAttribute("forbidAppRegex");
        kVar.f246987y = element.getAttribute("whiteAppRegex");
        kVar.f246977o = k(element, "grayMin");
        kVar.f246978p = k(element, "grayMax");
        kVar.f246979q = k(element, "dayGrayMin");
        kVar.f246980r = k(element, "dayGrayMax");
        kVar.f246981s = k(element, "chromeMin");
        kVar.f246982t = k(element, "chromeMax");
        kVar.f246983u = k(element, "usertype");
        kVar.f246988z = k(element, "x5sdkmin");
        kVar.A = k(element, "x5sdkmax");
        kVar.B = k(element, "x5coremin");
        kVar.C = k(element, "x5coremax");
        kVar.f246984v = i(element, "hoursStart", -1.0d);
        kVar.f246985w = i(element, "hoursEnd", -1.0d);
        kVar.E = element.getAttribute("runtimeAbis");
        kVar.G = element.getAttribute("blackRuntimeAbis");
        kVar.D = element.getAttribute("deviceAbis");
        kVar.F = element.getAttribute("blackDeviceAbis");
        kVar.H = l(element, "appClientVerMin");
        kVar.I = l(element, "appClientVerMax");
        kVar.f246962J = element.getAttribute("appInfoWhiteList");
        kVar.K = element.getAttribute("appInfoBlackList");
    }

    public static void f(m mVar, Element element) {
        NodeList elementsByTagName = element.getElementsByTagName("PluginInfo");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            return;
        }
        mVar.f247000d = new n[elementsByTagName.getLength()];
        for (int i16 = 0; i16 < elementsByTagName.getLength(); i16++) {
            Element element2 = (Element) elementsByTagName.item(i16);
            n nVar = new n();
            nVar.f247006u = element2.getAttribute(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            nVar.f246925a = k(element2, ProviderConstants.API_COLNAME_FEATURE_VERSION);
            nVar.f246928d = element2.getAttribute("fullurl");
            nVar.f246936l = element2.getAttribute("md5");
            nVar.f246938n = h(element2, "useCellular");
            nVar.f246940p = h(element2, "lowPriority");
            nVar.f246939o = h(element2, "useCdn");
            nVar.f246935k = k(element2, "period");
            nVar.f246926b = k(element2, "versionId");
            nVar.f246932h = element2.getAttribute("updateSchedule");
            nVar.f246933i = element2.getAttribute("releaseDate");
            nVar.f246941q = element2.getAttribute("UPDATE_SPEED_CONFIG");
            nVar.f246942r = element2.getAttribute("UPDATE_FORWARD_SPEED_CONFIG");
            nVar.f246943s = element2.getAttribute("UPDATE_SCHEDULE_TIME_RANGE_BIND");
            nVar.f246930f = j(element2, "updateStartTime", -1.0f);
            nVar.f246931g = j(element2, "updateEndTime", -1.0f);
            e(nVar.f246927c, element2);
            nVar.f246934j = b(element2);
            mVar.f247000d[i16] = nVar;
        }
    }

    public static void g(j jVar, Element element) {
        NodeList elementsByTagName;
        NodeList elementsByTagName2 = element.getElementsByTagName("VersionInfo");
        if (elementsByTagName2 == null || elementsByTagName2.getLength() == 0) {
            return;
        }
        jVar.f246955d = new o[elementsByTagName2.getLength()];
        for (int i16 = 0; i16 < elementsByTagName2.getLength(); i16++) {
            o oVar = new o();
            Element element2 = (Element) elementsByTagName2.item(i16);
            oVar.f246928d = element2.getAttribute("fullurl");
            oVar.f246929e = element2.getAttribute("fullSevenZipUrl");
            oVar.f246936l = element2.getAttribute("md5");
            oVar.f246937m = element2.getAttribute("sevenZipMd5");
            e(oVar.f246927c, element2);
            oVar.f246935k = k(element2, "period");
            oVar.f246925a = k(element2, ProviderConstants.API_COLNAME_FEATURE_VERSION);
            oVar.f246938n = h(element2, "useCellular");
            oVar.f246940p = h(element2, "lowPriority");
            oVar.f246939o = h(element2, "useCdn");
            oVar.f246926b = k(element2, "versionId");
            oVar.f246932h = element2.getAttribute("updateSchedule");
            oVar.f246933i = element2.getAttribute("releaseDate");
            element2.getAttribute("updateHourSpeed");
            oVar.f246941q = element2.getAttribute("UPDATE_SPEED_CONFIG");
            oVar.f246942r = element2.getAttribute("UPDATE_FORWARD_SPEED_CONFIG");
            oVar.f246943s = element2.getAttribute("UPDATE_SCHEDULE_TIME_RANGE_BIND");
            oVar.f246930f = j(element2, "updateStartTime", -1.0f);
            oVar.f246931g = j(element2, "updateEndTime", -1.0f);
            oVar.f246944t = h(element2, "forbidDownloadWhenNoUin");
            String attribute = element2.getAttribute("tryUseSharedCore");
            if (attribute != null && !attribute.isEmpty()) {
                oVar.f247032v = Boolean.parseBoolean(attribute);
            }
            oVar.f247033w = h(element2, "supportPredown");
            p pVar = oVar.f247031u;
            if (pVar != null && (elementsByTagName = element2.getElementsByTagName("Description")) != null && elementsByTagName.getLength() != 0) {
                pVar.f247050a = ((Element) elementsByTagName.item(0)).getAttribute("versionStr");
            }
            oVar.f246934j = b(element2);
            jVar.f246955d[i16] = oVar;
        }
    }

    public static boolean h(Element element, String str) {
        String attribute;
        if (element != null && (attribute = element.getAttribute(str)) != null && !attribute.isEmpty()) {
            try {
                return Boolean.parseBoolean(attribute);
            } catch (Throwable th6) {
                w3.d("ConfigParser", "safeGetBoolean error", th6);
            }
        }
        return false;
    }

    public static double i(Element element, String str, double d16) {
        String attribute;
        if (element != null && (attribute = element.getAttribute(str)) != null && !attribute.isEmpty()) {
            try {
                return Double.parseDouble(attribute);
            } catch (Throwable th6) {
                w3.d("ConfigParser", "safeGetDouble error", th6);
            }
        }
        return d16;
    }

    public static float j(Element element, String str, float f16) {
        String attribute;
        if (element != null && (attribute = element.getAttribute(str)) != null && !attribute.isEmpty()) {
            try {
                return Float.parseFloat(attribute);
            } catch (Throwable th6) {
                w3.d("ConfigParser", "safeGetFloat error", th6);
            }
        }
        return f16;
    }

    public static int k(Element element, String str) {
        String attribute;
        if (element != null && (attribute = element.getAttribute(str)) != null && !attribute.isEmpty()) {
            try {
                return Integer.parseInt(attribute);
            } catch (Throwable th6) {
                w3.d("ConfigParser", "safeGetInt error", th6);
            }
        }
        return 0;
    }

    public static int l(Element element, String str) {
        String attribute;
        if (element != null && (attribute = element.getAttribute(str)) != null && !attribute.isEmpty()) {
            if (attribute.contains("0x")) {
                attribute = attribute.trim().substring(2);
            }
            try {
                return Integer.parseInt(attribute, 16);
            } catch (Throwable th6) {
                w3.d("ConfigParser", "safeGetIntFromHex error", th6);
            }
        }
        return 0;
    }
}
