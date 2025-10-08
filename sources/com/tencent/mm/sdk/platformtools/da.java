package com.tencent.mm.sdk.platformtools;

import java.io.StringWriter;
import java.util.Map;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

/* loaded from: classes9.dex */
public abstract class da {

    /* renamed from: a, reason: collision with root package name */
    public static final u2 f182036a = new u2(100);

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f182037b = new ThreadLocal();

    public static String a(String str) {
        return str == null ? "" : String.format("<![CDATA[%s]]>", str);
    }

    public static String b(Node node) throws TransformerException, IllegalArgumentException {
        StringWriter stringWriter = new StringWriter();
        try {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty("omit-xml-declaration", "yes");
            transformerNewTransformer.transform(new DOMSource(node), new StreamResult(stringWriter));
        } catch (TransformerException e16) {
            m2.e("MicroMsg.SDK.XmlParser", "nodeToString: %s", e16.getMessage());
        }
        return stringWriter.toString();
    }

    public static Map c(String str, String str2, String str3) {
        int iIndexOf;
        if (str == null) {
            iIndexOf = -1;
        } else {
            iIndexOf = str.indexOf("<" + str2);
        }
        if (iIndexOf < 0) {
            return null;
        }
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        String str4 = str + "_" + str2;
        u2 u2Var = f182036a;
        if (u2Var.k(str4)) {
            return (Map) u2Var.get(str4);
        }
        try {
            Map mapA = new ca(str, str2, str3).a();
            u2Var.put(str4, mapA);
            return mapA;
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.XmlParser", e16, "[ %s ]", str);
            return null;
        }
    }
}
