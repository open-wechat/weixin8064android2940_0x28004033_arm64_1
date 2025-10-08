package j1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f275794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(int i16) {
        super(3);
        this.f275794d = i16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        n4 slots = (n4) obj2;
        kotlin.jvm.internal.o.g((e) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        if (!(slots.f275744m == 0)) {
            throw new IllegalArgumentException("Cannot move a group while inserting".toString());
        }
        int i16 = this.f275794d;
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException("Parameter offset is out of bounds".toString());
        }
        if (i16 != 0) {
            int i17 = slots.f275749r;
            int i18 = slots.f275750s;
            int i19 = slots.f275738g;
            int iB = i17;
            while (i16 > 0) {
                iB += k4.b(slots.f275733b, slots.m(iB));
                if (!(iB <= i19)) {
                    throw new IllegalArgumentException("Parameter offset is out of bounds".toString());
                }
                i16--;
            }
            int iB2 = k4.b(slots.f275733b, slots.m(iB));
            int i26 = slots.f275739h;
            int iF = slots.f(slots.f275733b, slots.m(iB));
            int i27 = iB + iB2;
            int iF2 = slots.f(slots.f275733b, slots.m(i27));
            int i28 = iF2 - iF;
            slots.q(i28, Math.max(slots.f275749r - 1, 0));
            slots.p(iB2);
            int[] iArr = slots.f275733b;
            int iM = slots.m(i27) * 5;
            ph5.v.j(iArr, iArr, slots.m(i17) * 5, iM, (iB2 * 5) + iM);
            if (i28 > 0) {
                Object[] objArr = slots.f275734c;
                ph5.v.k(objArr, objArr, i26, slots.g(iF + i28), slots.g(iF2 + i28));
            }
            int i29 = iF + i28;
            int i36 = i29 - i26;
            int i37 = slots.f275741j;
            int i38 = slots.f275742k;
            int length = slots.f275734c.length;
            int i39 = slots.f275743l;
            int i46 = i17 + iB2;
            int i47 = i17;
            while (i47 < i46) {
                int iM2 = slots.m(i47);
                int i48 = i46;
                int iF3 = slots.f(iArr, iM2) - i36;
                int i49 = i36;
                if (iF3 > (i39 < iM2 ? 0 : i37)) {
                    iF3 = -(((length - i38) - iF3) + 1);
                }
                int i56 = slots.f275741j;
                int i57 = i37;
                int i58 = slots.f275742k;
                int i59 = i38;
                int length2 = slots.f275734c.length;
                if (iF3 > i56) {
                    iF3 = -(((length2 - i58) - iF3) + 1);
                }
                iArr[(iM2 * 5) + 4] = iF3;
                i47++;
                i46 = i48;
                i36 = i49;
                i37 = i57;
                i38 = i59;
            }
            int i66 = iB2 + i27;
            int iL = slots.l();
            int iE = k4.e(slots.f275735d, i27, iL);
            ArrayList arrayList = new ArrayList();
            if (iE >= 0) {
                while (iE < slots.f275735d.size()) {
                    Object obj4 = slots.f275735d.get(iE);
                    kotlin.jvm.internal.o.f(obj4, "anchors[index]");
                    d dVar = (d) obj4;
                    int iC = slots.c(dVar);
                    if (iC < i27 || iC >= i66) {
                        break;
                    }
                    arrayList.add(dVar);
                    slots.f275735d.remove(iE);
                }
            }
            int i67 = i17 - i27;
            int size = arrayList.size();
            for (int i68 = 0; i68 < size; i68++) {
                d dVar2 = (d) arrayList.get(i68);
                int iC2 = slots.c(dVar2) + i67;
                if (iC2 >= slots.f275736e) {
                    dVar2.f275579a = -(iL - iC2);
                } else {
                    dVar2.f275579a = iC2;
                }
                slots.f275735d.add(k4.e(slots.f275735d, iC2, iL), dVar2);
            }
            if (!(!slots.A(i27, iB2))) {
                e1.c("Unexpectedly removed anchors".toString());
                throw null;
            }
            slots.k(i18, slots.f275738g, i17);
            if (i28 > 0) {
                slots.B(i29, i28, i27 - 1);
            }
        }
        return oh5.f0.f319900a;
    }
}
