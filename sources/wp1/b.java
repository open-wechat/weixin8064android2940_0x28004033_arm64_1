package wp1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes13.dex */
public class b extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f394152d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f394153e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f394154f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f394155g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f394156h;

    /* renamed from: i, reason: collision with root package name */
    public final int f394157i;

    /* renamed from: m, reason: collision with root package name */
    public final int f394158m;

    /* renamed from: n, reason: collision with root package name */
    public final int f394159n;

    /* renamed from: o, reason: collision with root package name */
    public final int f394160o;

    /* renamed from: p, reason: collision with root package name */
    public final int f394161p;

    /* renamed from: q, reason: collision with root package name */
    public final int f394162q;

    /* renamed from: r, reason: collision with root package name */
    public final a f394163r;

    public b(Context context, int i16, int i17, int i18, int i19, a aVar) {
        super(context);
        this.f394162q = 2;
        this.f394162q = i16;
        this.f394158m = i17;
        this.f394159n = i18;
        int i26 = (i17 * 2) / 5;
        this.f394157i = i26;
        this.f394160o = i26;
        this.f394161p = (i26 * 3) / 4;
        Paint paint = new Paint(1);
        this.f394152d = paint;
        paint.setColor(i19);
        this.f394163r = aVar;
        this.f394153e = new RectF(i26, i17, (i26 * 2) + i26, (i26 * 2) + i17);
        this.f394154f = new RectF(r0 - i26, i17, r0 + i26, (i26 * 2) + i17);
        this.f394155g = new RectF(i26, i17, (i26 * 2) + i26, (i26 * 2) + i17);
        this.f394156h = new RectF(i26 + i18, i17, i18 + i26 + (i26 * 2), i17 + (i26 * 2));
    }

    public int getOffsetForCursorMid() {
        return this.f394160o + this.f394157i + 1;
    }

    public int getType() {
        return this.f394162q;
    }

    public int getViewHeight() {
        return this.f394158m + (this.f394157i * 2) + this.f394160o;
    }

    public int getViewPadding() {
        return this.f394160o;
    }

    public int getViewWidth() {
        int i16 = this.f394157i;
        int i17 = this.f394160o;
        int i18 = this.f394162q;
        if (i18 == 3 || i18 == 4) {
            return i17 + i16 + this.f394161p;
        }
        return this.f394159n + ((i17 + i16) * 2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i16 = this.f394159n;
        int i17 = this.f394160o;
        int i18 = this.f394157i;
        int i19 = this.f394158m;
        Paint paint = this.f394152d;
        int i26 = this.f394162q;
        if (i26 == 2) {
            canvas.drawRect(i17 + i18, 0.0f, i17 + i18 + i16, i19 + (i18 * 2), paint);
            canvas.drawArc(this.f394155g, 90.0f, 180.0f, true, paint);
            canvas.drawArc(this.f394156h, 270.0f, 180.0f, true, paint);
            return;
        }
        int i27 = this.f394161p;
        if (i26 == 3) {
            canvas.drawRect(((i17 + i18) + i27) - i16, 0.0f, i17 + i18 + i27, i19, paint);
            canvas.drawArc(this.f394153e, 90.0f, 180.0f, true, paint);
            canvas.drawRect(i17 + i18, i19, i17 + i18 + i27, i19 + (i18 * 2), paint);
        } else {
            if (i26 != 4) {
                return;
            }
            canvas.drawRect(0.0f, 0.0f, i16, i19, paint);
            canvas.drawRect(0.0f, i19, i27, i19 + (i18 * 2), paint);
            canvas.drawArc(this.f394154f, 270.0f, 180.0f, true, paint);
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
        throw new UnsupportedOperationException("Method not decompiled: wp1.b.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
