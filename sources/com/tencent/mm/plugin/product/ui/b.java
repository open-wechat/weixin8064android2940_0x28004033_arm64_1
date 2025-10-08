package com.tencent.mm.plugin.product.ui;

import android.text.Editable;
import android.text.Html;
import android.text.style.StrikethroughSpan;
import org.xml.sax.XMLReader;

/* loaded from: classes12.dex */
public class b implements Html.TagHandler {
    public b(HtmlTextView htmlTextView) {
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean z16, String str, Editable editable, XMLReader xMLReader) {
        Object obj;
        if (str.equalsIgnoreCase("strike") || str.equals("s")) {
            int length = editable.length();
            if (z16) {
                editable.setSpan(new StrikethroughSpan(), length, length, 17);
                return;
            }
            Object[] spans = editable.getSpans(0, editable.length(), StrikethroughSpan.class);
            if (spans.length == 0) {
                obj = null;
            } else {
                int length2 = spans.length;
                while (length2 > 0) {
                    length2--;
                    if (editable.getSpanFlags(spans[length2]) == 17) {
                        obj = spans[length2];
                        break;
                    }
                }
                obj = null;
            }
            int spanStart = editable.getSpanStart(obj);
            editable.removeSpan(obj);
            if (spanStart != length) {
                editable.setSpan(new StrikethroughSpan(), spanStart, length, 33);
            }
        }
    }
}
