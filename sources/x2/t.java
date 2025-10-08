package x2;

import android.graphics.Canvas;
import android.text.Layout;

/* loaded from: classes12.dex */
public final class t {

    /* renamed from: a */
    public final boolean f419512a;

    /* renamed from: b */
    public final Layout f419513b;

    /* renamed from: c */
    public final int f419514c;

    /* renamed from: d */
    public final int f419515d;

    /* renamed from: e */
    public final int f419516e;

    /* renamed from: f */
    public final boolean f419517f;

    /* renamed from: g */
    public final oh5.g f419518g;

    /* JADX WARN: Removed duplicated region for block: B:285:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public t(java.lang.CharSequence r28, float r29, android.text.TextPaint r30, int r31, android.text.TextUtils.TruncateAt r32, int r33, float r34, float r35, boolean r36, boolean r37, int r38, int r39, int r40, int r41, int[] r42, int[] r43, x2.g r44, int r45, kotlin.jvm.internal.i r46) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x2.t.<init>(java.lang.CharSequence, float, android.text.TextPaint, int, android.text.TextUtils$TruncateAt, int, float, float, boolean, boolean, int, int, int, int, int[], int[], x2.g, int, kotlin.jvm.internal.i):void");
    }

    public static float d(t tVar, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        return ((c) tVar.f419518g.getValue()).a(i16, true, z16);
    }

    public final float a(int i16) {
        return this.f419515d + this.f419513b.getLineBaseline(i16);
    }

    public final float b(int i16) {
        return this.f419515d + this.f419513b.getLineBottom(i16) + (i16 == this.f419514c + (-1) ? this.f419516e : 0);
    }

    public final float c(int i16) {
        return this.f419513b.getLineTop(i16) + (i16 == 0 ? 0 : this.f419515d);
    }

    public final CharSequence e() {
        CharSequence text = this.f419513b.getText();
        kotlin.jvm.internal.o.f(text, "layout.text");
        return text;
    }

    public final void f(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        int i16 = this.f419515d;
        if (i16 != 0) {
            canvas.translate(0.0f, i16);
        }
        this.f419513b.draw(canvas);
        if (i16 != 0) {
            canvas.translate(0.0f, (-1) * i16);
        }
    }
}
