package ob;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes12.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final c[] f317603a;

    /* renamed from: b, reason: collision with root package name */
    public final f f317604b;

    /* renamed from: c, reason: collision with root package name */
    public char f317605c = 0;

    /* renamed from: d, reason: collision with root package name */
    public char f317606d = 0;

    /* renamed from: e, reason: collision with root package name */
    public char[] f317607e;

    /* renamed from: f, reason: collision with root package name */
    public int f317608f;

    /* renamed from: g, reason: collision with root package name */
    public int f317609g;

    /* renamed from: h, reason: collision with root package name */
    public int f317610h;

    /* renamed from: i, reason: collision with root package name */
    public float f317611i;

    /* renamed from: j, reason: collision with root package name */
    public float f317612j;

    /* renamed from: k, reason: collision with root package name */
    public float f317613k;

    /* renamed from: l, reason: collision with root package name */
    public float f317614l;

    /* renamed from: m, reason: collision with root package name */
    public float f317615m;

    /* renamed from: n, reason: collision with root package name */
    public float f317616n;

    /* renamed from: o, reason: collision with root package name */
    public float f317617o;

    /* renamed from: p, reason: collision with root package name */
    public float f317618p;

    /* renamed from: q, reason: collision with root package name */
    public int f317619q;

    public d(c[] cVarArr, f fVar) {
        this.f317603a = cVarArr;
        this.f317604b = fVar;
    }

    public final void a() {
        float fA = this.f317604b.a(this.f317606d);
        float f16 = this.f317614l;
        float f17 = this.f317615m;
        if (f16 != f17 || f17 == fA) {
            return;
        }
        this.f317615m = fA;
        this.f317614l = fA;
        this.f317616n = fA;
    }

    public final boolean b(Canvas canvas, Paint paint, char[] cArr, int i16, float f16) {
        if (i16 < 0 || i16 >= cArr.length) {
            return false;
        }
        canvas.drawText(cArr, i16, 1, 0.0f, f16, paint);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(char r14) {
        /*
            r13 = this;
            r13.f317606d = r14
            float r0 = r13.f317614l
            r13.f317613k = r0
            ob.f r0 = r13.f317604b
            float r14 = r0.a(r14)
            r13.f317615m = r14
            float r1 = r13.f317613k
            float r14 = java.lang.Math.max(r1, r14)
            r13.f317616n = r14
            r14 = 0
            r13.f317607e = r14
            r1 = 0
            r2 = r1
        L1b:
            ob.c[] r3 = r13.f317603a
            int r4 = r3.length
            r5 = 1
            r6 = 2
            if (r2 >= r4) goto L83
            r4 = r3[r2]
            char r7 = r13.f317605c
            char r8 = r13.f317606d
            ob.i r9 = r0.f317628e
            int r10 = r4.a(r7)
            int r11 = r4.a(r8)
            if (r10 < 0) goto L6f
            if (r11 >= 0) goto L37
            goto L6f
        L37:
            int r9 = r9.ordinal()
            int r12 = r4.f317600a
            if (r9 == 0) goto L50
            if (r9 == r5) goto L4d
            if (r9 == r6) goto L44
            goto L69
        L44:
            if (r8 != 0) goto L4a
            char[] r5 = r4.f317601b
            int r11 = r5.length
            goto L69
        L4a:
            if (r11 >= r10) goto L69
            goto L5d
        L4d:
            if (r10 >= r11) goto L69
            goto L68
        L50:
            if (r7 == 0) goto L69
            if (r8 == 0) goto L69
            if (r11 >= r10) goto L5f
            int r5 = r10 - r11
            int r6 = r12 - r10
            int r6 = r6 + r11
            if (r6 >= r5) goto L69
        L5d:
            int r11 = r11 + r12
            goto L69
        L5f:
            if (r10 >= r11) goto L69
            int r5 = r11 - r10
            int r6 = r12 - r11
            int r6 = r6 + r10
            if (r6 >= r5) goto L69
        L68:
            int r10 = r10 + r12
        L69:
            ob.b r5 = new ob.b
            r5.<init>(r4, r10, r11)
            goto L70
        L6f:
            r5 = r14
        L70:
            if (r5 == 0) goto L80
            r3 = r3[r2]
            char[] r3 = r3.f317601b
            r13.f317607e = r3
            int r3 = r5.f317598a
            r13.f317608f = r3
            int r3 = r5.f317599b
            r13.f317609g = r3
        L80:
            int r2 = r2 + 1
            goto L1b
        L83:
            char[] r14 = r13.f317607e
            if (r14 != 0) goto La4
            char r14 = r13.f317605c
            char r0 = r13.f317606d
            if (r14 != r0) goto L98
            char[] r0 = new char[r5]
            r0[r1] = r14
            r13.f317607e = r0
            r13.f317609g = r1
            r13.f317608f = r1
            goto La4
        L98:
            char[] r2 = new char[r6]
            r2[r1] = r14
            r2[r5] = r0
            r13.f317607e = r2
            r13.f317608f = r1
            r13.f317609g = r5
        La4:
            int r14 = r13.f317609g
            int r0 = r13.f317608f
            if (r14 < r0) goto Lab
            r1 = r5
        Lab:
            if (r1 == 0) goto Lae
            goto Laf
        Lae:
            r5 = -1
        Laf:
            r13.f317619q = r5
            float r14 = r13.f317617o
            r13.f317618p = r14
            r14 = 0
            r13.f317617o = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.d.c(char):void");
    }
}
