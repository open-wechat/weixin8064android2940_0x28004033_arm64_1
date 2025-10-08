package kj1;

import java.util.Comparator;

/* loaded from: classes7.dex */
public class r implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        u uVar = (u) obj;
        u uVar2 = (u) obj2;
        short s16 = uVar.f290530a;
        short s17 = uVar2.f290530a;
        if (s16 < s17) {
            return -1;
        }
        if (s16 > s17) {
            return 1;
        }
        return uVar.f290531b - uVar2.f290531b;
    }
}
