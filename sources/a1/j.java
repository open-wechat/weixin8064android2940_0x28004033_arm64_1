package a1;

import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final k1.i f231a = new k1.i(new i[16], 0);

    public final int a() {
        k1.i iVar = this.f231a;
        if (iVar.i()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        Object[] objArr = iVar.f285540d;
        int i16 = 0;
        int i17 = ((i) objArr[0]).f213b;
        int i18 = iVar.f285542f;
        if (i18 > 0) {
            do {
                int i19 = ((i) objArr[i16]).f213b;
                if (i19 > i17) {
                    i17 = i19;
                }
                i16++;
            } while (i16 < i18);
        }
        return i17;
    }

    public final int b() {
        k1.i iVar = this.f231a;
        if (iVar.i()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        Object[] objArr = iVar.f285540d;
        int i16 = ((i) objArr[0]).f212a;
        int i17 = iVar.f285542f;
        if (i17 > 0) {
            int i18 = 0;
            do {
                int i19 = ((i) objArr[i18]).f212a;
                if (i19 < i16) {
                    i16 = i19;
                }
                i18++;
            } while (i18 < i17);
        }
        if (i16 >= 0) {
            return i16;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
