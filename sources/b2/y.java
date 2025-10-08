package b2;

import java.util.Arrays;
import kotlin.jvm.internal.i0;

/* loaded from: classes12.dex */
public final class y extends d {

    /* renamed from: p */
    public static final v f11202p = new v(null);

    /* renamed from: d */
    public final a0 f11203d;

    /* renamed from: e */
    public final float f11204e;

    /* renamed from: f */
    public final float f11205f;

    /* renamed from: g */
    public final z f11206g;

    /* renamed from: h */
    public final float[] f11207h;

    /* renamed from: i */
    public final float[] f11208i;

    /* renamed from: j */
    public final float[] f11209j;

    /* renamed from: k */
    public final di5.l f11210k;

    /* renamed from: l */
    public final di5.l f11211l;

    /* renamed from: m */
    public final di5.l f11212m;

    /* renamed from: n */
    public final di5.l f11213n;

    /* renamed from: o */
    public final boolean f11214o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x027a A[EDGE_INSN: B:179:0x027a->B:181:0x0284 BREAK  A[LOOP:1: B:172:0x025f->B:180:0x027d]] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y(java.lang.String r29, float[] r30, b2.a0 r31, float[] r32, di5.l r33, di5.l r34, float r35, float r36, b2.z r37, int r38) {
        /*
            Method dump skipped, instructions count: 703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.y.<init>(java.lang.String, float[], b2.a0, float[], di5.l, di5.l, float, float, b2.z, int):void");
    }

    @Override // b2.d
    public float[] a(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        e.h(this.f11209j, v16);
        x xVar = (x) this.f11211l;
        v16[0] = (float) ((Number) xVar.invoke(Double.valueOf(v16[0]))).doubleValue();
        v16[1] = (float) ((Number) xVar.invoke(Double.valueOf(v16[1]))).doubleValue();
        v16[2] = (float) ((Number) xVar.invoke(Double.valueOf(v16[2]))).doubleValue();
        return v16;
    }

    @Override // b2.d
    public float b(int i16) {
        return this.f11205f;
    }

    @Override // b2.d
    public float c(int i16) {
        return this.f11204e;
    }

    @Override // b2.d
    public boolean d() {
        return this.f11214o;
    }

    @Override // b2.d
    public float[] e(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        w wVar = (w) this.f11213n;
        v16[0] = (float) ((Number) wVar.invoke(Double.valueOf(v16[0]))).doubleValue();
        v16[1] = (float) ((Number) wVar.invoke(Double.valueOf(v16[1]))).doubleValue();
        v16[2] = (float) ((Number) wVar.invoke(Double.valueOf(v16[2]))).doubleValue();
        e.h(this.f11208i, v16);
        return v16;
    }

    @Override // b2.d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.o.b(i0.a(y.class), i0.a(obj.getClass())) || !super.equals(obj)) {
            return false;
        }
        y yVar = (y) obj;
        if (Float.compare(yVar.f11204e, this.f11204e) != 0 || Float.compare(yVar.f11205f, this.f11205f) != 0 || !kotlin.jvm.internal.o.b(this.f11203d, yVar.f11203d) || !Arrays.equals(this.f11207h, yVar.f11207h)) {
            return false;
        }
        z zVar = yVar.f11206g;
        z zVar2 = this.f11206g;
        if (zVar2 != null) {
            return kotlin.jvm.internal.o.b(zVar2, zVar);
        }
        if (zVar == null) {
            return true;
        }
        if (kotlin.jvm.internal.o.b(this.f11210k, yVar.f11210k)) {
            return kotlin.jvm.internal.o.b(this.f11212m, yVar.f11212m);
        }
        return false;
    }

    @Override // b2.d
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.f11203d.hashCode()) * 31) + Arrays.hashCode(this.f11207h)) * 31;
        float f16 = this.f11204e;
        int iFloatToIntBits = (iHashCode + (!((f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) == 0) ? Float.floatToIntBits(f16) : 0)) * 31;
        float f17 = this.f11205f;
        int iFloatToIntBits2 = (iFloatToIntBits + (!(f17 == 0.0f) ? Float.floatToIntBits(f17) : 0)) * 31;
        z zVar = this.f11206g;
        int iHashCode2 = iFloatToIntBits2 + (zVar != null ? zVar.hashCode() : 0);
        return zVar == null ? (((iHashCode2 * 31) + this.f11210k.hashCode()) * 31) + this.f11212m.hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y(java.lang.String r16, float[] r17, b2.a0 r18, b2.z r19, int r20) {
        /*
            r15 = this;
            r9 = r19
            java.lang.String r0 = "name"
            r1 = r16
            kotlin.jvm.internal.o.g(r1, r0)
            java.lang.String r0 = "primaries"
            r2 = r17
            kotlin.jvm.internal.o.g(r2, r0)
            java.lang.String r0 = "whitePoint"
            r3 = r18
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "function"
            kotlin.jvm.internal.o.g(r9, r0)
            r4 = 0
            double r5 = r9.f11220f
            r7 = 0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r10 = 1
            r11 = 0
            if (r0 != 0) goto L29
            r0 = r10
            goto L2a
        L29:
            r0 = r11
        L2a:
            double r12 = r9.f11221g
            if (r0 == 0) goto L3d
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 != 0) goto L34
            r0 = r10
            goto L35
        L34:
            r0 = r11
        L35:
            if (r0 == 0) goto L3d
            b2.o r0 = new b2.o
            r0.<init>(r9)
            goto L42
        L3d:
            b2.p r0 = new b2.p
            r0.<init>(r9)
        L42:
            r14 = r0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 != 0) goto L49
            r0 = r10
            goto L4a
        L49:
            r0 = r11
        L4a:
            if (r0 == 0) goto L5a
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 != 0) goto L51
            goto L52
        L51:
            r10 = r11
        L52:
            if (r10 == 0) goto L5a
            b2.q r0 = new b2.q
            r0.<init>(r9)
            goto L5f
        L5a:
            b2.r r0 = new b2.r
            r0.<init>(r9)
        L5f:
            r6 = r0
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r5 = r14
            r9 = r19
            r10 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.y.<init>(java.lang.String, float[], b2.a0, b2.z, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y(String name, float[] primaries, a0 whitePoint, double d16, float f16, float f17, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(primaries, "primaries");
        kotlin.jvm.internal.o.g(whitePoint, "whitePoint");
        boolean z16 = d16 == 1.0d;
        di5.l lVar = u.f11199d;
        this(name, primaries, whitePoint, null, z16 ? lVar : new s(d16), d16 == 1.0d ? lVar : new t(d16), f16, f17, new z(d16, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i16);
    }
}
