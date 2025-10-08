package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.AlertActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class o3 implements ViewTreeObserver.OnGlobalLayoutListener {
    public LinearLayout A;
    public LinearLayout B;
    public TextView C;
    public l3 D;
    public l3 E;
    public l3 F;
    public View G;
    public final boolean H;
    public final boolean I;

    /* renamed from: J */
    public m3 f198534J;
    public n3 K;

    /* renamed from: d */
    public x3 f198535d;

    /* renamed from: e */
    public k3 f198536e;

    /* renamed from: f */
    public final Context f198537f;

    /* renamed from: g */
    public View f198538g;

    /* renamed from: h */
    public boolean f198539h;

    /* renamed from: i */
    public int f198540i;

    /* renamed from: m */
    public View f198541m;

    /* renamed from: n */
    public ViewTreeObserver f198542n;

    /* renamed from: o */
    public boolean f198543o;

    /* renamed from: p */
    public int f198544p;

    /* renamed from: q */
    public int f198545q;

    /* renamed from: r */
    public LinearLayout f198546r;

    /* renamed from: s */
    public LinearLayout f198547s;

    /* renamed from: t */
    public Button f198548t;

    /* renamed from: u */
    public Button f198549u;

    /* renamed from: v */
    public WeButton f198550v;

    /* renamed from: w */
    public WeButton f198551w;

    /* renamed from: x */
    public Button f198552x;

    /* renamed from: y */
    public LinearLayout f198553y;

    /* renamed from: z */
    public LinearLayout f198554z;

    public o3(Context context) {
        this.f198539h = false;
        this.f198543o = false;
        this.H = true;
        this.I = false;
        this.f198537f = context;
        this.f198544p = 0;
        this.f198545q = 0;
        f(context);
    }

    public static void a(o3 o3Var, CharSequence charSequence, CharSequence charSequence2) {
        o3Var.f198547s.setVisibility(0);
        o3Var.f198546r.setVisibility(8);
        WeButton weButton = o3Var.f198551w;
        if (weButton == null || o3Var.f198550v == null) {
            return;
        }
        weButton.setText(charSequence);
        o3Var.f198550v.setText(charSequence2);
        o3Var.f198551w.setOnClickListener(new e3(o3Var));
        o3Var.f198550v.setOnClickListener(new f3(o3Var));
    }

    public void A() {
        this.f198539h = g();
        Context context = this.f198537f;
        this.f198540i = context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
        boolean z16 = context instanceof Activity;
        if (!z16) {
            AlertActivity.f184968p = this.f198536e;
            Intent intent = new Intent(context, (Class<?>) AlertActivity.class);
            intent.setFlags(335544320);
            intent.putExtra("dialog_scene", 3);
            Context context2 = this.f198537f;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "tryShow", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "tryShow", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (this.f198535d != null) {
            ((ViewGroup) this.f198538g.getParent()).setVisibility(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f198538g.getLayoutParams();
            if (this.f198539h && this.f198541m != null) {
                Rect rect = new Rect();
                this.f198541m.getWindowVisibleDisplayFrame(rect);
                layoutParams.width = Math.min(rect.right, rect.bottom);
            }
            this.f198538g.setLayoutParams(layoutParams);
            this.f198535d.getWindow().addFlags(Integer.MIN_VALUE);
            this.f198535d.getWindow().clearFlags(8);
            this.f198535d.getWindow().clearFlags(131072);
            this.f198535d.getWindow().clearFlags(128);
            this.f198535d.getWindow().getDecorView().setSystemUiVisibility(0);
            View view = this.f198541m;
            if (view != null) {
                boolean z17 = this.f198542n == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f198542n = viewTreeObserver;
                if (z17) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                }
            }
            if (z16) {
                if (((Activity) context).isFinishing()) {
                    return;
                }
                this.f198535d.show();
                return;
            }
            AlertActivity.f184968p = this.f198536e;
            Intent intent2 = new Intent(context, (Class<?>) AlertActivity.class);
            intent2.setFlags(335544320);
            intent2.putExtra("dialog_scene", 3);
            Context context3 = this.f198537f;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(context3, arrayList2.toArray(), "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "tryShow", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context3, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "tryShow", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    public void b(boolean z16) {
        Button button = this.f198549u;
        if (button != null) {
            button.setEnabled(z16);
        }
    }

    public int c() {
        return R.layout.byo;
    }

    public final void d() {
        this.f198546r = (LinearLayout) this.f198538g.findViewById(R.id.b0u);
        this.f198548t = (Button) this.f198538g.findViewById(R.id.b0e);
        this.f198549u = (Button) this.f198538g.findViewById(R.id.b0f);
        this.f198552x = (Button) this.f198538g.findViewById(R.id.b1e);
        this.f198547s = (LinearLayout) this.f198538g.findViewById(R.id.b0v);
        this.f198550v = (WeButton) this.f198538g.findViewById(R.id.b0g);
        this.f198551w = (WeButton) this.f198538g.findViewById(R.id.b0d);
        int i16 = this.f198544p;
        if (i16 == 0) {
            this.f198546r.setVisibility(8);
            this.f198547s.setVisibility(8);
            return;
        }
        if (i16 == 1) {
            this.f198547s.setVisibility(8);
            this.f198546r.setVisibility(0);
            this.f198552x.setVisibility(8);
            this.f198548t.setOnClickListener(new g3(this));
            this.f198549u.setOnClickListener(new h3(this));
            return;
        }
        if (i16 == 2) {
            this.f198547s.setVisibility(8);
            this.f198546r.setVisibility(0);
            this.f198548t.setVisibility(8);
            this.f198549u.setVisibility(8);
            this.f198552x.setOnClickListener(new i3(this));
            return;
        }
        if (i16 != 3) {
            return;
        }
        this.f198547s.setVisibility(0);
        this.f198546r.setVisibility(8);
        this.f198551w.setOnClickListener(new j3(this));
        this.f198550v.setOnClickListener(new w2(this));
    }

    public final void e() {
        LinearLayout linearLayout = this.f198553y;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            int i16 = this.f198545q;
            if (i16 == 0) {
                this.f198553y.setVisibility(8);
                return;
            }
            Context context = this.f198537f;
            if (i16 != 1) {
                if (i16 == 2) {
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.bj2, (ViewGroup) null);
                    this.C = (TextView) viewInflate.findViewById(R.id.odb);
                    this.f198553y.removeAllViews();
                    this.f198553y.setGravity(17);
                    this.f198553y.addView(viewInflate, -1, -2);
                    return;
                }
                if (i16 != 4) {
                    return;
                }
            }
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.bj1, (ViewGroup) null);
            View viewFindViewById = viewInflate2.findViewById(R.id.bzg);
            View viewFindViewById2 = viewInflate2.findViewById(R.id.tc_);
            View viewFindViewById3 = viewInflate2.findViewById(R.id.qlj);
            TextView textView = (TextView) viewInflate2.findViewById(R.id.tcb);
            int i17 = this.f198545q;
            if (i17 == 1) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                WeImageView weImageView = (WeImageView) viewInflate2.findViewById(R.id.close_icon);
                if (this.I) {
                    viewFindViewById.setBackgroundResource(R.drawable.ag5);
                    weImageView.setIconColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
                }
                viewFindViewById.setOnClickListener(new x2(this));
            } else if (i17 == 4) {
                this.C = textView;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/widget/dialog/MMHalfBottomDialog", "initHeaderView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setOnClickListener(new y2(this));
            }
            this.f198553y.removeAllViews();
            this.f198553y.setGravity(17);
            this.f198553y.addView(viewInflate2, -1, -2);
        }
    }

    public final void f(Context context) {
        Context context2 = this.f198537f;
        boolean z16 = context2 instanceof Activity;
        boolean z17 = this.H;
        if (!z16) {
            k3 k3Var = new k3(context2);
            this.f198536e = k3Var;
            int i16 = this.f198544p;
            int i17 = this.f198545q;
            e eVar = k3Var.f198504b;
            eVar.f198382a = i16;
            eVar.f198383b = i17;
            eVar.f198384c = z17;
            return;
        }
        this.f198541m = ((ViewGroup) ((Activity) context2).getWindow().getDecorView()).findViewById(android.R.id.content);
        this.f198535d = new x3(context, R.style.fd);
        View viewInflate = View.inflate(context, c(), null);
        this.f198538g = viewInflate;
        if (viewInflate != null && this.I) {
            viewInflate.setBackgroundResource(R.drawable.b8l);
        }
        this.f198553y = (LinearLayout) this.f198538g.findViewById(R.id.avh);
        this.f198554z = (LinearLayout) this.f198538g.findViewById(R.id.av7);
        this.A = (LinearLayout) this.f198538g.findViewById(R.id.av9);
        this.B = (LinearLayout) this.f198538g.findViewById(R.id.av6);
        this.G = this.f198538g.findViewById(R.id.ohw);
        d();
        e();
        this.f198539h = g();
        this.f198535d.setContentView(this.f198538g);
        this.f198535d.setCancelable(z17);
        x3 x3Var = this.f198535d;
        x3Var.f198654h = z17;
        x3Var.setOnDismissListener(new b3(this));
        k3 k3Var2 = this.f198536e;
        if (k3Var2 != null) {
            k3Var2.f198504b.f198391j = this.f198534J;
        }
    }

    public final boolean g() {
        return this.f198537f.getResources().getConfiguration().orientation == 2;
    }

    public boolean h() {
        x3 x3Var = this.f198535d;
        return x3Var != null && x3Var.isShowing();
    }

    public o3 i(int i16) {
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            LayoutInflater.from(this.f198538g.getContext()).inflate(i16, (ViewGroup) this.B, true);
        }
        k3 k3Var = this.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198389h = i16;
        }
        return this;
    }

    public void j(View view) {
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            this.B.removeAllViews();
            this.B.setGravity(17);
            this.B.addView(view, -1, -2);
            Button button = (Button) this.B.findViewById(R.id.kao);
            Button button2 = (Button) this.B.findViewById(R.id.b5i);
            if (button != null) {
                button.setOnClickListener(new z2(this));
            }
            if (button2 != null) {
                button2.setOnClickListener(new a3(this));
            }
        }
        k3 k3Var = this.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198385d = view;
        }
    }

    public void k(View view, int i16, int i17) {
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            this.B.removeAllViews();
            this.B.setGravity(17);
            this.B.addView(view, -1, -2);
            this.B.setPadding(i16, 0, i17, 0);
        }
    }

    public void l(m3 m3Var) {
        this.f198534J = m3Var;
        k3 k3Var = this.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198391j = m3Var;
        }
    }

    public void m(CharSequence charSequence, CharSequence charSequence2) {
        Button button = this.f198548t;
        if (button != null && this.f198549u != null) {
            button.setText(charSequence);
            this.f198549u.setText(charSequence2);
            this.f198548t.post(new c3(this, charSequence, charSequence2));
            this.f198549u.post(new d3(this, charSequence, charSequence2));
        }
        WeButton weButton = this.f198551w;
        if (weButton == null || this.f198550v == null) {
            return;
        }
        weButton.setText(charSequence);
        this.f198550v.setText(charSequence2);
    }

    public void n(int i16) {
        Button button = this.f198548t;
        if (button != null) {
            Context context = this.f198537f;
            if (i16 == 0) {
                button.setBackgroundColor(context.getResources().getColor(R.color.abr));
                return;
            }
            if (i16 == 2) {
                button.setBackgroundColor(context.getResources().getColor(R.color.abq));
                return;
            }
            if (i16 == 3) {
                button.setBackgroundColor(context.getResources().getColor(R.color.Yellow_100));
                return;
            }
            if (i16 == 4) {
                button.setBackgroundColor(context.getResources().getColor(R.color.Blue_100));
            } else if (i16 == 5) {
                button.setBackgroundColor(context.getResources().getColor(R.color.a7));
            } else {
                if (i16 != 6) {
                    return;
                }
                button.setBackgroundColor(context.getResources().getColor(R.color.abt));
            }
        }
    }

    public void o(int i16) {
        Button button = this.f198549u;
        if (button != null) {
            Context context = this.f198537f;
            if (i16 == 0) {
                button.setBackgroundColor(context.getResources().getColor(R.color.abr));
                return;
            }
            if (i16 == 2) {
                button.setBackgroundColor(context.getResources().getColor(R.color.abq));
                return;
            }
            if (i16 == 3) {
                button.setBackgroundColor(context.getResources().getColor(R.color.Yellow_100));
                return;
            }
            if (i16 == 4) {
                button.setBackgroundColor(context.getResources().getColor(R.color.Blue_100));
            } else if (i16 == 5) {
                button.setBackgroundColor(context.getResources().getColor(R.color.a7));
            } else {
                if (i16 != 6) {
                    return;
                }
                button.setBackgroundColor(context.getResources().getColor(R.color.abt));
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (h()) {
            View view = this.f198541m;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                z();
                return;
            }
            if (h()) {
                if (this.f198539h == g()) {
                    int i16 = this.f198540i;
                    Context context = this.f198537f;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        return;
                    }
                }
                z();
            }
        }
    }

    public void p(View view) {
        LinearLayout linearLayout = this.f198554z;
        if (linearLayout != null) {
            if (view == null) {
                linearLayout.setVisibility(8);
                this.A.setVisibility(8);
                return;
            }
            if (this.f198544p == 3) {
                linearLayout.setVisibility(8);
                this.A.setVisibility(0);
                this.A.removeAllViews();
                this.A.setGravity(17);
                this.A.addView(view, -1, -2);
                return;
            }
            this.A.setVisibility(8);
            this.f198554z.setVisibility(0);
            this.f198554z.removeAllViews();
            this.f198554z.setGravity(17);
            this.f198554z.addView(view, -1, -2);
        }
    }

    public void q(CharSequence charSequence) {
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
        k3 k3Var = this.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198388g = charSequence;
        }
    }

    public void r(View view) {
        LinearLayout linearLayout = this.f198553y;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            this.f198553y.removeAllViews();
            this.f198553y.setGravity(17);
            this.f198553y.addView(view, -1, -2);
        }
    }

    public void s(View view) {
        LinearLayout linearLayout = this.f198553y;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f198553y.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            this.f198553y.setLayoutParams(layoutParams);
            this.f198553y.removeAllViews();
            this.f198553y.setGravity(17);
            this.f198553y.addView(view, -1, -2);
        }
    }

    public void t(int i16) {
        if (i16 != 0) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f198538g.getLayoutParams();
            layoutParams.height = i16;
            this.f198538g.setLayoutParams(layoutParams);
            this.f198538g.invalidate();
        }
    }

    public void u(int i16) {
        Button button = this.f198548t;
        if (button != null) {
            button.setTextColor(i16);
        }
    }

    public void v(int i16) {
        Button button = this.f198552x;
        if (button != null) {
            boolean z16 = this.I;
            Context context = this.f198537f;
            Resources resources = context.getResources();
            button.setTextColor(z16 ? resources.getColor(R.color.in) : resources.getColor(R.color.io));
            switch (i16) {
                case 0:
                    this.f198552x.setBackgroundColor(context.getResources().getColor(R.color.abr));
                    break;
                case 1:
                    this.f198552x.setBackgroundColor(context.getResources().getColor(z16 ? R.color.BW_100_Alpha_0_0_8 : R.color.t2));
                    this.f198552x.setTextColor(z16 ? context.getResources().getColor(R.color.io) : context.getResources().getColor(R.color.aax));
                    break;
                case 2:
                    this.f198552x.setBackgroundColor(context.getResources().getColor(R.color.abq));
                    break;
                case 3:
                    this.f198552x.setBackgroundColor(context.getResources().getColor(R.color.Yellow_100));
                    break;
                case 4:
                    this.f198552x.setBackgroundColor(context.getResources().getColor(R.color.Blue_100));
                    break;
                case 5:
                    this.f198552x.setBackgroundColor(context.getResources().getColor(R.color.abr));
                case 6:
                    this.f198552x.setBackgroundColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
                    this.f198552x.setTextColor(context.getResources().getColor(R.color.fz));
                    break;
            }
        }
        k3 k3Var = this.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198387f = i16;
        }
    }

    public void w(CharSequence charSequence) {
        Button button = this.f198552x;
        if (button != null) {
            button.setText(charSequence);
        }
        k3 k3Var = this.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198386e = charSequence;
        }
    }

    public void x(int i16) {
        Button button = this.f198552x;
        if (button != null) {
            button.setTextColor(i16);
        }
    }

    public void y(int i16) {
        this.f198535d.getWindow().getAttributes().softInputMode = i16;
    }

    public void z() {
        x3 x3Var = this.f198535d;
        if (x3Var == null) {
            m3 m3Var = this.f198534J;
            if (m3Var != null) {
                m3Var.dismiss();
                return;
            }
            return;
        }
        Context context = this.f198537f;
        if (!(context instanceof Activity)) {
            x3Var.dismiss();
        } else {
            if (context == null || ((Activity) context).isFinishing() || ((Activity) context).isDestroyed()) {
                return;
            }
            this.f198535d.dismiss();
        }
    }

    public o3(Context context, int i16, int i17) {
        this.f198539h = false;
        this.f198543o = false;
        this.H = true;
        this.I = false;
        this.f198537f = context;
        this.f198544p = i16;
        this.f198545q = i17;
        f(context);
    }

    public o3(Context context, int i16, int i17, boolean z16) {
        this.f198539h = false;
        this.f198543o = false;
        this.H = true;
        this.I = false;
        this.f198537f = context;
        this.f198544p = i16;
        this.f198545q = i17;
        this.H = z16;
        f(context);
    }

    public o3(Context context, int i16, int i17, boolean z16, boolean z17) {
        this.f198539h = false;
        this.f198543o = false;
        this.H = true;
        this.I = false;
        this.f198537f = context;
        this.f198544p = i16;
        this.f198545q = i17;
        this.H = z16;
        this.I = z17;
        f(context);
    }
}
