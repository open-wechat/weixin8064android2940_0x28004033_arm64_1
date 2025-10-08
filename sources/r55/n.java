package r55;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class n extends View {

    /* renamed from: d */
    public final PopupWindow f342637d;

    /* renamed from: e */
    public final Paint f342638e;

    /* renamed from: f */
    public final int f342639f;

    /* renamed from: g */
    public final int f342640g;

    /* renamed from: h */
    public final int f342641h;

    /* renamed from: i */
    public final int f342642i;

    /* renamed from: m */
    public boolean f342643m;

    /* renamed from: n */
    public int f342644n;

    /* renamed from: o */
    public int f342645o;

    /* renamed from: p */
    public int f342646p;

    /* renamed from: q */
    public final int[] f342647q;

    /* renamed from: r */
    public final Rect f342648r;

    /* renamed from: s */
    public final Point f342649s;

    /* renamed from: t */
    public boolean f342650t;

    /* renamed from: u */
    public final int[] f342651u;

    /* renamed from: v */
    public final /* synthetic */ t f342652v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar, boolean z16) {
        super(tVar.f342663e);
        this.f342652v = tVar;
        int i16 = tVar.f342680v / 2;
        this.f342639f = i16;
        int i17 = i16 * 2;
        this.f342640g = i17;
        int i18 = i16 * 2;
        this.f342641h = i18;
        this.f342642i = 20;
        this.f342647q = new int[2];
        this.f342648r = new Rect();
        this.f342649s = new Point();
        this.f342650t = false;
        this.f342651u = new int[2];
        this.f342643m = z16;
        Paint paint = new Paint(1);
        this.f342638e = paint;
        paint.setColor(tVar.f342663e.getResources().getColor(tVar.f342679u));
        PopupWindow popupWindow = new PopupWindow(this);
        this.f342637d = popupWindow;
        popupWindow.setClippingEnabled(false);
        popupWindow.setWidth(i17 + (20 * 3));
        popupWindow.setHeight(i18 + (20 * 2));
    }

    public int a() {
        return (this.f342647q[0] - (this.f342642i * 2)) + this.f342652v.f342664f.getPaddingLeft();
    }

    public int b() {
        return this.f342647q[1] + this.f342652v.f342664f.getPaddingTop();
    }

    public void c(int i16, int i17) throws Resources.NotFoundException {
        t tVar = this.f342652v;
        View view = tVar.f342664f;
        int[] iArr = this.f342647q;
        view.getLocationInWindow(iArr);
        boolean z16 = this.f342643m;
        s sVar = tVar.f342661c;
        int i18 = z16 ? sVar.f342655a : sVar.f342656b;
        int iA = u.a(tVar.f342664f, i16, i17 - iArr[1], i18);
        if (iA != i18) {
            tVar.f342672n = 0;
            tVar.h();
            boolean z17 = this.f342643m;
            if (z17) {
                if (iA > this.f342646p) {
                    n nVar = tVar.f342659a;
                    if (nVar.f342643m) {
                        nVar = tVar.f342660b;
                    }
                    this.f342643m = !z17;
                    invalidate();
                    nVar.f342643m = !nVar.f342643m;
                    nVar.invalidate();
                    int i19 = this.f342646p;
                    this.f342645o = i19;
                    tVar.f342668j = iA - i19 < 1;
                    tVar.i(i19, iA);
                    nVar.d();
                } else {
                    tVar.f342668j = sVar.f342656b - iA < 1;
                    tVar.i(iA, -1);
                }
                d();
                return;
            }
            int i26 = this.f342645o;
            if (iA < i26) {
                n nVar2 = tVar.f342659a;
                if (!nVar2.f342643m) {
                    nVar2 = tVar.f342660b;
                }
                nVar2.f342643m = !nVar2.f342643m;
                nVar2.invalidate();
                this.f342643m = !this.f342643m;
                invalidate();
                int i27 = this.f342645o;
                this.f342646p = i27;
                tVar.f342668j = i27 - iA < 1;
                tVar.i(iA, i27);
                nVar2.d();
            } else {
                tVar.f342668j = iA - i26 < 1;
                tVar.i(i26, iA);
            }
            d();
        }
    }

    public final void d() {
        t tVar = this.f342652v;
        tVar.f342667i = false;
        tVar.f342664f.getLocationInWindow(this.f342647q);
        TextPaint textPaintJ = u.j(tVar.f342664f);
        if (textPaintJ != null) {
            int i16 = (int) textPaintJ.getFontMetrics().descent;
            boolean z16 = this.f342643m;
            PopupWindow popupWindow = this.f342637d;
            if (z16) {
                int iK = (((int) u.k(tVar.f342664f, tVar.f342661c.f342655a)) - this.f342640g) + a();
                View view = tVar.f342664f;
                popupWindow.update(iK, u.b(view, u.d(view, tVar.f342661c.f342655a)) + i16 + b(), -1, -1);
            } else {
                int iK2 = (int) u.k(tVar.f342664f, tVar.f342661c.f342656b);
                View view2 = tVar.f342664f;
                int[] iArrE = e(iK2, u.b(view2, u.d(view2, tVar.f342661c.f342656b)) + i16);
                popupWindow.update(iArrE[0] + this.f342642i + a(), iArrE[1] + b(), -1, -1);
            }
        }
    }

    public final int[] e(int i16, int i17) {
        int[] iArr = new int[2];
        if (i16 == 0) {
            t tVar = this.f342652v;
            if (tVar.f342661c.f342656b > 1) {
                tVar.f342664f.getLocationInWindow(this.f342647q);
                TextPaint textPaintJ = u.j(tVar.f342664f);
                if (textPaintJ != null) {
                    int i18 = (int) textPaintJ.getFontMetrics().descent;
                    int iH = (int) u.h(tVar.f342664f, u.d(tVar.f342664f, tVar.f342661c.f342656b - 1));
                    View view = tVar.f342664f;
                    i17 = i18 + u.b(view, u.d(view, tVar.f342661c.f342656b - 1));
                    i16 = iH;
                }
            }
        }
        iArr[0] = i16;
        iArr[1] = i17;
        return iArr;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iK;
        int iB;
        t tVar = this.f342652v;
        if (tVar.f342665g != null) {
            int i16 = this.f342643m ? tVar.f342661c.f342655a : tVar.f342661c.f342656b;
            TextPaint textPaintJ = u.j(tVar.f342664f);
            View view = tVar.f342664f;
            if (textPaintJ != null) {
                iB = u.b(view, u.d(view, i16)) + ((int) textPaintJ.getFontMetrics().descent);
                iK = (int) u.k(view, i16);
            } else {
                iK = 0;
                iB = 0;
            }
            int[] iArr = this.f342647q;
            view.getLocationInWindow(iArr);
            view.getLocationInWindow(iArr);
            if (!this.f342643m) {
                iB = e(iK, iB)[1];
            }
            int iB2 = iB + b();
            View view2 = tVar.f342664f;
            Point point = this.f342649s;
            Rect rect = this.f342648r;
            if (!view2.getGlobalVisibleRect(rect, point)) {
                kk.a("SelectableTextHelper", "view invisible.", new Object[0]);
                return;
            }
            if (iB2 >= rect.bottom) {
                if (this.f342643m) {
                    kk.a("SelectableTextHelper", "start below bottom, dismiss all.", new Object[0]);
                    tVar.h();
                    tVar.H = true;
                    tVar.I = true;
                    tVar.f();
                    tVar.f342665g.a();
                }
                kk.a("SelectableTextHelper", "cursor invisible.", new Object[0]);
                return;
            }
            if (iB2 <= rect.top) {
                if (!this.f342643m) {
                    kk.a("SelectableTextHelper", "end above top, dismiss all.", new Object[0]);
                    tVar.h();
                    tVar.H = true;
                    tVar.I = true;
                    tVar.f();
                    tVar.f342665g.a();
                }
                kk.a("SelectableTextHelper", "cursor invisible.", new Object[0]);
                return;
            }
        }
        boolean z16 = this.f342643m;
        Paint paint = this.f342638e;
        int i17 = this.f342642i;
        int i18 = this.f342639f;
        if (z16) {
            canvas.drawCircle((i17 * 2) + i18, i18, i18, paint);
            canvas.drawRect((i17 * 2) + i18, 0.0f, (i18 * 2) + (i17 * 2), i18, paint);
        } else {
            canvas.drawCircle(i18 + i17, i18, i18, paint);
            canvas.drawRect(i17, 0.0f, i17 + i18, i18, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0075  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r55.n.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
