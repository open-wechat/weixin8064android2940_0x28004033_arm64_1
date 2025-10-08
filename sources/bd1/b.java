package bd1;

import android.text.Editable;
import android.text.Html;
import com.tencent.mm.plugin.appbrand.utils.html.CustomURLSpan;
import org.xml.sax.XMLReader;

/* loaded from: classes12.dex */
public class b implements Html.TagHandler {

    /* renamed from: a, reason: collision with root package name */
    public final c f14458a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14459b;

    public b(c cVar, boolean z16) {
        this.f14458a = cVar;
        this.f14459b = z16;
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean z16, String str, Editable editable, XMLReader xMLReader) {
        if ("a".equalsIgnoreCase(str)) {
            boolean z17 = this.f14459b;
            c cVar = this.f14458a;
            if (z16) {
                int length = editable.length();
                editable.setSpan(new CustomURLSpan("", cVar, z17), length, length, 17);
                return;
            }
            int length2 = editable.length();
            Object[] spans = editable.getSpans(0, editable.length(), CustomURLSpan.class);
            Object obj = null;
            if (spans.length != 0) {
                int length3 = spans.length;
                while (true) {
                    if (length3 <= 0) {
                        break;
                    }
                    length3--;
                    if (editable.getSpanFlags(spans[length3]) == 17) {
                        obj = spans[length3];
                        break;
                    }
                }
            }
            CustomURLSpan customURLSpan = (CustomURLSpan) obj;
            int spanStart = editable.getSpanStart(customURLSpan);
            String string = editable.subSequence(spanStart, length2).toString();
            editable.removeSpan(customURLSpan);
            if (spanStart != length2) {
                editable.setSpan(new CustomURLSpan(string, cVar, z17), spanStart, length2, 33);
            }
        }
    }
}
