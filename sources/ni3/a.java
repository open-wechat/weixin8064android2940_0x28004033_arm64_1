package ni3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a extends View {

    /* renamed from: d */
    public boolean f311575d;

    /* renamed from: e */
    public final Paint f311576e;

    /* renamed from: f */
    public int f311577f;

    /* renamed from: g */
    public final float f311578g;

    /* renamed from: h */
    public boolean f311579h;

    /* renamed from: i */
    public float f311580i;

    /* renamed from: m */
    public Bitmap f311581m;

    /* renamed from: n */
    public int f311582n;

    /* renamed from: o */
    public int f311583o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, boolean z16) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f311575d = z16;
        Paint paint = new Paint(1);
        this.f311576e = paint;
        this.f311577f = is4.a.b(context, 7);
        this.f311578g = is4.a.b(context, 2);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public final boolean getSlimWidth() {
        return this.f311575d;
    }

    public final int getType() {
        return this.f311583o;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r8) {
        /*
            r7 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.o.g(r8, r0)
            r0 = 0
            r8.drawColor(r0)
            android.graphics.Paint r1 = r7.f311576e
            r2 = -1
            r1.setColor(r2)
            int r2 = r7.getWidth()
            float r3 = r7.f311580i
            int r3 = (int) r3
            r4 = 2
            int r3 = r3 * r4
            int r2 = r2 - r3
            boolean r3 = r7.f311579h
            if (r3 != 0) goto L22
            float r3 = r7.f311578g
            int r3 = (int) r3
            int r3 = r3 * r4
            int r2 = r2 - r3
        L22:
            int r3 = r7.getWidth()
            float r3 = (float) r3
            r5 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r5
            int r6 = r7.getWidth()
            float r6 = (float) r6
            float r6 = r6 / r5
            float r2 = (float) r2
            float r2 = r2 / r5
            r8.drawCircle(r3, r6, r2, r1)
            android.graphics.Bitmap r2 = r7.f311581m
            if (r2 == 0) goto L76
            if (r2 == 0) goto L42
            boolean r2 = r2.isRecycled()
            if (r2 != 0) goto L42
            r0 = 1
        L42:
            if (r0 == 0) goto L76
            int r0 = r7.f311577f
            float r0 = (float) r0
            float r0 = r0 * r5
            android.graphics.Bitmap r2 = r7.f311581m
            kotlin.jvm.internal.o.d(r2)
            int r2 = r2.getWidth()
            float r2 = (float) r2
            float r0 = r0 / r2
            android.graphics.Bitmap r2 = r7.f311581m
            r3 = 0
            android.graphics.Bitmap r0 = com.tencent.mm.sdk.platformtools.x.v0(r2, r3, r0, r0)
            r7.f311581m = r0
            int r0 = r7.getWidth()
            android.graphics.Bitmap r2 = r7.f311581m
            kotlin.jvm.internal.o.d(r2)
            int r2 = r2.getWidth()
            int r0 = r0 - r2
            float r0 = (float) r0
            float r2 = (float) r4
            float r0 = r0 / r2
            android.graphics.Bitmap r2 = r7.f311581m
            kotlin.jvm.internal.o.d(r2)
            r8.drawBitmap(r2, r0, r0, r1)
            goto La5
        L76:
            int r0 = r7.f311582n
            if (r0 == 0) goto La5
            r1.setColor(r0)
            boolean r0 = r7.f311575d
            if (r0 == 0) goto L93
            int r0 = r7.getWidth()
            android.content.Context r2 = r7.getContext()
            r3 = 8
            int r2 = is4.a.b(r2, r3)
            int r0 = r0 - r2
            int r0 = r0 / r4
            r7.f311577f = r0
        L93:
            int r0 = r7.getWidth()
            float r0 = (float) r0
            float r0 = r0 / r5
            int r2 = r7.getWidth()
            float r2 = (float) r2
            float r2 = r2 / r5
            int r3 = r7.f311577f
            float r3 = (float) r3
            r8.drawCircle(r0, r2, r3, r1)
        La5:
            super.onDraw(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ni3.a.onDraw(android.graphics.Canvas):void");
    }

    public final void setBgPadding(int i16) {
        this.f311580i = is4.a.b(getContext(), i16);
    }

    public final void setBitmap(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        this.f311581m = bitmap;
    }

    public final void setDrawColor(int i16) {
        this.f311582n = i16;
    }

    public final void setHasSelected(boolean z16) {
        if (this.f311579h != z16) {
            this.f311579h = z16;
            invalidate();
        }
    }

    public final void setSlimWidth(boolean z16) {
        this.f311575d = z16;
    }

    public final void setType(int i16) {
        this.f311583o = i16;
    }
}
