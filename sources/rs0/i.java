package rs0;

import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import vs0.k1;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f348894a;

    /* renamed from: b, reason: collision with root package name */
    public int f348895b;

    /* renamed from: c, reason: collision with root package name */
    public int f348896c;

    /* renamed from: d, reason: collision with root package name */
    public int f348897d;

    /* renamed from: e, reason: collision with root package name */
    public float f348898e;

    /* renamed from: f, reason: collision with root package name */
    public int f348899f;

    /* renamed from: g, reason: collision with root package name */
    public double f348900g;

    /* renamed from: h, reason: collision with root package name */
    public int f348901h;

    /* renamed from: i, reason: collision with root package name */
    public float f348902i;

    /* renamed from: j, reason: collision with root package name */
    public TextureView f348903j;

    /* renamed from: k, reason: collision with root package name */
    public int f348904k;

    /* renamed from: l, reason: collision with root package name */
    public float f348905l;

    public i(int i16, int i17, int i18, int i19, float f16, int i26, double d16, int i27, float f17, TextureView textureView, int i28, kotlin.jvm.internal.i iVar) {
        i16 = (i28 & 1) != 0 ? 0 : i16;
        i17 = (i28 & 2) != 0 ? 0 : i17;
        i18 = (i28 & 4) != 0 ? 0 : i18;
        i19 = (i28 & 8) != 0 ? 0 : i19;
        f16 = (i28 & 16) != 0 ? 0.0f : f16;
        i26 = (i28 & 32) != 0 ? 0 : i26;
        d16 = (i28 & 64) != 0 ? 0.0d : d16;
        i27 = (i28 & 128) != 0 ? 0 : i27;
        f17 = (i28 & 256) != 0 ? 0.0f : f17;
        textureView = (i28 & 512) != 0 ? null : textureView;
        this.f348894a = i16;
        this.f348895b = i17;
        this.f348896c = i18;
        this.f348897d = i19;
        this.f348898e = f16;
        this.f348899f = i26;
        this.f348900g = d16;
        this.f348901h = i27;
        this.f348902i = f17;
        this.f348903j = textureView;
    }

    public final oh5.l a() {
        int i16;
        int i17 = this.f348894a;
        int i18 = this.f348895b;
        float f16 = this.f348898e;
        int i19 = this.f348899f;
        int i26 = this.f348897d;
        int i27 = this.f348896c;
        double d16 = this.f348900g;
        int iMin = Math.min(fi5.d.b((i17 / 9) * 16.0f), i18);
        int i28 = i18 - i26;
        int i29 = i28 - i27;
        float fMin = 0.0f;
        if (d16 < 1.0d) {
            if (i19 > 0 && i19 < i18) {
                fMin = k1.f385814a * (i19 / f16);
            }
        } else {
            if (i19 > 0 && i19 < i18) {
                fMin = Math.min((((((i18 - r11) - f16) - iMin) / 2.0f) + k1.f385814a) * (i19 / f16), 0.0f);
            }
            i16 = (i19 <= i26 || i19 >= i18) ? iMin : (i18 - i19) - ((int) fMin);
        }
        m2.j("MicroMsg.SnsTemplate.PreviewMatrixCalculateData", "calculatePreviewHeight: " + ("safeRatio " + d16 + " bottomSheetHeight " + i19 + " bottomSheetTotalExpandHeight " + f16 + ", calculatedPreviewHeight " + iMin + ", previewH " + i16 + ", remainHeight " + i28 + ", centerHeight " + i29 + ", toolbarHeight " + i27 + ", bottomListHeight " + i26 + ", previewOffsetY " + fMin + ", constraints.w " + i17 + " h " + i18), null);
        return new oh5.l(Integer.valueOf(i16), Float.valueOf(fMin));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r13 = this;
            oh5.l r0 = r13.a()
            java.lang.Object r1 = r0.f319907d
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r0 = r0.f319908e
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r2 = r13.f348901h
            r3 = 0
            if (r2 < r1) goto L2a
            int r4 = r13.f348904k
            r5 = 1
            if (r1 != r4) goto L29
            float r4 = r13.f348905l
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L26
            r4 = r5
            goto L27
        L26:
            r4 = r3
        L27:
            if (r4 != 0) goto L2a
        L29:
            r3 = r5
        L2a:
            if (r3 == 0) goto L9d
            int r3 = r13.f348894a
            double r4 = r13.f348900g
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            r5 = 0
            if (r4 >= 0) goto L46
            float r4 = (float) r1
            float r7 = (float) r2
            float r4 = r4 / r7
            float r3 = (float) r3
            r7 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r7
            r6.setScale(r4, r4, r3, r5)
        L46:
            r6.postTranslate(r5, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "offsetY:"
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = ", originHeight="
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = ", "
            r3.append(r2)
            long r2 = java.lang.System.currentTimeMillis()
            android.view.TextureView r4 = r13.f348903j     // Catch: java.lang.Throwable -> L98
            r5 = 0
            if (r4 == 0) goto L71
            r4.setTransform(r6)     // Catch: java.lang.Throwable -> L98
            oh5.f0 r4 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L98
            r7 = r4
            goto L72
        L71:
            r7 = r5
        L72:
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r2
            ah0.a0 r2 = new ah0.a0
            r10 = 0
            r11 = 4
            r12 = 0
            r6 = r2
            r6.<init>(r7, r8, r10, r11, r12)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "doTransform: cost:"
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MicroMsg.SnsTemplate.PreviewMatrixCalculateData"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r5)
            r13.f348904k = r1
            r13.f348905l = r0
            goto L9d
        L98:
            r0 = move-exception
            java.lang.System.currentTimeMillis()
            throw r0
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rs0.i.b():void");
    }
}
