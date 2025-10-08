package b5;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: f */
    public static final Comparator f12507f = new a();

    /* renamed from: a */
    public final int[] f12508a;

    /* renamed from: b */
    public final int[] f12509b;

    /* renamed from: c */
    public final List f12510c;

    /* renamed from: d */
    public final g[] f12511d;

    /* renamed from: e */
    public final float[] f12512e = new float[3];

    public c(int[] iArr, int i16, g[] gVarArr) {
        b bVar;
        this.f12511d = gVarArr;
        int[] iArr2 = new int[32768];
        this.f12509b = iArr2;
        int i17 = 0;
        for (int i18 = 0; i18 < iArr.length; i18++) {
            int i19 = iArr[i18];
            int iB = b(Color.blue(i19), 8, 5) | (b(Color.red(i19), 8, 5) << 10) | (b(Color.green(i19), 8, 5) << 5);
            iArr[i18] = iB;
            iArr2[iB] = iArr2[iB] + 1;
        }
        int i26 = 0;
        for (int i27 = 0; i27 < 32768; i27++) {
            if (iArr2[i27] > 0) {
                int iRgb = Color.rgb(b((i27 >> 10) & 31, 5, 8), b((i27 >> 5) & 31, 5, 8), b(i27 & 31, 5, 8));
                float[] fArr = this.f12512e;
                ThreadLocal threadLocal = x3.b.f419666a;
                x3.b.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (c(iRgb, fArr)) {
                    iArr2[i27] = 0;
                }
            }
            if (iArr2[i27] > 0) {
                i26++;
            }
        }
        int[] iArr3 = new int[i26];
        this.f12508a = iArr3;
        int i28 = 0;
        for (int i29 = 0; i29 < 32768; i29++) {
            if (iArr2[i29] > 0) {
                iArr3[i28] = i29;
                i28++;
            }
        }
        if (i26 <= i16) {
            this.f12510c = new ArrayList();
            while (i17 < i26) {
                int i36 = iArr3[i17];
                ((ArrayList) this.f12510c).add(new i(Color.rgb(b((i36 >> 10) & 31, 5, 8), b((i36 >> 5) & 31, 5, 8), b(i36 & 31, 5, 8)), iArr2[i36]));
                i17++;
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i16, f12507f);
        priorityQueue.offer(new b(this, 0, this.f12508a.length - 1));
        while (priorityQueue.size() < i16 && (bVar = (b) priorityQueue.poll()) != null) {
            int i37 = bVar.f12498b;
            int iMin = bVar.f12497a;
            if (((i37 + 1) - iMin > 1 ? 1 : i17) == 0) {
                break;
            }
            if (((i37 + 1) - iMin > 1 ? 1 : i17) == 0) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int i38 = bVar.f12501e - bVar.f12500d;
            int i39 = bVar.f12503g - bVar.f12502f;
            int i46 = bVar.f12505i - bVar.f12504h;
            int i47 = (i38 < i39 || i38 < i46) ? (i39 < i38 || i39 < i46) ? -1 : -2 : -3;
            c cVar = bVar.f12506j;
            int[] iArr4 = cVar.f12508a;
            a(iArr4, i47, iMin, i37);
            Arrays.sort(iArr4, iMin, bVar.f12498b + 1);
            a(iArr4, i47, iMin, bVar.f12498b);
            int i48 = bVar.f12499c / 2;
            int i49 = i17;
            int i56 = iMin;
            while (true) {
                int i57 = bVar.f12498b;
                if (i56 <= i57) {
                    i49 += cVar.f12509b[iArr4[i56]];
                    if (i49 >= i48) {
                        iMin = Math.min(i57 - 1, i56);
                        break;
                    }
                    i56++;
                }
            }
            b bVar2 = new b(cVar, iMin + 1, bVar.f12498b);
            bVar.f12498b = iMin;
            bVar.a();
            priorityQueue.offer(bVar2);
            priorityQueue.offer(bVar);
            i17 = 0;
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            b bVar3 = (b) it.next();
            c cVar2 = bVar3.f12506j;
            int[] iArr5 = cVar2.f12508a;
            int i58 = 0;
            int i59 = 0;
            int i66 = 0;
            int i67 = 0;
            for (int i68 = bVar3.f12497a; i68 <= bVar3.f12498b; i68++) {
                int i69 = iArr5[i68];
                int i76 = cVar2.f12509b[i69];
                i59 += i76;
                i58 += ((i69 >> 10) & 31) * i76;
                i66 += ((i69 >> 5) & 31) * i76;
                i67 += i76 * (i69 & 31);
            }
            float f16 = i59;
            i iVar = new i(Color.rgb(b(Math.round(i58 / f16), 5, 8), b(Math.round(i66 / f16), 5, 8), b(Math.round(i67 / f16), 5, 8)), i59);
            if (!c(iVar.f12524d, iVar.b())) {
                arrayList.add(iVar);
            }
        }
        this.f12510c = arrayList;
    }

    public static void a(int[] iArr, int i16, int i17, int i18) {
        if (i16 == -2) {
            while (i17 <= i18) {
                int i19 = iArr[i17];
                iArr[i17] = (i19 & 31) | (((i19 >> 5) & 31) << 10) | (((i19 >> 10) & 31) << 5);
                i17++;
            }
            return;
        }
        if (i16 != -1) {
            return;
        }
        while (i17 <= i18) {
            int i26 = iArr[i17];
            iArr[i17] = ((i26 >> 10) & 31) | ((i26 & 31) << 10) | (((i26 >> 5) & 31) << 5);
            i17++;
        }
    }

    public static int b(int i16, int i17, int i18) {
        return (i18 > i17 ? i16 << (i18 - i17) : i16 >> (i17 - i18)) & ((1 << i18) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(int r7, float[] r8) {
        /*
            r6 = this;
            r7 = 0
            b5.g[] r0 = r6.f12511d
            if (r0 == 0) goto L54
            int r1 = r0.length
            if (r1 <= 0) goto L54
            int r1 = r0.length
            r2 = r7
        La:
            if (r2 >= r1) goto L54
            r3 = r0[r2]
            b5.d r3 = (b5.d) r3
            r3.getClass()
            r3 = 2
            r3 = r8[r3]
            r4 = 1064514355(0x3f733333, float:0.95)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r5 = 1
            if (r4 < 0) goto L20
            r4 = r5
            goto L21
        L20:
            r4 = r7
        L21:
            if (r4 != 0) goto L4d
            r4 = 1028443341(0x3d4ccccd, float:0.05)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 > 0) goto L2c
            r3 = r5
            goto L2d
        L2c:
            r3 = r7
        L2d:
            if (r3 != 0) goto L4d
            r3 = r8[r7]
            r4 = 1092616192(0x41200000, float:10.0)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 < 0) goto L48
            r4 = 1108606976(0x42140000, float:37.0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 > 0) goto L48
            r3 = r8[r5]
            r4 = 1062333317(0x3f51eb85, float:0.82)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 > 0) goto L48
            r3 = r5
            goto L49
        L48:
            r3 = r7
        L49:
            if (r3 != 0) goto L4d
            r3 = r5
            goto L4e
        L4d:
            r3 = r7
        L4e:
            if (r3 != 0) goto L51
            return r5
        L51:
            int r2 = r2 + 1
            goto La
        L54:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: b5.c.c(int, float[]):boolean");
    }
}
