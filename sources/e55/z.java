package e55;

import android.view.ViewTreeObserver;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class z implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: g, reason: collision with root package name */
    public int f218919g;

    /* renamed from: h, reason: collision with root package name */
    public int f218920h;

    /* renamed from: i, reason: collision with root package name */
    public int f218921i;

    /* renamed from: m, reason: collision with root package name */
    public int f218922m;

    /* renamed from: n, reason: collision with root package name */
    public int f218923n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f218924o;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e0 f218926q;

    /* renamed from: d, reason: collision with root package name */
    public final d0[] f218916d = new d0[7];

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f218917e = new boolean[7];

    /* renamed from: f, reason: collision with root package name */
    public boolean f218918f = true;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f218925p = new int[2];

    public z(e0 e0Var, k kVar) {
        this.f218926q = e0Var;
    }

    public void a(d0 d0Var, boolean z16) {
        if (this.f218923n == 0) {
            c();
            this.f218926q.U.getViewTreeObserver().addOnPreDrawListener(this);
        }
        int i16 = -1;
        int i17 = 0;
        while (true) {
            d0[] d0VarArr = this.f218916d;
            if (i17 >= 7) {
                d0VarArr[i16] = d0Var;
                this.f218917e[i16] = z16;
                this.f218923n++;
                return;
            } else {
                d0 d0Var2 = d0VarArr[i17];
                if (d0Var2 == d0Var) {
                    return;
                }
                if (i16 < 0 && d0Var2 == null) {
                    i16 = i17;
                }
                i17++;
            }
        }
    }

    public void b(d0 d0Var) {
        int i16 = 0;
        while (true) {
            if (i16 >= 7) {
                break;
            }
            d0[] d0VarArr = this.f218916d;
            if (d0VarArr[i16] == d0Var) {
                d0VarArr[i16] = null;
                this.f218923n--;
                break;
            }
            i16++;
        }
        if (this.f218923n == 0) {
            this.f218926q.U.getViewTreeObserver().removeOnPreDrawListener(this);
        }
    }

    public final void c() {
        e0 e0Var = this.f218926q;
        CustomTextView customTextView = e0Var.U;
        int[] iArr = this.f218925p;
        customTextView.getLocationInWindow(iArr);
        int i16 = iArr[0];
        this.f218918f = (i16 == this.f218919g && iArr[1] == this.f218920h) ? false : true;
        this.f218919g = i16;
        this.f218920h = iArr[1];
        e0Var.U.getLocationOnScreen(iArr);
        this.f218921i = iArr[0];
        this.f218922m = iArr[1];
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        d0 d0Var;
        c();
        for (int i16 = 0; i16 < 7; i16++) {
            boolean z16 = this.f218918f;
            if ((z16 || this.f218924o || this.f218917e[i16]) && (d0Var = this.f218916d[i16]) != null) {
                d0Var.a(this.f218919g, this.f218920h, z16, this.f218924o);
            }
        }
        this.f218924o = false;
        return true;
    }
}
