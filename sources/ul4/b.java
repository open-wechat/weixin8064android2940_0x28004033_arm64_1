package ul4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes13.dex */
public class b extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f374052d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f374053e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f374054f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f374055g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f374056h;

    /* renamed from: i, reason: collision with root package name */
    public final int f374057i;

    /* renamed from: m, reason: collision with root package name */
    public final int f374058m;

    /* renamed from: n, reason: collision with root package name */
    public final int f374059n;

    /* renamed from: o, reason: collision with root package name */
    public final int f374060o;

    /* renamed from: p, reason: collision with root package name */
    public final int f374061p;

    /* renamed from: q, reason: collision with root package name */
    public final int f374062q;

    /* renamed from: r, reason: collision with root package name */
    public final a f374063r;

    public b(Context context, int i16, int i17, int i18, int i19, a aVar) {
        super(context);
        this.f374062q = 2;
        this.f374062q = i16;
        this.f374058m = i17;
        this.f374059n = i18;
        int i26 = (i17 * 2) / 5;
        this.f374057i = i26;
        this.f374060o = i26;
        this.f374061p = (i26 * 3) / 4;
        Paint paint = new Paint(1);
        this.f374052d = paint;
        paint.setColor(i19);
        this.f374063r = aVar;
        this.f374053e = new RectF(i26, i17, (i26 * 2) + i26, (i26 * 2) + i17);
        this.f374054f = new RectF(r0 - i26, i17, r0 + i26, (i26 * 2) + i17);
        this.f374055g = new RectF(i26, i17, (i26 * 2) + i26, (i26 * 2) + i17);
        this.f374056h = new RectF(i26 + i18, i17, i18 + i26 + (i26 * 2), i17 + (i26 * 2));
    }

    public int getOffsetForCursorMid() {
        return this.f374060o + this.f374057i + 1;
    }

    public int getType() {
        return this.f374062q;
    }

    public int getViewHeight() {
        return this.f374058m + (this.f374057i * 2) + this.f374060o;
    }

    public int getViewPadding() {
        return this.f374060o;
    }

    public int getViewWidth() {
        int i16 = this.f374057i;
        int i17 = this.f374060o;
        int i18 = this.f374062q;
        if (i18 == 3 || i18 == 4) {
            return i17 + i16 + this.f374061p;
        }
        return this.f374059n + ((i17 + i16) * 2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i16 = this.f374059n;
        int i17 = this.f374060o;
        int i18 = this.f374057i;
        int i19 = this.f374058m;
        Paint paint = this.f374052d;
        int i26 = this.f374062q;
        if (i26 == 2) {
            canvas.drawRect(i17 + i18, 0.0f, i17 + i18 + i16, i19 + (i18 * 2), paint);
            canvas.drawArc(this.f374055g, 90.0f, 180.0f, true, paint);
            canvas.drawArc(this.f374056h, 270.0f, 180.0f, true, paint);
            return;
        }
        int i27 = this.f374061p;
        if (i26 == 3) {
            canvas.drawRect(((i17 + i18) + i27) - i16, 0.0f, i17 + i18 + i27, i19, paint);
            canvas.drawArc(this.f374053e, 90.0f, 180.0f, true, paint);
            canvas.drawRect(i17 + i18, i19, i17 + i18 + i27, i19 + (i18 * 2), paint);
        } else {
            if (i26 != 4) {
                return;
            }
            canvas.drawRect(0.0f, 0.0f, i16, i19, paint);
            canvas.drawRect(0.0f, i19, i27, i19 + (i18 * 2), paint);
            canvas.drawArc(this.f374054f, 270.0f, 180.0f, true, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ul4.b.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
