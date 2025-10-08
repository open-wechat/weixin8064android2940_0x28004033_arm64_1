package vl4;

import android.text.Spannable;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class c extends p<Boolean, d> {

    /* renamed from: a */
    public final r f384367a = new r();

    @Override // vl4.v
    public int b() {
        return 1;
    }

    @Override // vl4.p
    public void f(WXRTEditText wXRTEditText, tl4.t tVar, Object obj) {
        Boolean bool = (Boolean) obj;
        Spannable text = wXRTEditText.getText();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        r rVar = this.f384367a;
        rVar.f384390a.clear();
        ArrayList<o> paragraphs = wXRTEditText.getParagraphs();
        int size = paragraphs.size();
        int i16 = 0;
        while (i16 < size) {
            o oVar = paragraphs.get(i16);
            ArrayList arrayListD = d(text, oVar, u.SPAN_FLAGS);
            rVar.b(arrayListD, oVar);
            boolean zBooleanValue = !arrayListD.isEmpty();
            if (oVar.d(tVar)) {
                zBooleanValue = bool.booleanValue();
            }
            if (i16 > 0 && oVar.c() == 1 && paragraphs.get(i16 + (-1)).c() == 1 && !bool.booleanValue()) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                rVar.f384390a.add(new q(new d(tl4.b.b(), oVar.a(), oVar.f384385f, oVar.f384386g), oVar, false));
                w.f384411e.g(text, oVar, rVar);
                w.f384409c.g(text, oVar, rVar);
            }
            i16++;
        }
        rVar.a(text);
    }
}
