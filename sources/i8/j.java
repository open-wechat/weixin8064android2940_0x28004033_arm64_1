package i8;

import j9.p;

/* loaded from: classes15.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final p f268210a = new p(8);

    /* renamed from: b, reason: collision with root package name */
    public int f268211b;

    public final long a(g8.f fVar) {
        p pVar = this.f268210a;
        int i16 = 0;
        ((g8.b) fVar).b(pVar.f278621a, 0, 1, false);
        int i17 = pVar.f278621a[0] & 255;
        if (i17 == 0) {
            return Long.MIN_VALUE;
        }
        int i18 = 128;
        int i19 = 0;
        while ((i17 & i18) == 0) {
            i18 >>= 1;
            i19++;
        }
        int i26 = i17 & (~i18);
        ((g8.b) fVar).b(pVar.f278621a, 1, i19, false);
        while (i16 < i19) {
            i16++;
            i26 = (pVar.f278621a[i16] & 255) + (i26 << 8);
        }
        this.f268211b += i19 + 1;
        return i26;
    }
}
