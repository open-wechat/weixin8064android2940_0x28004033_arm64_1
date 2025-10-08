package com.tencent.mm.storage;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes9.dex */
public class c extends gl.d implements Serializable {
    public static final ht4.e0 E = gl.d.initAutoDBInfo(c.class);
    public Map D = null;

    @Override // gl.d, ht4.f0
    public ht4.e0 getDBInfo() {
        return E;
    }

    public boolean isValid() {
        long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
        return jI1 >= this.field_startTime && jI1 <= this.field_endTime;
    }

    public Map y0() {
        if (this.D == null) {
            String str = this.field_rawXML;
            HashMap map = new HashMap();
            Element elementD = com.tencent.mm.model.newabtest.b.d(str);
            if (elementD == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ABTestParser", "Raw XML string parsing failed, xml: %s", str);
            } else {
                NodeList elementsByTagName = elementD.getElementsByTagName("args");
                if (elementsByTagName.getLength() > 0) {
                    NodeList childNodes = elementsByTagName.item(0).getChildNodes();
                    for (int i16 = 0; i16 < childNodes.getLength(); i16++) {
                        Node nodeItem = childNodes.item(i16);
                        if (nodeItem.getNodeType() == 1 && nodeItem.getNodeName().equals("arg")) {
                            Element element = (Element) nodeItem;
                            NodeList elementsByTagName2 = element.getElementsByTagName("key");
                            NodeList elementsByTagName3 = element.getElementsByTagName("value");
                            if (elementsByTagName2.getLength() != 0 && elementsByTagName3.getLength() != 0) {
                                map.put(elementsByTagName2.item(0).getTextContent(), elementsByTagName3.item(0).getTextContent());
                            }
                        }
                    }
                }
            }
            this.D = map;
        }
        return this.D;
    }
}
