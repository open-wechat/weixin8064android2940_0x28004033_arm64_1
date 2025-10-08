package b2;

/* loaded from: classes12.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final d f11181a;

    /* renamed from: b, reason: collision with root package name */
    public final d f11182b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f11183c;

    public k(d dVar, d dVar2, d dVar3, d dVar4, int i16, float[] fArr, kotlin.jvm.internal.i iVar) {
        this.f11181a = dVar3;
        this.f11182b = dVar4;
        this.f11183c = fArr;
    }

    public float[] a(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        float[] fArrE = this.f11181a.e(v16);
        float[] fArr = this.f11183c;
        if (fArr != null) {
            fArrE[0] = fArrE[0] * fArr[0];
            fArrE[1] = fArrE[1] * fArr[1];
            fArrE[2] = fArrE[2] * fArr[2];
        }
        return this.f11182b.a(fArrE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k(b2.d r16, b2.d r17, int r18, kotlin.jvm.internal.i r19) {
        /*
            r15 = this;
            r1 = r16
            r2 = r17
            long r3 = r1.f11152b
            long r5 = b2.c.f11146a
            boolean r0 = b2.c.a(r3, r5)
            b2.a0 r3 = b2.l.f11185b
            r4 = 2
            r7 = 0
            if (r0 == 0) goto L18
            b2.d r0 = b2.e.a(r1, r3, r7, r4, r7)
            r8 = r0
            goto L19
        L18:
            r8 = r1
        L19:
            long r9 = r2.f11152b
            boolean r0 = b2.c.a(r9, r5)
            if (r0 == 0) goto L27
            b2.d r0 = b2.e.a(r2, r3, r7, r4, r7)
            r9 = r0
            goto L28
        L27:
            r9 = r2
        L28:
            r0 = 1
            r3 = 0
            r10 = 3
            r11 = r18
            if (r11 != r10) goto L31
            r12 = r0
            goto L32
        L31:
            r12 = r3
        L32:
            if (r12 != 0) goto L35
            goto L4b
        L35:
            long r12 = r1.f11152b
            boolean r12 = b2.c.a(r12, r5)
            long r13 = r2.f11152b
            boolean r5 = b2.c.a(r13, r5)
            if (r12 == 0) goto L46
            if (r5 == 0) goto L46
            goto L4b
        L46:
            if (r12 != 0) goto L4d
            if (r5 == 0) goto L4b
            goto L4d
        L4b:
            r6 = r7
            goto L7e
        L4d:
            if (r12 == 0) goto L51
            r6 = r1
            goto L52
        L51:
            r6 = r2
        L52:
            b2.y r6 = (b2.y) r6
            float[] r7 = b2.l.f11188e
            b2.a0 r6 = r6.f11203d
            if (r12 == 0) goto L5f
            float[] r12 = r6.a()
            goto L60
        L5f:
            r12 = r7
        L60:
            if (r5 == 0) goto L66
            float[] r7 = r6.a()
        L66:
            float[] r5 = new float[r10]
            r6 = r12[r3]
            r10 = r7[r3]
            float r6 = r6 / r10
            r5[r3] = r6
            r3 = r12[r0]
            r6 = r7[r0]
            float r3 = r3 / r6
            r5[r0] = r3
            r0 = r12[r4]
            r3 = r7[r4]
            float r0 = r0 / r3
            r5[r4] = r0
            r6 = r5
        L7e:
            r7 = 0
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r8
            r4 = r9
            r5 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.k.<init>(b2.d, b2.d, int, kotlin.jvm.internal.i):void");
    }
}
