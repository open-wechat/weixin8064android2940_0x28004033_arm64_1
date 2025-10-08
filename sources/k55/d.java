package k55;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class d extends View {
    public static final /* synthetic */ int A = 0;

    /* renamed from: d, reason: collision with root package name */
    public final k0 f286422d;

    /* renamed from: e, reason: collision with root package name */
    public final PopupWindow f286423e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f286424f;

    /* renamed from: g, reason: collision with root package name */
    public final int f286425g;

    /* renamed from: h, reason: collision with root package name */
    public final int f286426h;

    /* renamed from: i, reason: collision with root package name */
    public final int f286427i;

    /* renamed from: m, reason: collision with root package name */
    public Path f286428m;

    /* renamed from: n, reason: collision with root package name */
    public Point f286429n;

    /* renamed from: o, reason: collision with root package name */
    public Point f286430o;

    /* renamed from: p, reason: collision with root package name */
    public Point f286431p;

    /* renamed from: q, reason: collision with root package name */
    public Point f286432q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f286433r;

    /* renamed from: s, reason: collision with root package name */
    public int f286434s;

    /* renamed from: t, reason: collision with root package name */
    public int f286435t;

    /* renamed from: u, reason: collision with root package name */
    public final int[] f286436u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f286437v;

    /* renamed from: w, reason: collision with root package name */
    public int f286438w;

    /* renamed from: x, reason: collision with root package name */
    public int f286439x;

    /* renamed from: y, reason: collision with root package name */
    public final int f286440y;

    /* renamed from: z, reason: collision with root package name */
    public final int f286441z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k0 helper, Context context) {
        super(context);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f286422d = helper;
        int i16 = helper.f286486v / 2;
        this.f286425g = i16;
        int i17 = i16 * 2;
        this.f286426h = i17;
        int iA = lk.a(helper.f286471g, 9);
        this.f286427i = iA;
        this.f286428m = new Path();
        this.f286429n = new Point(i16, 0);
        double d16 = 1;
        double d17 = 2;
        double d18 = i16;
        this.f286430o = new Point((int) ((d16 - (Math.sqrt(2.0d) / d17)) * d18), (int) ((Math.sqrt(2.0d) / d17) * d18));
        this.f286431p = new Point((int) ((d16 + (Math.sqrt(2.0d) / d17)) * d18), (int) ((Math.sqrt(2.0d) / d17) * d18));
        this.f286432q = new Point(i16, (int) (Math.sqrt(2.0d) * d18));
        c cVar = new c(this);
        this.f286436u = new int[2];
        this.f286437v = new int[2];
        this.f286440y = 1;
        this.f286441z = 2;
        Paint paint = new Paint(1);
        this.f286424f = paint;
        paint.setColor(helper.f286485u);
        PopupWindow popupWindow = new PopupWindow(this);
        this.f286423e = popupWindow;
        popupWindow.setClippingEnabled(false);
        popupWindow.setWidth(i17 + (iA * 2));
        popupWindow.setHeight(i17 + (iA / 2));
        invalidate();
        setOnClickListener(cVar);
    }

    private final void setVisible(boolean z16) {
        View contentView = this.f286423e.getContentView();
        int i16 = z16 ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/ui/widget/edittext/InsertHandle", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/ui/widget/edittext/InsertHandle", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void a(int i16, int i17) {
        this.f286434s = i16;
        this.f286435t = i17;
        kk.a("EditHelper.InsertHandle", "showOrUpdate() called with: x = " + i16 + ", y = " + i17, new Object[0]);
        PopupWindow popupWindow = this.f286423e;
        if (popupWindow.isShowing()) {
            popupWindow.update(i16, i17, -1, -1);
        } else {
            popupWindow.showAtLocation(this.f286422d.f286472h, 0, i16, i17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02bb  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Type inference failed for: r5v87 */
    /* JADX WARN: Type inference failed for: r5v93 */
    /* JADX WARN: Type inference failed for: r5v94 */
    /* JADX WARN: Type inference failed for: r5v95 */
    /* JADX WARN: Type inference failed for: r5v97 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k55.d.b(android.view.MotionEvent):void");
    }

    public final int getExtraX() {
        return (this.f286436u[0] - this.f286427i) + this.f286422d.f286472h.getPaddingLeft() + 2;
    }

    public final int getExtraY() {
        int i16 = this.f286436u[1];
        k0 k0Var = this.f286422d;
        return (i16 + k0Var.f286472h.getPaddingTop()) - k0Var.f286472h.getScrollY();
    }

    public final int getINSERTION() {
        return 0;
    }

    public final Path getMPath() {
        return this.f286428m;
    }

    public final Point getMPointR() {
        return this.f286432q;
    }

    public final Point getMPointT1() {
        return this.f286429n;
    }

    public final Point getMPointT2() {
        return this.f286430o;
    }

    public final Point getMPointT3() {
        return this.f286431p;
    }

    public final PopupWindow getMWindow() {
        return this.f286423e;
    }

    public final int getMagnifierHandleTrigger() {
        return 0;
    }

    public final int getSELECTION_END() {
        return this.f286441z;
    }

    public final int getSELECTION_START() {
        return this.f286440y;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
        this.f286428m.reset();
        Path path = this.f286428m;
        Point point = this.f286429n;
        path.moveTo(point.x, point.y);
        Path path2 = this.f286428m;
        Point point2 = this.f286430o;
        path2.lineTo(point2.x, point2.y);
        Path path3 = this.f286428m;
        Point point3 = this.f286431p;
        path3.lineTo(point3.x, point3.y);
        Path path4 = this.f286428m;
        Point point4 = this.f286429n;
        path4.lineTo(point4.x, point4.y);
        Path path5 = this.f286428m;
        Paint paint = this.f286424f;
        canvas.drawPath(path5, paint);
        Point point5 = this.f286432q;
        canvas.drawCircle(point5.x, point5.y, this.f286425g, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k55.d.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setMPath(Path path) {
        kotlin.jvm.internal.o.g(path, "<set-?>");
        this.f286428m = path;
    }

    public final void setMPointR(Point point) {
        kotlin.jvm.internal.o.g(point, "<set-?>");
        this.f286432q = point;
    }

    public final void setMPointT1(Point point) {
        kotlin.jvm.internal.o.g(point, "<set-?>");
        this.f286429n = point;
    }

    public final void setMPointT2(Point point) {
        kotlin.jvm.internal.o.g(point, "<set-?>");
        this.f286430o = point;
    }

    public final void setMPointT3(Point point) {
        kotlin.jvm.internal.o.g(point, "<set-?>");
        this.f286431p = point;
    }

    public final void setMoving(boolean z16) {
        this.f286433r = z16;
    }
}
