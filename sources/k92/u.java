package k92;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import j7.r3;
import j7.t2;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* loaded from: classes9.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f287826a = new u();

    static {
        new com.tencent.mm.loader.cache.memory.b();
        ij0.h hVar = ij0.i.f270484o;
        new ij0.f().a();
        new rj0.f(10);
    }

    public final Bitmap a(String filePath, String str, int i16, int i17, float f16) throws TransformerException, SAXException, IOException {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new File(filePath));
            kotlin.jvm.internal.o.f(document, "parse(...)");
            if (str != null && !kotlin.jvm.internal.o.b(str, "")) {
                b(document, str);
            }
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            StringWriter stringWriter = new StringWriter();
            transformerNewTransformer.transform(new DOMSource(document), new StreamResult(stringWriter));
            String string = stringWriter.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            if (string.length() > 0) {
                t2 t2VarG = new r3().g(new ByteArrayInputStream(string.getBytes()), true);
                if (f16 > 96.0f) {
                    t2VarG.f277980b = f16;
                }
                int iCeil = (i16 <= 0 || i17 <= 0) ? (int) Math.ceil(t2VarG.c()) : i16;
                if (i16 <= 0 || i17 <= 0) {
                    i17 = (int) Math.ceil(t2VarG.b());
                }
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(Integer.valueOf(iCeil));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/loader/FinderLiveSVGLoader", "loadSvgFileIntoBitmap", "(Ljava/lang/String;Ljava/lang/String;IIF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/loader/FinderLiveSVGLoader", "loadSvgFileIntoBitmap", "(Ljava/lang/String;Ljava/lang/String;IIF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                t2VarG.f(canvas);
                return bitmapCreateBitmap;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void b(Node node, String str) throws DOMException {
        if (node.getNodeType() == 1) {
            NamedNodeMap attributes = ((Element) node).getAttributes();
            int length = attributes.getLength();
            for (int i16 = 0; i16 < length; i16++) {
                Node nodeItem = attributes.item(i16);
                Attr attr = nodeItem instanceof Attr ? (Attr) nodeItem : null;
                if (attr != null && ((kotlin.jvm.internal.o.b(attr.getName(), "fill") || kotlin.jvm.internal.o.b(attr.getName(), "stoke")) && !kotlin.jvm.internal.o.b(attr.getValue(), LiteAppCenter.FRAMEWORK_TYPE_NONE))) {
                    String value = attr.getValue();
                    kotlin.jvm.internal.o.f(value, "getValue(...)");
                    if (value.length() > 0) {
                        attr.setValue(str);
                    }
                }
            }
        }
        NodeList childNodes = node.getChildNodes();
        int length2 = childNodes.getLength();
        for (int i17 = 0; i17 < length2; i17++) {
            Node nodeItem2 = childNodes.item(i17);
            kotlin.jvm.internal.o.f(nodeItem2, "item(...)");
            b(nodeItem2, str);
        }
    }
}
