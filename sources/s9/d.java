package s9;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes12.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final c f354031a;

    /* renamed from: b, reason: collision with root package name */
    public final View f354032b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f354033c;

    /* renamed from: d, reason: collision with root package name */
    public i f354034d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f354035e;

    /* JADX WARN: Multi-variable type inference failed */
    public d(c cVar) {
        this.f354031a = cVar;
        View view = (View) cVar;
        this.f354032b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f354033c = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.graphics.Canvas r10) {
        /*
            r9 = this;
            s9.i r0 = r9.f354034d
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L17
            float r0 = r0.f354042c
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = r1
            goto L18
        L17:
            r0 = r2
        L18:
            r0 = r0 ^ r2
            android.graphics.Paint r8 = r9.f354033c
            s9.c r3 = r9.f354031a
            android.view.View r4 = r9.f354032b
            if (r0 == 0) goto L45
            r3.b(r10)
            int r0 = r8.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L30
            r0 = r2
            goto L31
        L30:
            r0 = r1
        L31:
            if (r0 == 0) goto L68
            r0 = 0
            r5 = 0
            int r3 = r4.getWidth()
            float r6 = (float) r3
            int r3 = r4.getHeight()
            float r7 = (float) r3
            r3 = r10
            r4 = r0
            r3.drawRect(r4, r5, r6, r7, r8)
            goto L68
        L45:
            r3.b(r10)
            int r0 = r8.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L54
            r0 = r2
            goto L55
        L54:
            r0 = r1
        L55:
            if (r0 == 0) goto L68
            r0 = 0
            r5 = 0
            int r3 = r4.getWidth()
            float r6 = (float) r3
            int r3 = r4.getHeight()
            float r7 = (float) r3
            r3 = r10
            r4 = r0
            r3.drawRect(r4, r5, r6, r7, r8)
        L68:
            android.graphics.drawable.Drawable r0 = r9.f354035e
            if (r0 == 0) goto L71
            s9.i r3 = r9.f354034d
            if (r3 == 0) goto L71
            r1 = r2
        L71:
            if (r1 == 0) goto L9c
            android.graphics.Rect r0 = r0.getBounds()
            s9.i r1 = r9.f354034d
            float r1 = r1.f354040a
            int r2 = r0.width()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r1 = r1 - r2
            s9.i r2 = r9.f354034d
            float r2 = r2.f354041b
            int r0 = r0.height()
            float r0 = (float) r0
            float r0 = r0 / r3
            float r2 = r2 - r0
            r10.translate(r1, r2)
            android.graphics.drawable.Drawable r0 = r9.f354035e
            r0.draw(r10)
            float r0 = -r1
            float r1 = -r2
            r10.translate(r0, r1)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.d.a(android.graphics.Canvas):void");
    }

    public int b() {
        return this.f354033c.getColor();
    }

    public i c() {
        i iVar = this.f354034d;
        if (iVar == null) {
            return null;
        }
        i iVar2 = new i(iVar);
        if (iVar2.f354042c == Float.MAX_VALUE) {
            float f16 = iVar2.f354040a;
            float f17 = iVar2.f354041b;
            View view = this.f354032b;
            iVar2.f354042c = w9.a.a(f16, f17, 0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        return iVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d() {
        /*
            r4 = this;
            s9.c r0 = r4.f354031a
            boolean r0 = r0.c()
            r1 = 0
            if (r0 == 0) goto L24
            s9.i r0 = r4.f354034d
            r2 = 1
            if (r0 == 0) goto L1f
            float r0 = r0.f354042c
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L19
            r0 = r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 == 0) goto L1d
            goto L1f
        L1d:
            r0 = r1
            goto L20
        L1f:
            r0 = r2
        L20:
            r0 = r0 ^ r2
            if (r0 != 0) goto L24
            r1 = r2
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.d.d():boolean");
    }

    public void e(Drawable drawable) {
        this.f354035e = drawable;
        this.f354032b.invalidate();
    }

    public void f(int i16) {
        this.f354033c.setColor(i16);
        this.f354032b.invalidate();
    }

    public void g(i iVar) {
        View view = this.f354032b;
        if (iVar == null) {
            this.f354034d = null;
        } else {
            i iVar2 = this.f354034d;
            if (iVar2 == null) {
                this.f354034d = new i(iVar);
            } else {
                float f16 = iVar.f354040a;
                float f17 = iVar.f354041b;
                float f18 = iVar.f354042c;
                iVar2.f354040a = f16;
                iVar2.f354041b = f17;
                iVar2.f354042c = f18;
            }
            if (iVar.f354042c + 1.0E-4f >= w9.a.a(iVar.f354040a, iVar.f354041b, 0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight())) {
                this.f354034d.f354042c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
