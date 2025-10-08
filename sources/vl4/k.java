package vl4;

import android.text.Editable;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class k extends p<Boolean, l> {

    /* renamed from: a, reason: collision with root package name */
    public final r f384371a = new r();

    @Override // vl4.v
    public int b() {
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [vl4.r] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v7, types: [vl4.m, vl4.p] */
    /* JADX WARN: Type inference failed for: r7v8, types: [vl4.c, vl4.p] */
    @Override // vl4.p
    public void f(WXRTEditText wXRTEditText, tl4.t tVar, Object obj) {
        boolean z16;
        k kVar = this;
        Boolean bool = (Boolean) obj;
        Editable text = wXRTEditText.getText();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        ?? r36 = kVar.f384371a;
        r36.f384390a.clear();
        ArrayList<o> paragraphs = wXRTEditText.getParagraphs();
        int size = paragraphs.size();
        ?? r76 = 0;
        int i16 = 0;
        l lVar = null;
        while (i16 < size) {
            o oVar = paragraphs.get(i16);
            ?? D = kVar.d(text, oVar, u.SPAN_FLAGS);
            r36.b(D, oVar);
            l lVar2 = (D.isEmpty() || !(D.get(r76) instanceof l)) ? null : (l) D.get(r76);
            boolean z17 = (lVar2 == null || !lVar2.f384377i) ? r76 : true;
            boolean z18 = (lVar != null && lVar == lVar2 && z17) ? r76 : z17;
            boolean z19 = !D.isEmpty();
            boolean zBooleanValue = (i16 <= 0 || oVar.c() != 1 || paragraphs.get(i16 + (-1)).c() != 1 || bool.booleanValue()) ? r76 : true ? r76 : oVar.d(tVar) ? bool.booleanValue() : z19;
            if (zBooleanValue) {
                z16 = false;
                r36.f384390a.add(new q(new l(z18, tl4.b.b(), oVar.a(), oVar.f384385f, oVar.f384386g), oVar, false));
                w.f384411e.g(text, oVar, r36);
                w.f384410d.g(text, oVar, r36);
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
            lVar = lVar2;
            kVar = this;
        }
        r36.a(text);
    }
}
