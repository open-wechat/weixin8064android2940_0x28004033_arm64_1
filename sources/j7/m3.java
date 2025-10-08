package j7;

import org.xml.sax.Attributes;
import org.xml.sax.ext.DefaultHandler2;

/* loaded from: classes14.dex */
public class m3 extends DefaultHandler2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f277870a;

    public m3(r3 r3Var, h3 h3Var) {
        this.f277870a = r3Var;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i16, int i17) {
        this.f277870a.L(new String(cArr, i16, i17));
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() {
        this.f277870a.getClass();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws g3 {
        this.f277870a.c(str, str2, str3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) {
        p3 p3Var = new p3(str2);
        r3 r3Var = this.f277870a;
        r3Var.C(p3Var);
        r3Var.getClass();
        str.equals("xml-stylesheet");
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() {
        r3 r3Var = this.f277870a;
        r3Var.getClass();
        r3Var.f277957a = new t2();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws g3 {
        this.f277870a.J(str, str2, str3, attributes);
    }
}
