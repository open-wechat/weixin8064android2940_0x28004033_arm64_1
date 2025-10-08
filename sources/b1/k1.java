package b1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final q f10723a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10724b;

    /* renamed from: c, reason: collision with root package name */
    public int f10725c;

    /* renamed from: d, reason: collision with root package name */
    public int f10726d;

    /* renamed from: e, reason: collision with root package name */
    public int f10727e;

    /* renamed from: f, reason: collision with root package name */
    public int f10728f;

    /* renamed from: g, reason: collision with root package name */
    public final List f10729g;

    /* renamed from: h, reason: collision with root package name */
    public List f10730h;

    /* renamed from: i, reason: collision with root package name */
    public int f10731i;

    public k1(q itemProvider) {
        kotlin.jvm.internal.o.g(itemProvider, "itemProvider");
        this.f10723a = itemProvider;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new g1(0, 0, 2, null));
        this.f10724b = arrayList;
        this.f10728f = -1;
        this.f10729g = new ArrayList();
        this.f10730h = ph5.p0.f327427d;
    }

    public final int a() {
        return ((int) Math.sqrt((d() * 1.0d) / this.f10731i)) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final b1.i1 b(int r14) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.k1.b(int):b1.i1");
    }

    public final int c(int i16) {
        if (d() <= 0) {
            return 0;
        }
        if (!(i16 < d())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!((b0) ((s) this.f10723a).f10812a.getValue()).f10596b) {
            return i16 / this.f10731i;
        }
        ArrayList arrayList = this.f10724b;
        int iE = ph5.c0.e(arrayList, 0, arrayList.size(), new j1(i16));
        if (iE < 0) {
            iE = (-iE) - 2;
        }
        int iA = a() * iE;
        int i17 = ((g1) arrayList.get(iE)).f10681a;
        if (!(i17 <= i16)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i18 = 0;
        while (i17 < i16) {
            int i19 = i17 + 1;
            int iE2 = e(i17, this.f10731i - i18);
            i18 += iE2;
            int i26 = this.f10731i;
            if (i18 >= i26) {
                iA++;
                i18 = i18 == i26 ? 0 : iE2;
            }
            if (iA % a() == 0 && iA / a() >= arrayList.size()) {
                arrayList.add(new g1(i19 - (i18 > 0 ? 1 : 0), 0, 2, null));
            }
            i17 = i19;
        }
        return i18 + e(i16, this.f10731i - i18) > this.f10731i ? iA + 1 : iA;
    }

    public final int d() {
        return ((s) this.f10723a).e();
    }

    public final int e(int i16, int i17) {
        h1 h1Var = h1.f10697a;
        s sVar = (s) this.f10723a;
        sVar.getClass();
        b0 b0Var = (b0) sVar.f10812a.getValue();
        b0Var.getClass();
        androidx.compose.foundation.lazy.layout.c cVarB = b0Var.b(i16);
        return ji5.p.f((int) ((d) ((j) cVarB.f6073c).f10708b.invoke(h1Var, Integer.valueOf(i16 - cVarB.f6071a))).f10628a, 1, this.f10731i);
    }
}
