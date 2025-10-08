package dl4;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import gl.d4;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes9.dex */
public abstract class z {

    /* renamed from: a */
    public static DocumentBuilder f214918a;

    public static String a(HashMap map, String str) {
        StringBuilder sb6 = new StringBuilder();
        if (!map.containsKey(str)) {
            return sb6.toString();
        }
        sb6.append((String) map.get(str));
        sb6.append(";");
        int i16 = 1;
        while (true) {
            String str2 = str + "_" + i16;
            if (!map.containsKey(str2)) {
                return sb6.toString();
            }
            sb6.append((String) map.get(str2));
            sb6.append(";");
            i16++;
        }
    }

    public static String b(String str, String str2) {
        return (str + "_" + str2).toLowerCase();
    }

    public static void c(Element element, jl4.a aVar) {
        Node namedItem;
        long jCurrentTimeMillis;
        NamedNodeMap attributes = element.getAttributes();
        if (attributes == null || (namedItem = attributes.getNamedItem(d4.COL_ID)) == null) {
            return;
        }
        aVar.field_expId = namedItem.getNodeValue();
        NodeList elementsByTagName = element.getElementsByTagName("sequence");
        if (elementsByTagName.getLength() == 0) {
            return;
        }
        long jU = x8.U(elementsByTagName.item(0).getTextContent(), 0L);
        NodeList elementsByTagName2 = element.getElementsByTagName("starttime");
        if (elementsByTagName2.getLength() > 0) {
            jCurrentTimeMillis = x8.U(elementsByTagName2.item(0).getTextContent(), 0L);
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            }
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        }
        try {
            aVar.field_idkey = x8.O(element.getElementsByTagName("monitor").item(0).getChildNodes().item(0).getChildNodes().item(0).getTextContent(), -1);
            aVar.field_idkeyValue = x8.O(element.getElementsByTagName("monitor").item(0).getChildNodes().item(0).getChildNodes().item(1).getTextContent(), -1);
        } catch (Exception e16) {
            m2.e("MicroMsg.Welabparser", c4.c(e16), null);
        }
        NodeList elementsByTagName3 = element.getElementsByTagName("endtime");
        int length = elementsByTagName3.getLength();
        long j16 = Database.DictDefaultMatchValue;
        if (length > 0) {
            long jU2 = x8.U(elementsByTagName3.item(0).getTextContent(), 0L);
            if (jU2 != 0) {
                j16 = jU2;
            }
        }
        HashMap map = new HashMap();
        NodeList elementsByTagName4 = element.getElementsByTagName("args");
        if (elementsByTagName4.getLength() > 0) {
            NodeList childNodes = elementsByTagName4.item(0).getChildNodes();
            for (int i16 = 0; i16 < childNodes.getLength(); i16++) {
                Node nodeItem = childNodes.item(i16);
                if (nodeItem.getNodeType() == 1 && nodeItem.getNodeName().equals("arg")) {
                    Element element2 = (Element) nodeItem;
                    NodeList elementsByTagName5 = element2.getElementsByTagName("key");
                    NodeList elementsByTagName6 = element2.getElementsByTagName("value");
                    if (elementsByTagName5.getLength() != 0 && elementsByTagName6.getLength() != 0) {
                        map.put(elementsByTagName5.item(0).getTextContent(), elementsByTagName6.item(0).getTextContent());
                    }
                }
            }
        }
        aVar.field_sequence = jU;
        aVar.field_starttime = jCurrentTimeMillis;
        aVar.field_endtime = j16;
        aVar.field_AllVer = x8.D1((String) map.get("AllVer"), 0);
        aVar.field_BizType = x8.D1((String) map.get("BizType"), 0);
        aVar.field_Desc_cn = (String) map.get("Desc_cn");
        aVar.field_Desc_en = (String) map.get("Desc_en");
        aVar.field_Desc_hk = (String) map.get("Desc_hk");
        aVar.field_Desc_tw = (String) map.get("Desc_tw");
        aVar.field_DetailURL = (String) map.get("DetailURL");
        aVar.field_Introduce_cn = (String) map.get("Introduce_cn");
        aVar.field_Introduce_en = (String) map.get("Introduce_en");
        aVar.field_Introduce_hk = (String) map.get("Introduce_hk");
        aVar.field_Introduce_tw = (String) map.get("Introduce_tw");
        aVar.field_Pos = x8.D1((String) map.get("Pos"), 0);
        aVar.field_Type = x8.D1((String) map.get("Type"), 0);
        aVar.field_Switch = x8.D1((String) map.get("Switch"), 0);
        aVar.field_WeAppPath = (String) map.get("WeAppPath");
        aVar.field_WeAppUser = (String) map.get("WeAppUser");
        aVar.field_LabsAppId = (String) map.get("LabsAppId");
        aVar.field_TitleKey_android = (String) map.get("TitleKey_android");
        aVar.field_Title_cn = (String) map.get("Title_cn");
        aVar.field_Title_en = (String) map.get("Title_en");
        aVar.field_Title_hk = (String) map.get("Title_hk");
        aVar.field_Title_tw = (String) map.get("Title_tw");
        aVar.field_ThumbUrl_cn = (String) map.get("ThumbUrl_cn");
        aVar.field_ThumbUrl_en = (String) map.get("ThumbUrl_en");
        aVar.field_ThumbUrl_hk = (String) map.get("ThumbUrl_hk");
        aVar.field_ThumbUrl_tw = (String) map.get("ThumbUrl_tw");
        aVar.field_ImgUrl_android_cn = a(map, "ImgUrl_android_cn");
        aVar.field_ImgUrl_android_tw = a(map, "ImgUrl_android_tw");
        aVar.field_ImgUrl_android_en = a(map, "ImgUrl_android_en");
        aVar.field_ImgUrl_android_hk = a(map, "ImgUrl_android_hk");
        if (TextUtils.isEmpty(aVar.field_ImgUrl_android_cn)) {
            aVar.field_ImgUrl_android_cn = (String) map.get("ImgUrl_cn");
        }
        if (TextUtils.isEmpty(aVar.field_ImgUrl_android_en)) {
            aVar.field_ImgUrl_android_en = (String) map.get("ImgUrl_en");
        }
        if (TextUtils.isEmpty(aVar.field_ImgUrl_android_hk)) {
            aVar.field_ImgUrl_android_hk = (String) map.get("ImgUrl_hk");
        }
        if (TextUtils.isEmpty(aVar.field_ImgUrl_android_tw)) {
            aVar.field_ImgUrl_android_tw = (String) map.get("ImgUrl_tw");
        }
        aVar.field_RedPoint = x8.D1((String) map.get("RedPoint"), 0);
        aVar.field_WeAppDebugMode = x8.D1((String) map.get("WeAppDebugMode"), 0);
        aVar.field_TitleKey_android = (String) map.get("TitleKey_android");
        aVar.field_Icon = (String) map.get("Icon");
    }
}
