package dl4;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import nt0.ac;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import wq4.b4;
import wq4.oh5;
import yy0.j1;

/* loaded from: classes9.dex */
public class r implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) throws ParserConfigurationException, SAXException, IOException {
        b4 b4Var;
        oh5 oh5Var;
        Element documentElement;
        int i16;
        jl4.a aVar = null;
        if (p0Var == null || (b4Var = p0Var.f66635a) == null || (oh5Var = b4Var.f395287h) == null) {
            m2.j("MicroMsg.WelabNewMsgLsn", "recv null msg", null);
            return;
        }
        String strG = j1.g(oh5Var);
        m2.j("MicroMsg.WelabNewMsgLsn", "recv addMsg " + strG, null);
        String strReplaceAll = strG.replaceAll(">\n+\\s*<", "><");
        jl4.a aVar2 = new jl4.a();
        try {
            InputSource inputSource = new InputSource(new ByteArrayInputStream(strReplaceAll.getBytes()));
            DocumentBuilder documentBuilderNewDocumentBuilder = z.f214918a;
            if (documentBuilderNewDocumentBuilder == null) {
                documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                z.f214918a = documentBuilderNewDocumentBuilder;
            }
            Document document = documentBuilderNewDocumentBuilder.parse(inputSource);
            document.normalize();
            documentElement = document.getDocumentElement();
        } catch (Exception e16) {
            m2.e("MicroMsg.Welabparser", e16.toString(), null);
            documentElement = null;
        }
        if (documentElement != null) {
            NamedNodeMap attributes = documentElement.getAttributes();
            if (attributes != null) {
                Node namedItem = attributes.getNamedItem("type");
                if (namedItem == null || !"newabtestlabs".equals(namedItem.getNodeValue())) {
                    m2.j("MicroMsg.Welabparser", "recv illegal type msg", null);
                } else {
                    NodeList elementsByTagName = documentElement.getElementsByTagName("prioritylevel");
                    int iO = elementsByTagName.getLength() > 0 ? x8.O(elementsByTagName.item(0).getTextContent(), 1) : 1;
                    NodeList elementsByTagName2 = documentElement.getElementsByTagName("status");
                    if (elementsByTagName2.getLength() > 0) {
                        aVar2.field_status = x8.O(elementsByTagName2.item(0).getTextContent(), 1);
                    }
                    aVar2.field_prioritylevel = iO;
                    NodeList childNodes = documentElement.getChildNodes();
                    for (int i17 = 0; i17 < childNodes.getLength(); i17++) {
                        Node nodeItem = childNodes.item(i17);
                        if (nodeItem != null && nodeItem.getNodeType() == 1 && nodeItem.getNodeName().equals("expinfo")) {
                            try {
                                z.c((Element) nodeItem, aVar2);
                            } catch (Exception e17) {
                                m2.e("MicroMsg.Welabparser", e17.getMessage(), null);
                            }
                        }
                    }
                }
            }
            if (aVar == null && aVar.isValid()) {
                if (aVar.field_status == 1) {
                    q.f214902c.c().delete(aVar, "expId");
                } else {
                    q qVar = q.f214902c;
                    il4.a aVarC = qVar.c();
                    if (!aVarC.replace(aVar)) {
                        aVarC.insert(aVar);
                    }
                    ll4.h.f298711c.c(aVar);
                    int i18 = aVar.field_idkey;
                    if (i18 > 0 && (i16 = aVar.field_idkeyValue) >= 0) {
                        g0.INSTANCE.idkeyStat(i18, i16, 1L, false);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVar);
                    qVar.f(arrayList);
                }
                y.b(aVar.field_LabsAppId, 6, false);
                return;
            }
        }
        m2.e("MicroMsg.Welabparser", "Msg parsing failed, msg: %s", strReplaceAll);
        aVar = aVar2;
        if (aVar == null) {
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
