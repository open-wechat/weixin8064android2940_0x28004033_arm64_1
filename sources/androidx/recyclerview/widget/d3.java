package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public abstract class d3 {

    /* renamed from: b */
    public RecyclerView f7685b;

    /* renamed from: c */
    public RecyclerView.LayoutManager f7686c;

    /* renamed from: d */
    public boolean f7687d;

    /* renamed from: e */
    public boolean f7688e;

    /* renamed from: f */
    public View f7689f;

    /* renamed from: a */
    public int f7684a = -1;

    /* renamed from: g */
    public final b3 f7690g = new b3(0, 0);

    public PointF a(int i16) {
        Object obj = this.f7686c;
        if (obj instanceof c3) {
            return ((c3) obj).a(i16);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r8, int r9) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.d3.b(int, int):void");
    }

    public abstract void c();

    public abstract void d();

    public abstract void e(View view, e3 e3Var, b3 b3Var);

    public final void f() {
        if (this.f7688e) {
            this.f7688e = false;
            d();
            this.f7685b.f7594y1.f7697a = -1;
            this.f7689f = null;
            this.f7684a = -1;
            this.f7687d = false;
            this.f7686c.onSmoothScrollerStopped(this);
            this.f7686c = null;
            this.f7685b = null;
        }
    }
}
