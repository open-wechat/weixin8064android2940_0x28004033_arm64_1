package nt1;

import android.text.SpannableString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f314602a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f314603b;

    public m(String origin, int i16) {
        kotlin.jvm.internal.o.g(origin, "origin");
        this.f314602a = origin;
        this.f314603b = new ArrayList();
        CharSequence charSequenceA = z05.d.a(a3.f181960a, origin);
        if (charSequenceA instanceof SpannableString) {
            int i17 = 0;
            y45.n[] nVarArr = (y45.n[]) ((SpannableString) charSequenceA).getSpans(0, charSequenceA.length(), y45.n.class);
            kotlin.jvm.internal.o.d(nVarArr);
            ph5.v.z(nVarArr, new j(charSequenceA));
            int length = nVarArr.length;
            int i18 = 0;
            while (i17 < length) {
                y45.n nVar = nVarArr[i17];
                SpannableString spannableString = (SpannableString) charSequenceA;
                int spanStart = spannableString.getSpanStart(nVar);
                int spanEnd = spannableString.getSpanEnd(nVar);
                if (i18 < spanStart) {
                    ArrayList arrayList = this.f314603b;
                    l lVar = l.f314600e;
                    String strSubstring = this.f314602a.substring(i18, spanStart);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    arrayList.add(new k(i18, spanStart, lVar, strSubstring));
                }
                ArrayList arrayList2 = this.f314603b;
                l lVar2 = l.f314599d;
                String strSubstring2 = this.f314602a.substring(spanStart, spanEnd);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                arrayList2.add(new k(spanStart, spanEnd, lVar2, strSubstring2));
                i17++;
                i18 = spanEnd;
            }
            if (i18 < this.f314602a.length()) {
                ArrayList arrayList3 = this.f314603b;
                int length2 = this.f314602a.length();
                l lVar3 = l.f314600e;
                String str = this.f314602a;
                String strSubstring3 = str.substring(i18, str.length());
                kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
                arrayList3.add(new k(i18, length2, lVar3, strSubstring3));
            }
        }
    }

    public final int a(o3 mode) {
        int iE;
        kotlin.jvm.internal.o.g(mode, "mode");
        int i16 = 0;
        for (k kVar : this.f314603b) {
            int iOrdinal = kVar.f314597c.ordinal();
            if (iOrdinal == 0) {
                iE = 2;
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                iE = q3.e(kVar.f314598d, mode);
            }
            i16 += iE;
        }
        return i16;
    }

    public final String b(int i16, o3 mode) {
        int iE;
        kotlin.jvm.internal.o.g(mode, "mode");
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f314603b.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            k kVar = (k) it.next();
            int iOrdinal = kVar.f314597c.ordinal();
            String str = kVar.f314598d;
            if (iOrdinal == 0) {
                iE = 2;
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                iE = q3.e(str, mode);
            }
            int i18 = iE + i17;
            if (i18 <= i16) {
                stringBuffer.append(str);
            } else if (i18 > i16) {
                if (kVar.f314597c == l.f314600e && i17 < i16) {
                    stringBuffer.append(q3.h(str, i16 - i17));
                }
            }
            i17 = i18;
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
