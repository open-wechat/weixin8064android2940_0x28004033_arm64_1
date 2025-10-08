package vl4;

import android.text.Spannable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f384390a = new ArrayList();

    public void a(Spannable spannable) {
        Iterator it = this.f384390a.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            g gVar = qVar.f384387a;
            o oVar = qVar.f384388b;
            int i16 = oVar.f365717d;
            int i17 = 34;
            if (qVar.f384389c) {
                int spanStart = spannable.getSpanStart(gVar);
                if (spanStart > -1 && spanStart < i16) {
                    spannable.setSpan(gVar.a(), spanStart, i16, 34);
                }
                spannable.removeSpan(gVar);
            } else {
                int length = oVar.f365718e;
                if (!oVar.f384386g || !oVar.a()) {
                    boolean z16 = oVar.f384386g;
                    if (z16 && oVar.f384385f) {
                        i17 = 18;
                    } else if (!z16) {
                        i17 = 33;
                    }
                }
                if (length > spannable.length()) {
                    length = spannable.length();
                }
                spannable.setSpan(gVar, i16, length, i17);
            }
        }
    }

    public void b(ArrayList arrayList, o oVar) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof g) {
                this.f384390a.add(new q(next, oVar, true));
            }
        }
    }
}
