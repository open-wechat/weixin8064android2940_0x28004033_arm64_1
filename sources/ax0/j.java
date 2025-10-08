package ax0;

import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import org.w3c.dom.DOMException;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import wk5.h0;
import wk5.n0;
import yw0.m;
import yw0.p;

/* loaded from: classes7.dex */
public final class j implements p, m {

    /* renamed from: d, reason: collision with root package name */
    public int f10229d;

    /* renamed from: e, reason: collision with root package name */
    public u65.d f10230e;

    @Override // yw0.m
    public void a(Node node) throws DOMException {
        String nodeValue;
        Integer numG;
        Integer numG2;
        Integer numG3;
        Integer numG4;
        if (node instanceof Element) {
            Element element = (Element) node;
            if (o.b(element.getNodeName(), "LinearLayout")) {
                element.setAttribute("padding", "12, 8, 12, 8");
                Node namedItem = element.getAttributes().getNamedItem("orientation");
                u65.d dVar = null;
                String nodeValue2 = namedItem != null ? namedItem.getNodeValue() : null;
                int iIntValue = 0;
                this.f10229d = (!o.b(nodeValue2, "horizontal") && o.b(nodeValue2, "vertical")) ? 1 : 0;
                Node namedItem2 = element.getAttributes().getNamedItem("padding");
                if (namedItem2 != null && (nodeValue = namedItem2.getNodeValue()) != null) {
                    Pattern patternCompile = Pattern.compile("[() ]");
                    o.f(patternCompile, "compile(...)");
                    String strReplaceAll = patternCompile.matcher(nodeValue).replaceAll("");
                    o.f(strReplaceAll, "replaceAll(...)");
                    List listB0 = n0.b0(strReplaceAll, new String[]{","}, false, 0, 6, null);
                    String str = (String) ph5.n0.Y(listB0, 0);
                    int iIntValue2 = (str == null || (numG4 = h0.g(str)) == null) ? 0 : numG4.intValue();
                    String str2 = (String) ph5.n0.Y(listB0, 1);
                    int iIntValue3 = (str2 == null || (numG3 = h0.g(str2)) == null) ? 0 : numG3.intValue();
                    String str3 = (String) ph5.n0.Y(listB0, 2);
                    int iIntValue4 = (str3 == null || (numG2 = h0.g(str3)) == null) ? 0 : numG2.intValue();
                    String str4 = (String) ph5.n0.Y(listB0, 3);
                    if (str4 != null && (numG = h0.g(str4)) != null) {
                        iIntValue = numG.intValue();
                    }
                    dVar = new u65.d(iIntValue2, iIntValue3, iIntValue4, iIntValue);
                }
                this.f10230e = dVar;
            }
        }
    }

    public Object clone() {
        return super.clone();
    }

    public String toString() {
        return "DslLinearLayoutViewModel {orientation: " + this.f10229d + ", gravity: 17, padding: " + this.f10230e;
    }
}
