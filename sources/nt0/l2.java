package nt0;

import com.tencent.mm.autogen.events.DeletePackageEvent;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* loaded from: classes7.dex */
public class l2 implements com.tencent.mm.modelbase.i1 {
    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
    }

    @Override // com.tencent.mm.modelbase.t0
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 p0Var) throws SAXException, IOException {
        NamedNodeMap attributes;
        Node namedItem;
        wq4.b4 b4Var = p0Var.f66635a;
        if (b4Var == null || b4Var.f395287h == null) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.DeletePackageMsgExtension", "[oneliang]DeletePackageMsgExtension failed, invalid cmdAM", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeletePackageMsgExtension", "[oneliang]DeletePackageMsgExtension start", null);
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(yy0.j1.g(b4Var.f395287h).getBytes(ProtocolPackage.ServerEncoding))));
            document.normalize();
            NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("deletepackage");
            if (elementsByTagName != null && elementsByTagName.getLength() == 1) {
                NodeList childNodes = elementsByTagName.item(0).getChildNodes();
                int length = childNodes.getLength();
                for (int i16 = 0; i16 < length; i16++) {
                    Node nodeItem = childNodes.item(i16);
                    if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("pack") && (attributes = nodeItem.getAttributes()) != null && (namedItem = attributes.getNamedItem("type")) != null) {
                        com.tencent.mm.sdk.platformtools.x8.O(namedItem.getNodeValue(), 0);
                        DeletePackageEvent deletePackageEvent = new DeletePackageEvent();
                        deletePackageEvent.f51434g.getClass();
                        deletePackageEvent.e();
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeletePackageMsgExtension", "[oneliang]DeletePackageMsgExtension end", null);
            return null;
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DeletePackageMsgExtension", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return null;
        }
    }
}
