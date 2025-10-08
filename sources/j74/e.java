package j74;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.LinkedList;
import o9.i;

/* loaded from: classes3.dex */
public class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public Dialog f278444d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f278445e;

    /* renamed from: f, reason: collision with root package name */
    public View f278446f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f278447g;

    /* renamed from: h, reason: collision with root package name */
    public int f278448h;

    /* renamed from: i, reason: collision with root package name */
    public int f278449i;

    /* renamed from: m, reason: collision with root package name */
    public final View f278450m;

    /* renamed from: n, reason: collision with root package name */
    public ViewTreeObserver f278451n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f278452o;

    /* renamed from: p, reason: collision with root package name */
    public BottomSheetBehavior f278453p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f278454q;

    /* renamed from: r, reason: collision with root package name */
    public View f278455r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f278456s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f278457t;

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f278458u = new LinkedList();

    public e(Context context) {
        this.f278447g = false;
        this.f278452o = false;
        this.f278445e = context;
        this.f278452o = false;
        if (context instanceof Activity) {
            this.f278450m = ((ViewGroup) ((Activity) context).getWindow().getDecorView()).findViewById(R.id.content);
        }
        this.f278444d = new i(context, com.tencent.mm.R.style.do_res_0x7f1100fe);
        View viewInflate = View.inflate(context, com.tencent.mm.R.layout.d0z, null);
        this.f278446f = viewInflate;
        this.f278456s = (ViewGroup) viewInflate.findViewById(com.tencent.mm.R.id.av5);
        this.f278457t = (ViewGroup) this.f278446f.findViewById(com.tencent.mm.R.id.avd);
        this.f278454q = (LinearLayout) this.f278446f.findViewById(com.tencent.mm.R.id.f40154av3);
        this.f278455r = this.f278446f.findViewById(com.tencent.mm.R.id.b5t);
        this.f278454q.setOnClickListener(new a(this));
        this.f278447g = a();
        this.f278444d.requestWindowFeature(1);
        this.f278444d.setContentView(this.f278446f);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f278446f.getParent());
        this.f278453p = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.B(3);
        }
        this.f278444d.setOnDismissListener(new b(this));
    }

    public final boolean a() {
        return this.f278445e.getResources().getConfiguration().orientation == 2;
    }

    public void b() {
        Dialog dialog = this.f278444d;
        if (dialog != null) {
            Context context = this.f278445e;
            if (!(context instanceof Activity)) {
                dialog.dismiss();
            } else if (context != null && !((Activity) context).isFinishing() && !((Activity) context).isDestroyed()) {
                this.f278444d.dismiss();
            }
            BottomSheetBehavior bottomSheetBehavior = this.f278453p;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = true;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Dialog dialog = this.f278444d;
        if (dialog != null && dialog.isShowing()) {
            View view = this.f278450m;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                b();
                return;
            }
            Dialog dialog2 = this.f278444d;
            if (dialog2 != null && dialog2.isShowing()) {
                if (this.f278447g == a()) {
                    int i16 = this.f278448h;
                    Context context = this.f278445e;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        if (this.f278449i != this.f278456s.getHeight()) {
                            this.f278449i = this.f278456s.getHeight();
                            int width = this.f278456s.getWidth();
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f278457t.getLayoutParams();
                            layoutParams.height = this.f278449i;
                            layoutParams.width = width;
                            layoutParams.gravity = 85;
                            this.f278457t.setLayoutParams(layoutParams);
                            return;
                        }
                        return;
                    }
                }
                b();
            }
        }
    }
}
