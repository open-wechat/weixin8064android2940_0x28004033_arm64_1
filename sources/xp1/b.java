package xp1;

import android.text.Editable;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.component.editor.model.nativenote.spans.BoldSpan;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class b extends e<Boolean, BoldSpan> {
    @Override // xp1.u
    public void a(WXRTEditText wXRTEditText, Object obj) {
        Boolean bool = (Boolean) obj;
        vp1.p pVar = new vp1.p(wXRTEditText);
        int i16 = pVar.a() ? 18 : 34;
        Editable text = wXRTEditText.getText();
        Iterator it = d(text, pVar, r.SPAN_FLAGS).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            BoldSpan boldSpan = (BoldSpan) next;
            boldSpan.getClass();
            boolean zEquals = Boolean.TRUE.equals(bool);
            int spanStart = text.getSpanStart(next);
            int i17 = pVar.f385345d;
            if (spanStart < i17) {
                if (zEquals) {
                    pVar.f385345d = Math.max(0, i17 - (i17 - spanStart));
                    pVar.f385346e += 0;
                    i16 = 34;
                } else {
                    boldSpan.getClass();
                    text.setSpan(new BoldSpan(), spanStart, pVar.f385345d, 33);
                }
            }
            int spanEnd = text.getSpanEnd(next);
            int i18 = pVar.f385346e;
            if (spanEnd > i18) {
                if (zEquals) {
                    pVar.f385345d = Math.max(0, pVar.f385345d - 0);
                    pVar.f385346e += spanEnd - i18;
                } else {
                    boldSpan.getClass();
                    text.setSpan(new BoldSpan(), pVar.f385346e, spanEnd, 34);
                }
            }
            text.removeSpan(next);
        }
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        text.setSpan(new BoldSpan(), pVar.f385345d, pVar.f385346e, i16);
    }

    @Override // xp1.u
    public int b() {
        return 0;
    }
}
