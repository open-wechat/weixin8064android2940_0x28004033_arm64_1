package hs2;

import fs2.w;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class d implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final d f264701d = new d();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16;
        int i17;
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        long j16 = wVar.f233146f;
        long j17 = wVar2.f233146f;
        if (j16 > j17) {
            return -1;
        }
        if (j16 >= j17 && (i16 = wVar.f233143c) >= (i17 = wVar2.f233143c)) {
            return i16 > i17 ? -1 : 0;
        }
        return 1;
    }
}
