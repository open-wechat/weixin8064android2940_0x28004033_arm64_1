package lq;

import android.util.Base64;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.SmileyInfo;
import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes10.dex */
public abstract class t {
    public static ArrayList a(r6 r6Var) throws Throwable {
        ArrayList arrayList = new ArrayList();
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamD = w6.D(r6Var);
                try {
                    Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(inputStreamD);
                    document.normalize();
                    NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("item");
                    if (elementsByTagName != null && elementsByTagName.getLength() > 0) {
                        int length = elementsByTagName.getLength();
                        for (int i16 = 0; i16 < length; i16++) {
                            Node nodeItem = elementsByTagName.item(i16);
                            if (nodeItem != null && !x8.K0(nodeItem.getTextContent())) {
                                String strReplaceAll = nodeItem.getTextContent().replaceAll("\"", "");
                                if (strReplaceAll.matches("^(?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?$")) {
                                    strReplaceAll = new String(Base64.decode(strReplaceAll, 0));
                                }
                                if (strReplaceAll.startsWith("\\\\u")) {
                                    String str = "";
                                    for (char c16 : Character.toChars(Integer.parseInt(strReplaceAll.substring(3), 16))) {
                                        str = str + String.valueOf(c16);
                                    }
                                    strReplaceAll = str;
                                }
                                SmileyPanelConfigInfo smileyPanelConfigInfo = new SmileyPanelConfigInfo(i16, strReplaceAll);
                                if (x8.K0(smileyPanelConfigInfo.field_key)) {
                                    m2.j("MicroMsg.EmojiResHelper", "key is null.", null);
                                } else {
                                    arrayList.add(smileyPanelConfigInfo);
                                }
                                smileyPanelConfigInfo.toString();
                            }
                        }
                    }
                    if (inputStreamD != null) {
                        inputStreamD.close();
                    }
                } catch (Exception e16) {
                    e = e16;
                    inputStream = inputStreamD;
                    m2.e("MicroMsg.EmojiResHelper", "parseSmileyPanelConfig parseXML exception:%s", e.toString());
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return arrayList;
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = inputStreamD;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
            }
            return arrayList;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static mv0.g b(r6 r6Var) {
        try {
            bq.k kVar = new bq.k();
            bq.b.f17317a.a(r6Var.o(), kVar);
            mv0.g gVar = kVar.f17325b;
            m2.j("MicroMsg.EmojiResHelper", "parserEmojiEggConfig: %s", Integer.valueOf(gVar.f307228d.size()));
            return gVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.EmojiResHelper", e16, "", new Object[0]);
            return null;
        }
    }

    public static ArrayList c(r6 r6Var) throws IOException {
        InputStream inputStreamD;
        ArrayList arrayList = new ArrayList();
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        try {
            inputStreamD = w6.D(r6Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.EmojiResHelper", "parserSmileyConfig parseXML exception:%s", e16.toString());
        }
        try {
            Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(inputStreamD);
            document.normalize();
            NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("emoji");
            if (elementsByTagName != null && elementsByTagName.getLength() > 0) {
                int length = elementsByTagName.getLength();
                for (int i16 = 0; i16 < length; i16++) {
                    NodeList childNodes = elementsByTagName.item(i16).getChildNodes();
                    if (childNodes != null && childNodes.getLength() > 0) {
                        SmileyInfo smileyInfo = new SmileyInfo();
                        int i17 = 0;
                        while (true) {
                            int iIntValue = -1;
                            if (i17 >= childNodes.getLength()) {
                                break;
                            }
                            Node nodeItem = childNodes.item(i17);
                            String nodeName = nodeItem.getNodeName();
                            if (nodeName.equalsIgnoreCase("key")) {
                                smileyInfo.field_key = nodeItem.getTextContent();
                            } else if (nodeName.equalsIgnoreCase("cn-value")) {
                                if (x8.K0(nodeItem.getTextContent()) || "null".equalsIgnoreCase(nodeItem.getTextContent())) {
                                    smileyInfo.field_cnValue = smileyInfo.field_key;
                                } else {
                                    smileyInfo.field_cnValue = nodeItem.getTextContent();
                                }
                            } else if (nodeName.equalsIgnoreCase("qq-value")) {
                                if (x8.K0(nodeItem.getTextContent()) || "null".equalsIgnoreCase(nodeItem.getTextContent())) {
                                    smileyInfo.field_qqValue = smileyInfo.field_key;
                                } else {
                                    smileyInfo.field_qqValue = nodeItem.getTextContent();
                                }
                            } else if (nodeName.equalsIgnoreCase("en-value")) {
                                if (x8.K0(nodeItem.getTextContent()) || "null".equalsIgnoreCase(nodeItem.getTextContent())) {
                                    smileyInfo.field_enValue = smileyInfo.field_key;
                                } else {
                                    smileyInfo.field_enValue = nodeItem.getTextContent();
                                }
                            } else if (nodeName.equalsIgnoreCase("tw-value")) {
                                if (x8.K0(nodeItem.getTextContent()) || "null".equalsIgnoreCase(nodeItem.getTextContent())) {
                                    smileyInfo.field_twValue = smileyInfo.field_key;
                                } else {
                                    smileyInfo.field_twValue = nodeItem.getTextContent();
                                }
                            } else if (nodeName.equalsIgnoreCase("th-value")) {
                                if (x8.K0(nodeItem.getTextContent()) || "null".equalsIgnoreCase(nodeItem.getTextContent())) {
                                    smileyInfo.field_thValue = smileyInfo.field_key;
                                } else {
                                    smileyInfo.field_thValue = nodeItem.getTextContent();
                                }
                            } else if (nodeName.equalsIgnoreCase(DownloadInfo.FILENAME)) {
                                smileyInfo.field_fileName = nodeItem.getTextContent();
                            } else if (nodeName.equalsIgnoreCase("eggIndex")) {
                                try {
                                    iIntValue = Integer.valueOf(nodeItem.getTextContent()).intValue();
                                } catch (Exception e17) {
                                    boolean z16 = x8.f182599a;
                                    m2.e("MicroMsg.EmojiResHelper", c4.c(e17), null);
                                }
                                smileyInfo.field_eggIndex = iIntValue;
                            }
                            i17++;
                        }
                        smileyInfo.field_position = -1;
                        smileyInfo.toString();
                        if (x8.K0(smileyInfo.field_key)) {
                            m2.j("MicroMsg.EmojiResHelper", "key is empty", null);
                        } else {
                            arrayList.add(smileyInfo);
                        }
                    }
                }
            }
            if (inputStreamD != null) {
                inputStreamD.close();
            }
            if (arrayList.size() == 0) {
                m2.s("MicroMsg.EmojiResHelper", "parserSmileyConfig empty!", null);
            }
            return arrayList;
        } finally {
        }
    }

    public static int d(String str) {
        int iOptInt = -1;
        if (w6.k(str)) {
            try {
                iOptInt = new lf0.g(w6.N(str)).optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, -1);
            } catch (Exception e16) {
                m2.n("MicroMsg.EmojiResHelper", e16, "readConfigVersion fail", new Object[0]);
            }
        }
        m2.j("MicroMsg.EmojiResHelper", "readConfigVersion: %s, %s", Integer.valueOf(iOptInt), str);
        return iOptInt;
    }
}
