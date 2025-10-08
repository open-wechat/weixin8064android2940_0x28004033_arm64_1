package ax0;

import android.graphics.Color;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import org.w3c.dom.DOMException;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import ph5.c1;
import wk5.h0;
import wk5.n0;
import yw0.m;
import yw0.p;

/* loaded from: classes7.dex */
public final class f implements p, m {

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f10213d;

    /* renamed from: f, reason: collision with root package name */
    public int f10215f;

    /* renamed from: g, reason: collision with root package name */
    public int f10216g;

    /* renamed from: h, reason: collision with root package name */
    public int f10217h;

    /* renamed from: i, reason: collision with root package name */
    public int f10218i;

    /* renamed from: n, reason: collision with root package name */
    public u65.d f10220n;

    /* renamed from: o, reason: collision with root package name */
    public u65.d f10221o;

    /* renamed from: p, reason: collision with root package name */
    public u65.b f10222p;

    /* renamed from: q, reason: collision with root package name */
    public Map f10223q;

    /* renamed from: r, reason: collision with root package name */
    public View.OnClickListener f10224r;

    /* renamed from: e, reason: collision with root package name */
    public final int f10214e = a3.a(R.color.FG_0);

    /* renamed from: m, reason: collision with root package name */
    public final int f10219m = 17;

    @Override // yw0.m
    public void a(Node node) throws DOMException {
        int color;
        int color2;
        int color3;
        int color4;
        u65.d dVar;
        boolean z16;
        u65.d dVar2;
        Node namedItem;
        String nodeValue;
        Integer numG;
        Integer numG2;
        Integer numG3;
        Integer numG4;
        Node namedItem2;
        String nodeValue2;
        Integer numG5;
        Integer numG6;
        Integer numG7;
        Integer numG8;
        Node namedItem3;
        String nodeValue3;
        Node namedItem4;
        String nodeValue4;
        Node namedItem5;
        String nodeValue5;
        Node namedItem6;
        String nodeValue6;
        Node namedItem7;
        String nodeValue7;
        Node namedItem8;
        if (node instanceof Element) {
            Element element = (Element) node;
            if (o.b(element.getNodeName(), "Button")) {
                element.setAttribute("shape", "stadium");
                element.setAttribute("background", "#FFFFFFFF");
                element.setAttribute("backgroundDark", "#FF2C2C2C");
                element.setAttribute("backgroundPressed", "#1A000000");
                element.setAttribute("backgroundPressedDark", "#0DFFFFFF");
                element.setAttribute("padding", "12, 6, 12, 6");
                element.setAttribute("margin", "0, 0, 8, 0");
                NamedNodeMap attributes = element.getAttributes();
                this.f10213d = (attributes == null || (namedItem8 = attributes.getNamedItem(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) == null) ? null : namedItem8.getNodeValue();
                NamedNodeMap attributes2 = element.getAttributes();
                if (attributes2 == null || (namedItem7 = attributes2.getNamedItem("background")) == null || (nodeValue7 = namedItem7.getNodeValue()) == null) {
                    color = 0;
                } else {
                    try {
                        color = Color.parseColor(nodeValue7);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.DslButtonViewModel", e16, "parseDsl, background", new Object[0]);
                    }
                }
                this.f10215f = color;
                NamedNodeMap attributes3 = element.getAttributes();
                if (attributes3 == null || (namedItem6 = attributes3.getNamedItem("backgroundDark")) == null || (nodeValue6 = namedItem6.getNodeValue()) == null) {
                    color2 = 0;
                } else {
                    try {
                        color2 = Color.parseColor(nodeValue6);
                    } catch (Exception e17) {
                        m2.n("MicroMsg.DslButtonViewModel", e17, "parseDsl, backgroundDark", new Object[0]);
                    }
                }
                this.f10216g = color2;
                NamedNodeMap attributes4 = element.getAttributes();
                if (attributes4 == null || (namedItem5 = attributes4.getNamedItem("backgroundPressed")) == null || (nodeValue5 = namedItem5.getNodeValue()) == null) {
                    color3 = 0;
                } else {
                    try {
                        color3 = Color.parseColor(nodeValue5);
                    } catch (Exception e18) {
                        m2.n("MicroMsg.DslButtonViewModel", e18, "parseDsl, backgroundPressed", new Object[0]);
                    }
                }
                this.f10217h = color3;
                NamedNodeMap attributes5 = element.getAttributes();
                if (attributes5 == null || (namedItem4 = attributes5.getNamedItem("backgroundPressedDark")) == null || (nodeValue4 = namedItem4.getNodeValue()) == null) {
                    color4 = 0;
                } else {
                    try {
                        color4 = Color.parseColor(nodeValue4);
                    } catch (Exception e19) {
                        m2.n("MicroMsg.DslButtonViewModel", e19, "parseDsl, backgroundPressedDark", new Object[0]);
                    }
                }
                this.f10218i = color4;
                NamedNodeMap attributes6 = element.getAttributes();
                this.f10222p = (attributes6 == null || (namedItem3 = attributes6.getNamedItem("shape")) == null || (nodeValue3 = namedItem3.getNodeValue()) == null || !o.b(nodeValue3, "stadium")) ? null : new u65.b(new u65.a(), new u65.a(), new u65.a(), new u65.a());
                NamedNodeMap attributes7 = element.getAttributes();
                if (attributes7 == null || (namedItem2 = attributes7.getNamedItem("padding")) == null || (nodeValue2 = namedItem2.getNodeValue()) == null) {
                    dVar = null;
                } else {
                    Pattern patternCompile = Pattern.compile("[() ]");
                    o.f(patternCompile, "compile(...)");
                    String strReplaceAll = patternCompile.matcher(nodeValue2).replaceAll("");
                    o.f(strReplaceAll, "replaceAll(...)");
                    List listB0 = n0.b0(strReplaceAll, new String[]{","}, false, 0, 6, null);
                    String str = (String) ph5.n0.Y(listB0, 0);
                    int iIntValue = (str == null || (numG8 = h0.g(str)) == null) ? 0 : numG8.intValue();
                    String str2 = (String) ph5.n0.Y(listB0, 1);
                    int iIntValue2 = (str2 == null || (numG7 = h0.g(str2)) == null) ? 0 : numG7.intValue();
                    String str3 = (String) ph5.n0.Y(listB0, 2);
                    int iIntValue3 = (str3 == null || (numG6 = h0.g(str3)) == null) ? 0 : numG6.intValue();
                    String str4 = (String) ph5.n0.Y(listB0, 3);
                    dVar = new u65.d(iIntValue, iIntValue2, iIntValue3, (str4 == null || (numG5 = h0.g(str4)) == null) ? 0 : numG5.intValue());
                }
                this.f10220n = dVar;
                NamedNodeMap attributes8 = element.getAttributes();
                if (attributes8 == null || (namedItem = attributes8.getNamedItem("margin")) == null || (nodeValue = namedItem.getNodeValue()) == null) {
                    z16 = true;
                    dVar2 = null;
                } else {
                    Pattern patternCompile2 = Pattern.compile("[() ]");
                    o.f(patternCompile2, "compile(...)");
                    String strReplaceAll2 = patternCompile2.matcher(nodeValue).replaceAll("");
                    o.f(strReplaceAll2, "replaceAll(...)");
                    List listB02 = n0.b0(strReplaceAll2, new String[]{","}, false, 0, 6, null);
                    String str5 = (String) ph5.n0.Y(listB02, 0);
                    int iIntValue4 = (str5 == null || (numG4 = h0.g(str5)) == null) ? 0 : numG4.intValue();
                    z16 = true;
                    String str6 = (String) ph5.n0.Y(listB02, 1);
                    int iIntValue5 = (str6 == null || (numG3 = h0.g(str6)) == null) ? 0 : numG3.intValue();
                    String str7 = (String) ph5.n0.Y(listB02, 2);
                    int iIntValue6 = (str7 == null || (numG2 = h0.g(str7)) == null) ? 0 : numG2.intValue();
                    String str8 = (String) ph5.n0.Y(listB02, 3);
                    dVar2 = new u65.d(iIntValue4, iIntValue5, iIntValue6, (str8 == null || (numG = h0.g(str8)) == null) ? 0 : numG.intValue());
                }
                this.f10221o = dVar2;
                Map map = this.f10223q;
                if (map == null) {
                    map = new HashMap();
                } else if (!m0.h(map)) {
                    map = c1.r(map);
                }
                this.f10223q = map;
                NodeList childNodes = element.getChildNodes();
                if (childNodes == null) {
                    return;
                }
                int length = childNodes.getLength();
                for (int i16 = 0; i16 < length; i16++) {
                    Node nodeItem = childNodes.item(i16);
                    if (nodeItem != null) {
                        String nodeName = nodeItem.getNodeName();
                        if ((nodeName == null || n0.K(nodeName)) ? z16 : false) {
                            m2.s("MicroMsg.DslButtonViewModel", "parseDsl, attr node invalid: " + nodeItem.getNodeName(), null);
                        } else if (o.b(nodeItem.getNodeName(), "JumpUrl")) {
                            String textContent = nodeItem.getTextContent();
                            o.f(textContent, "getTextContent(...)");
                            map.put("DeepLink", textContent);
                        }
                    }
                }
            }
        }
    }

    public Object clone() {
        return super.clone();
    }

    public String toString() {
        return "DslButtonViewModel{title: " + ((Object) this.f10213d) + ", titleSizeSP: 14.0, titleColor: " + this.f10214e + ", backgroundColor: " + this.f10215f + ", gravity: " + this.f10219m + ", padding: " + this.f10220n + ", margin: " + this.f10221o + ", cornerRadius: " + this.f10222p + ", extParams: " + this.f10223q + '}';
    }
}
