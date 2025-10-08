package eu1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* loaded from: classes10.dex */
public abstract class h {
    public static ArrayList a(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.emoji.EmojiRecommendXMLParser", "[recommend emotion parser] parse xml faild. xml is null.", null);
            return null;
        }
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(str.getBytes())));
            document.normalize();
            NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("Emotion");
            if (elementsByTagName != null && elementsByTagName.getLength() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < elementsByTagName.getLength(); i16++) {
                    EmojiGroupInfo emojiGroupInfo = new EmojiGroupInfo();
                    NodeList childNodes = elementsByTagName.item(i16).getChildNodes();
                    int length = childNodes.getLength();
                    for (int i17 = 0; i17 < length; i17++) {
                        Node nodeItem = childNodes.item(i17);
                        if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("ProductID")) {
                            emojiGroupInfo.field_productID = nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("RecType")) {
                            emojiGroupInfo.field_recommandType = Integer.valueOf(nodeItem.getTextContent()).intValue();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("RecWord")) {
                            emojiGroupInfo.field_recommandWord = nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("Name")) {
                            emojiGroupInfo.field_packName = nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("Panel")) {
                            emojiGroupInfo.field_packGrayIconUrl = nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("Icon")) {
                            emojiGroupInfo.field_BigIconUrl = nodeItem.getTextContent();
                        } else if (nodeItem != null && nodeItem.getNodeName() != null && nodeItem.getNodeName().equals("ButtonType")) {
                            emojiGroupInfo.field_buttonType = Integer.valueOf(nodeItem.getTextContent()).intValue();
                        }
                    }
                    if (!x8.K0(emojiGroupInfo.field_productID)) {
                        emojiGroupInfo.field_recommand = 1;
                        emojiGroupInfo.field_lastUseTime = System.currentTimeMillis();
                        emojiGroupInfo.field_sort = 0;
                        g0.INSTANCE.c(12068, 1, emojiGroupInfo.field_productID, Integer.valueOf(emojiGroupInfo.field_recommandType));
                        arrayList.add(emojiGroupInfo);
                    }
                }
                return arrayList;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmojiRecommendXMLParser", "[parser] parseXML exception:%s", e16.toString());
        }
        return null;
    }
}
