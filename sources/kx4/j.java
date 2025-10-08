package kx4;

import java.util.Comparator;

/* loaded from: classes7.dex */
public final class j implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final j f294534d = new j();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iL;
        u35.a aVar = (u35.a) obj;
        u35.a aVar2 = (u35.a) obj2;
        int iH = aVar.h();
        int iH2 = aVar2.h();
        if (iH != iH2) {
            return -(iH - iH2);
        }
        try {
            iL = aVar.l(aVar2);
        } catch (Throwable unused) {
            iL = 0;
        }
        return -iL;
    }
}
