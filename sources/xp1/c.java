package xp1;

import android.text.Spannable;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class c extends m<Boolean, d> {

    /* renamed from: a */
    public final o f425793a = new o();

    @Override // xp1.u
    public int b() {
        return 1;
    }

    @Override // xp1.m
    public void f(WXRTEditText wXRTEditText, vp1.p pVar, Object obj) {
        Boolean bool = (Boolean) obj;
        Spannable text = wXRTEditText.getText();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        o oVar = this.f425793a;
        oVar.f425809a.clear();
        ArrayList<l> paragraphs = wXRTEditText.getParagraphs();
        int size = paragraphs.size();
        int i16 = 0;
        while (i16 < size) {
            l lVar = paragraphs.get(i16);
            ArrayList arrayListD = d(text, lVar, r.SPAN_FLAGS);
            oVar.b(arrayListD, lVar);
            boolean zBooleanValue = !arrayListD.isEmpty();
            if (lVar.c(pVar)) {
                zBooleanValue = bool.booleanValue();
            }
            if (i16 > 0 && lVar.b() == 1 && paragraphs.get(i16 + (-1)).b() == 1 && !bool.booleanValue()) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                oVar.f425809a.add(new n(new d(vp1.q.b(), lVar.a(), lVar.f425804f, lVar.f425805g), lVar, false));
                v.f425837d.g(text, lVar, oVar);
                v.f425835b.g(text, lVar, oVar);
            }
            i16++;
        }
        oVar.a(text);
    }
}
