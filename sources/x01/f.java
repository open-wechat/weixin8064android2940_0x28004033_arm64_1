package x01;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

@cv4.b
/* loaded from: classes9.dex */
public class f extends bv4.w {

    /* renamed from: d */
    public int f419124d = 0;

    /* renamed from: e */
    public final HashMap f419125e = new HashMap();

    /* renamed from: f */
    public final HashMap f419126f = new HashMap();

    public static f fa() {
        return (f) n0.c(f.class);
    }

    public int[] aa() {
        e eVarValueOf;
        int[] iArr = new int[14];
        for (int i16 = 0; i16 < 14; i16++) {
            iArr[i16] = 0;
        }
        synchronized (this.f419125e) {
            HashSet hashSet = new HashSet();
            hashSet.addAll(this.f419125e.keySet());
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    eVarValueOf = e.valueOf(str);
                } catch (IllegalArgumentException unused) {
                }
                if (eVarValueOf == null) {
                    eVarValueOf = null;
                }
                if (eVarValueOf != null) {
                    iArr[eVarValueOf.f419123d] = ((Integer) this.f419125e.get(str)).intValue();
                }
            }
        }
        Arrays.toString(iArr);
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long da() {
        /*
            r13 = this;
            i90.v0[] r0 = i90.v0.values()
            int r1 = r0.length
            r2 = 0
            r4 = 0
            r5 = r4
            r6 = r5
        La:
            if (r5 >= r1) goto L62
            r7 = r0[r5]
            java.lang.Class<i90.w0> r8 = i90.w0.class
            bv4.m r8 = bv4.n0.c(r8)
            i90.w0 r8 = (i90.w0) r8
            h90.e1 r8 = (h90.e1) r8
            r8.getClass()
            if (r7 != 0) goto L1f
            r7 = -1
            goto L27
        L1f:
            int[] r8 = h90.d1.f260064a
            int r7 = r7.ordinal()
            r7 = r8[r7]
        L27:
            r8 = 1
            switch(r7) {
                case 1: goto L49;
                case 2: goto L46;
                case 3: goto L43;
                case 4: goto L40;
                case 5: goto L3d;
                case 6: goto L3a;
                case 7: goto L37;
                case 8: goto L34;
                case 9: goto L30;
                case 10: goto L2c;
                case 11: goto L54;
                default: goto L2b;
            }
        L2b:
            goto L56
        L2c:
            r9 = 2097152(0x200000, double:1.036131E-317)
            goto L4b
        L30:
            r9 = 131072(0x20000, double:6.4758E-319)
            goto L4b
        L34:
            r9 = 2048(0x800, double:1.012E-320)
            goto L4b
        L37:
            r9 = 512(0x200, double:2.53E-321)
            goto L4b
        L3a:
            r9 = 8224(0x2020, double:4.063E-320)
            goto L4b
        L3d:
            r9 = 8192(0x2000, double:4.0474E-320)
            goto L4b
        L40:
            r9 = 128(0x80, double:6.3E-322)
            goto L4b
        L43:
            r9 = 32
            goto L4b
        L46:
            r9 = 8
            goto L4b
        L49:
            r9 = 2
        L4b:
            long r11 = nt0.w1.i()
            long r11 = r11 & r9
            int r7 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r7 == 0) goto L56
        L54:
            r7 = r8
            goto L57
        L56:
            r7 = r4
        L57:
            if (r7 == 0) goto L5d
            int r7 = r8 << r6
            long r7 = (long) r7
            long r2 = r2 | r7
        L5d:
            int r6 = r6 + 1
            int r5 = r5 + 1
            goto La
        L62:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x01.f.da():long");
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        m2.j("MicroMsg.AiRedDotData", "AiRedDot Data oncreate", null);
    }
}
