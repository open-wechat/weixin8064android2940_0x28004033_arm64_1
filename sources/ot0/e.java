package ot0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* loaded from: classes7.dex */
public class e {

    /* renamed from: a */
    public d f322199a = null;

    public boolean a() {
        return this.f322199a != null;
    }

    public final void b(String str) throws SAXException, DOMException, IOException {
        if (x8.K0(str)) {
            m2.s("MicroMsg.abtest.AbTestManager", "[Abtest] parse xml faild. xml is null.", null);
            return;
        }
        m2.j("MicroMsg.abtest.AbTestManager", "[Abtest] parseXML content:%s", str);
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(str.getBytes())));
            document.normalize();
            NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("testcase");
            if (elementsByTagName != null) {
                for (int i16 = 0; i16 < elementsByTagName.getLength(); i16++) {
                    d dVar = new d();
                    NodeList childNodes = elementsByTagName.item(i16).getChildNodes();
                    int length = childNodes.getLength();
                    for (int i17 = 0; i17 < length; i17++) {
                        Node nodeItem = childNodes.item(i17);
                        if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("testpoint")) {
                            NamedNodeMap attributes = nodeItem.getAttributes();
                            i iVar = new i();
                            if (attributes != null) {
                                Node namedItem = attributes.getNamedItem(d4.COL_ID);
                                if (namedItem != null) {
                                    iVar.f322204a = namedItem.getNodeValue();
                                }
                                Node namedItem2 = attributes.getNamedItem("reportid");
                                if (namedItem2 != null) {
                                    namedItem2.getNodeValue();
                                }
                            }
                            nodeItem.getTextContent();
                            dVar.f322198b.put(iVar.f322204a, iVar);
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("verifymd5")) {
                            nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("testcaseid")) {
                            dVar.f322197a = nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("starttime")) {
                            nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("endtime")) {
                            nodeItem.getTextContent();
                        }
                    }
                    if (x8.K0(dVar.f322197a) || !"0".equals(dVar.f322197a)) {
                        this.f322199a = dVar;
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.abtest.AbTestManager", "[Abtest] parseXML exception:%s", e16.toString());
        }
    }
}
