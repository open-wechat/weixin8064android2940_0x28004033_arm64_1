package vi1;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class d0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f382133d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f382134e;

    /* renamed from: f, reason: collision with root package name */
    public final String f382135f;

    /* renamed from: g, reason: collision with root package name */
    public View f382136g;

    /* renamed from: h, reason: collision with root package name */
    public Dialog f382137h;

    /* renamed from: i, reason: collision with root package name */
    public ViewTreeObserver f382138i;

    /* renamed from: m, reason: collision with root package name */
    public final View f382139m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f382140n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f382141o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f382142p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f382143q;

    /* renamed from: r, reason: collision with root package name */
    public int f382144r;

    /* renamed from: s, reason: collision with root package name */
    public View f382145s;

    /* renamed from: t, reason: collision with root package name */
    public View f382146t;

    /* renamed from: u, reason: collision with root package name */
    public v f382147u;

    /* renamed from: v, reason: collision with root package name */
    public w f382148v;

    public d0(Context mContext, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f382133d = mContext;
        this.f382134e = z16;
        this.f382135f = "LaunchMpBottomSheet";
        if (mContext instanceof Activity) {
            View decorView = ((Activity) mContext).getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.f382139m = ((ViewGroup) decorView).findViewById(R.id.content);
        }
        this.f382137h = new com.tencent.mm.ui.widget.dialog.c(mContext);
        View viewInflate = View.inflate(mContext, com.tencent.mm.R.layout.e8k, null);
        this.f382136g = viewInflate;
        this.f382145s = viewInflate != null ? viewInflate.findViewById(com.tencent.mm.R.id.b0h) : null;
        View view = this.f382136g;
        this.f382146t = view != null ? view.findViewById(com.tencent.mm.R.id.f40186b02) : null;
        View view2 = this.f382136g;
        this.f382140n = view2 != null ? (TextView) view2.findViewById(com.tencent.mm.R.id.f40672sr1) : null;
        View view3 = this.f382136g;
        this.f382141o = view3 != null ? (TextView) view3.findViewById(com.tencent.mm.R.id.sho) : null;
        View view4 = this.f382136g;
        this.f382142p = view4 != null ? (TextView) view4.findViewById(com.tencent.mm.R.id.sht) : null;
        if (i16 == 0) {
            TextView textView = this.f382140n;
            if (textView != null) {
                textView.setText(mContext.getString(com.tencent.mm.R.string.n9e));
            }
            TextView textView2 = this.f382142p;
            if (textView2 != null) {
                textView2.setText(mContext.getString(com.tencent.mm.R.string.n9i));
            }
        } else if (i16 == 1) {
            TextView textView3 = this.f382140n;
            if (textView3 != null) {
                textView3.setText(mContext.getString(com.tencent.mm.R.string.n9f));
            }
            TextView textView4 = this.f382142p;
            if (textView4 != null) {
                textView4.setText(mContext.getString(com.tencent.mm.R.string.n9h));
            }
        } else if (i16 == 2) {
            TextView textView5 = this.f382140n;
            if (textView5 != null) {
                textView5.setText(mContext.getString(com.tencent.mm.R.string.n9c));
            }
            TextView textView6 = this.f382142p;
            if (textView6 != null) {
                textView6.setText(mContext.getString(com.tencent.mm.R.string.n9h));
            }
        } else if (i16 == 3) {
            if (z16) {
                TextView textView7 = this.f382140n;
                if (textView7 != null) {
                    textView7.setText(mContext.getString(com.tencent.mm.R.string.n9v));
                }
                TextView textView8 = this.f382142p;
                if (textView8 != null) {
                    textView8.setText(mContext.getString(com.tencent.mm.R.string.n9j));
                }
            } else {
                TextView textView9 = this.f382140n;
                if (textView9 != null) {
                    textView9.setText(mContext.getString(com.tencent.mm.R.string.n9d));
                }
                TextView textView10 = this.f382142p;
                if (textView10 != null) {
                    textView10.setText(mContext.getString(com.tencent.mm.R.string.n9g));
                }
            }
        }
        if (z16) {
            TextView textView11 = this.f382141o;
            if (textView11 != null) {
                textView11.setText(mContext.getString(com.tencent.mm.R.string.n9a));
            }
            View view5 = this.f382145s;
            if (view5 != null) {
                view5.setOnClickListener(new x(this));
            }
        } else {
            TextView textView12 = this.f382141o;
            if (textView12 != null) {
                textView12.setText(mContext.getString(com.tencent.mm.R.string.n9b));
            }
            TextView textView13 = this.f382142p;
            if (textView13 != null) {
                textView13.setText(mContext.getString(com.tencent.mm.R.string.n9g));
            }
            View view6 = this.f382145s;
            if (view6 != null) {
                view6.setOnClickListener(new y(this));
            }
        }
        TextView textView14 = this.f382141o;
        TextPaint paint = textView14 != null ? textView14.getPaint() : null;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        if (paint != null) {
            paint.setStrokeWidth(0.8f);
        }
        TextView textView15 = this.f382142p;
        TextPaint paint2 = textView15 != null ? textView15.getPaint() : null;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        if (paint2 != null) {
            paint2.setStrokeWidth(0.8f);
        }
        View view7 = this.f382146t;
        if (view7 != null) {
            view7.setOnClickListener(new z(this));
        }
        this.f382143q = a();
        Dialog dialog = this.f382137h;
        kotlin.jvm.internal.o.e(dialog, "null cannot be cast to non-null type com.tencent.mm.ui.widget.dialog.CustomSheetDialog");
        View view8 = this.f382136g;
        kotlin.jvm.internal.o.d(view8);
        ((com.tencent.mm.ui.widget.dialog.c) dialog).setContentView(view8);
        Dialog dialog2 = this.f382137h;
        if (dialog2 != null) {
            dialog2.setOnDismissListener(new a0(this));
        }
    }

    public final boolean a() {
        Context context = this.f382133d;
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    public final void b() {
        Dialog dialog = this.f382137h;
        Context context = this.f382133d;
        String str = this.f382135f;
        m2.j(str, "tryHide mBottomSheetDialog:%s, mContext:%s", dialog, context);
        Dialog dialog2 = this.f382137h;
        if (dialog2 != null) {
            if (!(context instanceof Activity)) {
                kotlin.jvm.internal.o.d(dialog2);
                dialog2.dismiss();
                return;
            }
            m2.j(str, " cannot dismiss !", null);
            if (context == null || ((Activity) context).isFinishing() || ((Activity) context).isDestroyed()) {
                return;
            }
            Dialog dialog3 = this.f382137h;
            kotlin.jvm.internal.o.d(dialog3);
            dialog3.dismiss();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Dialog dialog = this.f382137h;
        if (dialog != null && dialog.isShowing()) {
            View view = this.f382139m;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                b();
                return;
            }
            Dialog dialog2 = this.f382137h;
            if (dialog2 != null && dialog2.isShowing()) {
                if (this.f382143q == a()) {
                    int i16 = this.f382144r;
                    Context context = this.f382133d;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        return;
                    }
                }
                b();
            }
        }
    }
}
