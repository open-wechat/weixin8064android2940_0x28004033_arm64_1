package hs2;

import es2.n;
import fs2.w;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class a implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final a f264698d = new a();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iB;
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        int i16 = wVar2.f233156p;
        int i17 = wVar.f233156p;
        int i18 = i16 - i17;
        if (i18 != 0) {
            return i18;
        }
        if (i16 >= 50 && i17 >= 50 && (iB = n.b(es2.d.f223669p, wVar.f233143c, wVar2.f233143c)) != 0) {
            return iB;
        }
        int i19 = wVar2.f233161u - wVar.f233161u;
        if (i19 != 0) {
            return i19;
        }
        long j16 = wVar2.f233146f;
        long j17 = wVar.f233146f;
        if (j16 > j17) {
            return 1;
        }
        return j16 < j17 ? -1 : 0;
    }
}
