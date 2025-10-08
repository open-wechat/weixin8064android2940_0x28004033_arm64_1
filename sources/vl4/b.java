package vl4;

import android.text.Editable;
import android.text.style.StyleSpan;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.wenote.model.nativenote.spans.BoldSpan;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class b extends e<Boolean, BoldSpan> {
    @Override // vl4.v
    public void a(WXRTEditText wXRTEditText, Object obj) {
        Boolean bool = (Boolean) obj;
        tl4.t tVar = new tl4.t(wXRTEditText);
        int i16 = tVar.a() ? 18 : 34;
        Editable text = wXRTEditText.getText();
        Iterator it = d(text, tVar, u.SPAN_FLAGS).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            BoldSpan boldSpan = (BoldSpan) next;
            boldSpan.getClass();
            boolean zEquals = Boolean.TRUE.equals(bool);
            int spanStart = text.getSpanStart(next);
            int i17 = tVar.f365717d;
            if (spanStart < i17) {
                if (zEquals) {
                    tVar.b(i17 - spanStart, 0);
                    i16 = 34;
                } else {
                    boldSpan.getClass();
                    text.setSpan(new BoldSpan(), spanStart, tVar.f365717d, 33);
                }
            }
            int spanEnd = text.getSpanEnd(next);
            int i18 = tVar.f365718e;
            if (spanEnd > i18) {
                if (zEquals) {
                    tVar.b(0, spanEnd - i18);
                } else {
                    boldSpan.getClass();
                    text.setSpan(new BoldSpan(), tVar.f365718e, spanEnd, 34);
                }
            }
            text.removeSpan(next);
        }
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        text.setSpan(new BoldSpan(), tVar.f365717d, tVar.f365718e, i16);
    }

    @Override // vl4.v
    public int b() {
        return 0;
    }

    @Override // vl4.e
    public boolean f(Object obj) {
        if (obj instanceof BoldSpan) {
            return true;
        }
        return (obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1;
    }
}
