package xp1;

import android.text.Editable;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class s extends m<Boolean, t> {

    /* renamed from: a */
    public final o f425826a = new o();

    @Override // xp1.u
    public int b() {
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [xp1.o] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v7, types: [xp1.j, xp1.m] */
    /* JADX WARN: Type inference failed for: r7v8, types: [xp1.c, xp1.m] */
    @Override // xp1.m
    public void f(WXRTEditText wXRTEditText, vp1.p pVar, Object obj) {
        boolean z16;
        s sVar = this;
        Boolean bool = (Boolean) obj;
        Editable text = wXRTEditText.getText();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        ?? r36 = sVar.f425826a;
        r36.f425809a.clear();
        ArrayList<l> paragraphs = wXRTEditText.getParagraphs();
        int size = paragraphs.size();
        ?? r76 = 0;
        int i16 = 0;
        t tVar = null;
        while (i16 < size) {
            l lVar = paragraphs.get(i16);
            ?? D = sVar.d(text, lVar, r.SPAN_FLAGS);
            r36.b(D, lVar);
            t tVar2 = (D.isEmpty() || !(D.get(r76) instanceof t)) ? null : (t) D.get(r76);
            boolean z17 = (tVar2 == null || !tVar2.f425832i) ? r76 : true;
            boolean z18 = (tVar != null && tVar == tVar2 && z17) ? r76 : z17;
            boolean z19 = !D.isEmpty();
            boolean zBooleanValue = (i16 <= 0 || lVar.b() != 1 || paragraphs.get(i16 + (-1)).b() != 1 || bool.booleanValue()) ? r76 : true ? r76 : lVar.c(pVar) ? bool.booleanValue() : z19;
            if (zBooleanValue) {
                z16 = false;
                r36.f425809a.add(new n(new t(z18, vp1.q.b(), lVar.a(), lVar.f425804f, lVar.f425805g), lVar, false));
                v.f425837d.g(text, lVar, r36);
                v.f425836c.g(text, lVar, r36);
            } else {
                z16 = r76;
            }
            if (!zBooleanValue && z19) {
                Iterator it = D.iterator();
                while (it.hasNext()) {
                    text.removeSpan(it.next());
                }
            }
            i16++;
            r76 = z16;
            tVar = tVar2;
            sVar = this;
        }
        r36.a(text);
    }
}
