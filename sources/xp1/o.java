package xp1;

import android.text.Spannable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f425809a = new ArrayList();

    public void a(Spannable spannable) {
        Iterator it = this.f425809a.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            g gVar = nVar.f425806a;
            l lVar = nVar.f425807b;
            int i16 = lVar.f385345d;
            int i17 = 34;
            if (nVar.f425808c) {
                int spanStart = spannable.getSpanStart(gVar);
                if (spanStart > -1 && spanStart < i16) {
                    spannable.setSpan(gVar.a(), spanStart, i16, 34);
                }
                spannable.removeSpan(gVar);
            } else {
                int length = lVar.f385346e;
                if (!lVar.f425805g || !lVar.a()) {
                    boolean z16 = lVar.f425805g;
                    if (z16 && lVar.f425804f) {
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

    public void b(ArrayList arrayList, l lVar) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof g) {
                this.f425809a.add(new n(next, lVar, true));
            }
        }
    }
}
