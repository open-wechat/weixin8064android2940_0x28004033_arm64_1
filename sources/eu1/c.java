package eu1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import wq4.af0;

/* loaded from: classes9.dex */
public abstract class c {
    public static ArrayList a(String str) throws SAXException, IOException {
        if (x8.K0(str)) {
            m2.s("MicroMsg.emoji.EmojiBackupXMLParser", "[backup emotion parser] parse xml faild. xml is null.", null);
            return null;
        }
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(str.getBytes())));
            document.normalize();
            NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("EmojiMd5");
            if (elementsByTagName != null && elementsByTagName.getLength() > 0) {
                ArrayList arrayList = new ArrayList();
                int length = elementsByTagName.getLength();
                for (int i16 = 0; i16 < length; i16++) {
                    Node nodeItem = elementsByTagName.item(i16);
                    af0 af0Var = new af0();
                    String lowerCase = nodeItem.getTextContent().toLowerCase();
                    NamedNodeMap attributes = nodeItem.getAttributes();
                    Node namedItem = attributes.getNamedItem("thumburl");
                    if (namedItem != null) {
                        af0Var.f394715f = namedItem.getNodeValue();
                    }
                    Node namedItem2 = attributes.getNamedItem("cdnurl");
                    if (namedItem2 != null) {
                        af0Var.f394714e = namedItem2.getNodeValue();
                    }
                    Node namedItem3 = attributes.getNamedItem("productid");
                    if (namedItem3 != null) {
                        af0Var.f394719m = namedItem3.getNodeValue();
                    }
                    Node namedItem4 = attributes.getNamedItem("designerid");
                    if (namedItem4 != null) {
                        af0Var.f394716g = namedItem4.getNodeValue();
                    }
                    Node namedItem5 = attributes.getNamedItem("aeskey");
                    if (namedItem5 != null) {
                        af0Var.f394718i = namedItem5.getNodeValue();
                    }
                    Node namedItem6 = attributes.getNamedItem("encrypturl");
                    if (namedItem6 != null) {
                        af0Var.f394717h = namedItem6.getNodeValue();
                    }
                    Node namedItem7 = attributes.getNamedItem("activityid");
                    if (namedItem7 != null) {
                        af0Var.f394722p = namedItem7.getNodeValue();
                    }
                    af0Var.f394713d = lowerCase;
                    arrayList.add(af0Var);
                }
                return arrayList;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiBackupXMLParser", "[parser] parseXML exception:%s", e16.toString());
        }
        return null;
    }
}
