package l0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import g4.o1;
import g4.y0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f294868a;

    /* renamed from: b, reason: collision with root package name */
    public final r f294869b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f294870c;

    /* renamed from: d, reason: collision with root package name */
    public final int f294871d;

    /* renamed from: e, reason: collision with root package name */
    public final int f294872e;

    /* renamed from: f, reason: collision with root package name */
    public View f294873f;

    /* renamed from: g, reason: collision with root package name */
    public int f294874g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f294875h;

    /* renamed from: i, reason: collision with root package name */
    public f0 f294876i;

    /* renamed from: j, reason: collision with root package name */
    public c0 f294877j;

    /* renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f294878k;

    /* renamed from: l, reason: collision with root package name */
    public final PopupWindow.OnDismissListener f294879l;

    public e0(Context context, r rVar, View view, boolean z16, int i16) {
        this(context, rVar, view, z16, i16, 0);
    }

    public c0 a() {
        if (this.f294877j == null) {
            Context context = this.f294868a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            c0 lVar = Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.f36785kk) ? new l(this.f294868a, this.f294873f, this.f294871d, this.f294872e, this.f294870c) : new n0(this.f294868a, this.f294869b, this.f294873f, this.f294871d, this.f294872e, this.f294870c);
            lVar.k(this.f294869b);
            lVar.q(this.f294879l);
            lVar.m(this.f294873f);
            lVar.g(this.f294876i);
            lVar.n(this.f294875h);
            lVar.o(this.f294874g);
            this.f294877j = lVar;
        }
        return this.f294877j;
    }

    public boolean b() {
        c0 c0Var = this.f294877j;
        return c0Var != null && c0Var.isShowing();
    }

    public void c() {
        this.f294877j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f294878k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i16, int i17, boolean z16, boolean z17) {
        c0 c0VarA = a();
        c0VarA.r(z17);
        if (z16) {
            int i18 = this.f294874g;
            View view = this.f294873f;
            WeakHashMap weakHashMap = o1.f235921a;
            if ((Gravity.getAbsoluteGravity(i18, y0.d(view)) & 7) == 5) {
                i16 -= this.f294873f.getWidth();
            }
            c0VarA.p(i16);
            c0VarA.s(i17);
            int i19 = (int) ((this.f294868a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c0VarA.f294855d = new Rect(i16 - i19, i17 - i19, i16 + i19, i17 + i19);
        }
        c0VarA.show();
    }

    public e0(Context context, r rVar, View view, boolean z16, int i16, int i17) {
        this.f294874g = 8388611;
        this.f294879l = new d0(this);
        this.f294868a = context;
        this.f294869b = rVar;
        this.f294873f = view;
        this.f294870c = z16;
        this.f294871d = i16;
        this.f294872e = i17;
    }
}
