package k55;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.lk;

/* loaded from: classes12.dex */
public final class b extends View {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f286404u = 0;

    /* renamed from: d, reason: collision with root package name */
    public final k0 f286405d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f286406e;

    /* renamed from: f, reason: collision with root package name */
    public final PopupWindow f286407f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f286408g;

    /* renamed from: h, reason: collision with root package name */
    public final int f286409h;

    /* renamed from: i, reason: collision with root package name */
    public final int f286410i;

    /* renamed from: m, reason: collision with root package name */
    public final int f286411m;

    /* renamed from: n, reason: collision with root package name */
    public final int f286412n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f286413o;

    /* renamed from: p, reason: collision with root package name */
    public int f286414p;

    /* renamed from: q, reason: collision with root package name */
    public int f286415q;

    /* renamed from: r, reason: collision with root package name */
    public int f286416r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f286417s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f286418t;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k0 selectableEditTextHelper, boolean z16) {
        super(selectableEditTextHelper.f286471g);
        kotlin.jvm.internal.o.g(selectableEditTextHelper, "selectableEditTextHelper");
        this.f286405d = selectableEditTextHelper;
        this.f286412n = 25;
        this.f286417s = new int[2];
        this.f286418t = new int[2];
        this.f286406e = z16;
        Paint paint = new Paint(1);
        this.f286408g = paint;
        paint.setColor(selectableEditTextHelper.f286485u);
        int i16 = selectableEditTextHelper.f286486v / 2;
        this.f286409h = i16;
        int i17 = i16 * 2;
        this.f286410i = i17;
        int i18 = i16 * 2;
        this.f286411m = i18;
        PopupWindow popupWindow = new PopupWindow(this);
        this.f286407f = popupWindow;
        popupWindow.setClippingEnabled(false);
        popupWindow.setWidth(i17 + (25 * 2));
        popupWindow.setHeight(i18 + (25 / 2));
        invalidate();
    }

    public final int a(int i16, Layout layout) {
        int lineBottom = layout.getLineBottom(layout.getLineForOffset(i16)) + getExtraY();
        int[] iArr = this.f286418t;
        int i17 = iArr[1];
        k0 k0Var = this.f286405d;
        int height = (i17 + k0Var.f286472h.getHeight()) - k0Var.f286472h.getPaddingBottom();
        if (lineBottom > height) {
            lineBottom = height;
        }
        int i18 = iArr[1];
        return lineBottom < i18 ? i18 : lineBottom;
    }

    public final void b(int i16, int i17) {
        k0 k0Var = this.f286405d;
        TextView textView = k0Var.f286472h;
        int[] iArr = this.f286418t;
        textView.getLocationInWindow(iArr);
        int extraX = (i16 - (this.f286406e ? this.f286410i : 0)) + getExtraX();
        int extraY = i17 + getExtraY();
        int i18 = iArr[1];
        if (extraY >= i18 && extraY <= ((i18 + k0Var.f286472h.getHeight()) - k0Var.f286472h.getPaddingBottom()) + lk.a(k0Var.f286471g, 5)) {
            c(extraX, extraY);
        }
    }

    public final void c(int i16, int i17) {
        PopupWindow popupWindow = this.f286407f;
        try {
            if (popupWindow.isShowing()) {
                popupWindow.update(i16, i17, -1, -1);
            } else {
                popupWindow.showAtLocation(this.f286405d.f286472h, 0, i16, i17);
            }
        } catch (Exception e16) {
            kk.b("SelectableEditTextHelper", "cursor error!: %s.", e16.getMessage());
        }
    }

    public final void d() {
        k0 k0Var = this.f286405d;
        k0Var.f286472h.getLocationInWindow(this.f286418t);
        Layout layout = k0Var.f286472h.getLayout();
        if (this.f286406e) {
            int i16 = k0Var.f286470f.f286520a;
            kotlin.jvm.internal.o.d(layout);
            c((((int) layout.getPrimaryHorizontal(k0Var.f286470f.f286520a)) - this.f286410i) + getExtraX(), a(i16, layout));
            return;
        }
        int i17 = k0Var.f286470f.f286521b;
        kotlin.jvm.internal.o.d(layout);
        c(((int) layout.getPrimaryHorizontal(k0Var.f286470f.f286521b)) + getExtraX(), a(i17, layout));
    }

    public final int getExtraX() {
        return (this.f286418t[0] - this.f286412n) + this.f286405d.f286472h.getPaddingLeft();
    }

    public final int getExtraY() {
        int i16 = this.f286418t[1];
        k0 k0Var = this.f286405d;
        return (i16 + k0Var.f286472h.getPaddingTop()) - k0Var.f286472h.getScrollY();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        int i16 = this.f286409h;
        int i17 = this.f286412n;
        Paint paint = this.f286408g;
        canvas.drawCircle(i16 + i17, i16, i16, paint);
        if (this.f286406e) {
            canvas.drawRect(i16 + i17, 0.0f, (i16 * 2) + i17, i16, paint);
        } else {
            canvas.drawRect(i17, 0.0f, i17 + i16, i16, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k55.b.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setLeft(boolean z16) {
        this.f286406e = z16;
    }

    public final void setMoving(boolean z16) {
        this.f286413o = z16;
    }
}
