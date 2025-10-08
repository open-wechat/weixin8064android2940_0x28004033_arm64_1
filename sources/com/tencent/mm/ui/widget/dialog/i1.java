package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.CustomScrollView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import tw4.g4;
import tw4.h4;
import tw4.i4;
import tw4.j4;
import tw4.k4;
import tw4.l4;
import tw4.o4;
import tw4.p4;
import tw4.r4;
import tw4.s4;
import tw4.t4;
import tw4.v4;

/* loaded from: classes6.dex */
public class i1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: g2 */
    public static final ArrayList f198448g2 = new ArrayList();
    public x0 A;
    public int A1;
    public j4 B;
    public final View B1;
    public j4 C;
    public ViewTreeObserver C1;
    public j4 D;
    public ImageView D1;
    public l4 E;
    public ImageView E1;
    public i4 F;
    public ImageView F1;
    public l4 G;
    public ImageView G1;
    public k4 H;
    public TextView H1;
    public k4 I;
    public final int I1;

    /* renamed from: J */
    public g4 f198449J;
    public boolean J1;
    public g4 K;
    public boolean K1;
    public g4 L;
    public boolean L1;
    public g4 M;
    public boolean M1;
    public g4 N;
    public boolean N1;
    public boolean O1;
    public g4 P;
    public boolean P1;
    public View Q;
    public boolean Q1;
    public Boolean R;
    public int R1;
    public LinearLayout S;
    public final boolean S1;
    public LinearLayout T;
    public int T1;
    public LinearLayout U;
    public boolean U1;
    public LinearLayout V;
    public boolean V1;
    public CustomScrollView W;
    public androidx.recyclerview.widget.d3 W1;
    public View X;
    public boolean X1;
    public View Y;
    public boolean Y1;
    public TextView Z;
    public boolean Z1;

    /* renamed from: a2 */
    public String f198450a2;

    /* renamed from: b2 */
    public j4 f198451b2;

    /* renamed from: c2 */
    public i4 f198452c2;

    /* renamed from: d */
    public y0 f198453d;

    /* renamed from: d2 */
    public v4 f198454d2;

    /* renamed from: e */
    public z0 f198455e;

    /* renamed from: e2 */
    public final j1 f198456e2;

    /* renamed from: f */
    public a1 f198457f;

    /* renamed from: f2 */
    public boolean f198458f2;

    /* renamed from: g */
    public Dialog f198459g;

    /* renamed from: h */
    public Context f198460h;

    /* renamed from: i */
    public o4 f198461i;

    /* renamed from: l1 */
    public h1 f198462l1;

    /* renamed from: m */
    public o4 f198463m;

    /* renamed from: n */
    public o4 f198464n;

    /* renamed from: o */
    public o4 f198465o;

    /* renamed from: p */
    public p4 f198466p;

    /* renamed from: p0 */
    public TextView f198467p0;

    /* renamed from: p1 */
    public boolean f198468p1;

    /* renamed from: q */
    public t4 f198469q;

    /* renamed from: q1 */
    public boolean f198470q1;

    /* renamed from: r */
    public t4 f198471r;

    /* renamed from: r1 */
    public boolean f198472r1;

    /* renamed from: s */
    public s4 f198473s;

    /* renamed from: s1 */
    public boolean f198474s1;

    /* renamed from: t */
    public t4 f198475t;

    /* renamed from: t1 */
    public ViewStub f198476t1;

    /* renamed from: u */
    public t4 f198477u;

    /* renamed from: u1 */
    public ViewGroup f198478u1;

    /* renamed from: v */
    public s4 f198479v;

    /* renamed from: v1 */
    public TextView f198480v1;

    /* renamed from: w */
    public t4 f198481w;

    /* renamed from: w1 */
    public RecyclerView f198482w1;

    /* renamed from: x */
    public r4 f198483x;

    /* renamed from: x0 */
    public h1 f198484x0;

    /* renamed from: x1 */
    public RecyclerView f198485x1;

    /* renamed from: y */
    public c1 f198486y;

    /* renamed from: y0 */
    public h1 f198487y0;

    /* renamed from: y1 */
    public RecyclerView f198488y1;

    /* renamed from: z */
    public c1 f198489z;

    /* renamed from: z1 */
    public boolean f198490z1;

    public i1(Context context, int i16, boolean z16) {
        this(context, i16, z16, new j1(true));
    }

    private boolean h() {
        Context context = this.f198460h;
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    public void a(g4 g4Var, t4 t4Var, l4 l4Var) {
        List list;
        boolean z16;
        this.X1 = true;
        this.K = g4Var;
        this.f198471r = t4Var;
        this.G = l4Var;
        if (this.f198458f2 || this.f198485x1 == null || g4Var == null || (list = g4Var.f367632d) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            MenuItem menuItem = (MenuItem) it.next();
            if ((menuItem instanceof h4) && ((h4) menuItem).G != null) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            this.f198485x1.f(new b1(this, null));
            this.f198458f2 = true;
        }
    }

    public final void b(int i16) {
        RecyclerView recyclerView = this.f198482w1;
        if (recyclerView == null || this.f198478u1 == null) {
            return;
        }
        recyclerView.setVisibility(i16);
        ImageView imageView = this.G1;
        if (imageView != null) {
            if (i16 != 0) {
                this.f198478u1.setVisibility(4);
                this.G1.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                this.f198478u1.setVisibility(0);
            }
        }
    }

    public View c() {
        u();
        ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        ViewParent parent = this.Q.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.Q);
        }
        return this.Q;
    }

    public Window d() {
        Dialog dialog = this.f198459g;
        if (dialog != null) {
            return dialog.getWindow();
        }
        return null;
    }

    public void e(boolean z16) {
        LinearLayout linearLayout = this.U;
        if (linearLayout == null) {
            return;
        }
        if (z16) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
    }

    public final void f(Context context) throws Resources.NotFoundException {
        ImageView imageView;
        this.f198449J = new g4(context);
        this.K = new g4(context);
        this.L = new g4(context);
        this.M = new g4(context);
        this.N = new g4(context);
        this.P = new g4(context);
        boolean z16 = this.S1;
        if (z16) {
            this.f198459g = new c(context);
        } else {
            this.f198459g = new x3(context, R.style.fd);
        }
        View viewInflate = View.inflate(context, R.layout.bxz, null);
        this.Q = viewInflate;
        this.S = (LinearLayout) viewInflate.findViewById(R.id.avh);
        this.T = (LinearLayout) this.Q.findViewById(R.id.av7);
        this.U = (LinearLayout) this.Q.findViewById(R.id.av3);
        this.Y = this.Q.findViewById(R.id.b5t);
        this.V = (LinearLayout) this.Q.findViewById(R.id.av8);
        this.Z = (TextView) this.Q.findViewById(R.id.b5u);
        this.f198467p0 = (TextView) this.Q.findViewById(R.id.b5v);
        this.W = (CustomScrollView) this.Q.findViewById(R.id.cht);
        this.X = this.Q.findViewById(R.id.gtf);
        this.D1 = (ImageView) this.Q.findViewById(R.id.cx_);
        this.E1 = (ImageView) this.Q.findViewById(R.id.jh2);
        this.F1 = (ImageView) this.Q.findViewById(R.id.jh4);
        this.U.setOnClickListener(new o0(this));
        RecyclerView recyclerView = (RecyclerView) this.Q.findViewById(R.id.avc);
        this.f198485x1 = recyclerView;
        recyclerView.setHasFixedSize(true);
        if (this.f198485x1.getItemAnimator() != null) {
            this.f198485x1.getItemAnimator().f7809c = 100L;
        }
        RecyclerView recyclerView2 = (RecyclerView) this.Q.findViewById(R.id.avg);
        this.f198488y1 = recyclerView2;
        recyclerView2.setHasFixedSize(true);
        this.f198476t1 = (ViewStub) this.Q.findViewById(R.id.avk);
        RecyclerView recyclerView3 = this.f198485x1;
        this.W1 = new w0(this, recyclerView3.getContext(), recyclerView3);
        boolean zH = h();
        this.f198490z1 = zH;
        int i16 = this.I1;
        if (i16 == 0) {
            this.f198474s1 = true;
            if (zH) {
                lk.e(this.f198460h, R.dimen.t);
                lk.e(this.f198460h, R.dimen.a27);
            } else {
                lk.e(this.f198460h, R.dimen.s);
                lk.e(this.f198460h, R.dimen.a27);
            }
            if (this.J1) {
                lk.e(this.f198460h, R.dimen.a27);
            }
            this.U.setVisibility(0);
            if (this.Q != null) {
                if (z16 && h()) {
                    this.Q.setBackgroundColor(this.f198460h.getResources().getColor(R.color.b));
                } else {
                    this.Q.setBackgroundResource(R.drawable.b8m);
                }
            }
            this.W.setOnScrollChangeListener(new p0(this));
        } else if (i16 == 2) {
            this.f198470q1 = true;
            lk.e(this.f198460h, R.dimen.pg);
            if (this.f198490z1) {
                lk.e(this.f198460h, R.dimen.pc);
            } else {
                lk.e(this.f198460h, R.dimen.pc);
            }
            if (this.J1) {
                lk.a(this.f198460h, 88);
            }
        } else {
            this.f198472r1 = true;
            lk.e(this.f198460h, R.dimen.pj);
            if (this.f198490z1) {
                lk.e(this.f198460h, R.dimen.pc);
            } else {
                lk.e(this.f198460h, R.dimen.pc);
            }
            if (this.J1) {
                lk.e(this.f198460h, R.dimen.a27);
            }
            LinearLayout linearLayout = this.U;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        }
        if (this.J1 && (imageView = this.D1) != null && this.Q1) {
            imageView.setVisibility(0);
        }
        if (i16 == 0) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f198460h);
            linearLayoutManager.Q(0);
            this.f198485x1.setLayoutManager(linearLayoutManager);
            LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.f198460h);
            linearLayoutManager2.Q(0);
            this.f198488y1.setLayoutManager(linearLayoutManager2);
        } else {
            this.f198485x1.setLayoutManager(new LinearLayoutManager(this.f198460h));
        }
        this.f198485x1.setFocusable(false);
        this.f198485x1.setItemViewCacheSize(20);
        h1 h1Var = new h1(this, false);
        this.f198484x0 = h1Var;
        h1Var.f198443g = this.f198449J;
        h1Var.f198441e = new q0(this);
        h1Var.f198442f = new r0(this);
        this.f198485x1.setAdapter(h1Var);
        this.f198485x1.setOverScrollMode(1);
        h1 h1Var2 = new h1(this, true);
        this.f198487y0 = h1Var2;
        h1Var2.f198443g = this.L;
        h1Var2.f198441e = new s0(this);
        this.f198488y1.setAdapter(h1Var2);
        this.f198488y1.setOverScrollMode(1);
        Dialog dialog = this.f198459g;
        if (dialog != null) {
            dialog.setContentView(this.Q);
        }
        Dialog dialog2 = this.f198459g;
        if (dialog2 != null) {
            dialog2.setOnDismissListener(new t0(this));
        }
    }

    public final void g() {
        kk.c("MicroMsg.MMBottomSheet", "initZeroMenuView!!", new Object[0]);
        this.f198478u1 = (ViewGroup) this.f198476t1.inflate();
        ImageView imageView = (ImageView) this.Q.findViewById(R.id.ptc);
        this.G1 = imageView;
        if (this.V1) {
            imageView.setBackgroundColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_0_5));
        }
        RecyclerView recyclerView = (RecyclerView) this.Q.findViewById(R.id.avj);
        this.f198482w1 = recyclerView;
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.f198482w1;
        new w0(this, recyclerView2.getContext(), recyclerView2);
        h1 h1Var = new h1(this, true);
        this.f198462l1 = h1Var;
        h1Var.f198443g = this.M;
        h1Var.f198441e = new u0(this);
        h1Var.f198442f = new v0(this);
        this.f198482w1.setAdapter(h1Var);
        this.f198482w1.setOverScrollMode(1);
        if (this.I1 == 0) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f198460h);
            linearLayoutManager.Q(0);
            this.f198482w1.setLayoutManager(linearLayoutManager);
        }
    }

    public boolean i() {
        Dialog dialog = this.f198459g;
        return dialog != null && dialog.isShowing();
    }

    public void j() {
        h1 h1Var;
        if (this.f198459g != null) {
            this.N1 = false;
            if (this.K != null && (h1Var = this.f198484x0) != null) {
                h1Var.notifyDataSetChanged();
            }
            h1 h1Var2 = this.f198487y0;
            if (h1Var2 != null) {
                h1Var2.notifyDataSetChanged();
            }
            h1 h1Var3 = this.f198462l1;
            if (h1Var3 != null) {
                if (h1Var3.getItemCount() == 0) {
                    b(8);
                }
                this.f198462l1.notifyDataSetChanged();
            }
            this.f198459g.setOnShowListener(new l0(this));
            if (this.f198453d != null) {
                this.f198459g.setOnDismissListener(new m0(this));
            } else {
                this.f198459g.setOnDismissListener(new n0(this));
            }
            if (this.f198456e2.f198496a) {
                this.f198459g.show();
            }
        }
    }

    public void k() {
        Dialog dialog = this.f198459g;
        if (dialog != null) {
            dialog.setCancelMessage(null);
            this.f198459g.setDismissMessage(null);
            this.f198459g.setOnShowListener(null);
            this.f198455e = null;
            this.A = null;
            p(null);
        }
        this.f198460h = null;
    }

    public void l(int i16) {
        ImageView imageView;
        View view = this.Q;
        if (view != null) {
            view.setBackgroundColor(i16);
        }
        Boolean boolValueOf = Boolean.valueOf(gk.g(i16));
        this.R = boolValueOf;
        if (!boolValueOf.booleanValue() || (imageView = this.D1) == null) {
            return;
        }
        imageView.setImageDrawable(this.f198460h.getResources().getDrawable(R.color.ja));
    }

    public void m(String str) {
        TextView textView;
        if (this.U == null || (textView = this.Z) == null) {
            return;
        }
        textView.setText(str);
    }

    public void n(boolean z16) {
        Dialog dialog = this.f198459g;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(z16);
            this.f198459g.setCancelable(z16);
            Dialog dialog2 = this.f198459g;
            if (dialog2 instanceof x3) {
                ((x3) dialog2).f198654h = z16;
            }
        }
    }

    public void o(View view) {
        LinearLayout linearLayout = this.T;
        if (linearLayout != null) {
            if (view == null) {
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout.setVisibility(0);
            this.T.removeAllViews();
            this.T.setGravity(17);
            this.T.addView(view, -1, -2);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (i()) {
            View view = this.B1;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                t();
                return;
            }
            if (i()) {
                if (this.f198490z1 == h()) {
                    int i16 = this.A1;
                    Context context = this.f198460h;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        return;
                    }
                }
                t();
            }
        }
    }

    public void p(y0 y0Var) {
        this.f198453d = y0Var;
    }

    public void q(CharSequence charSequence, int i16, int i17) {
        LinearLayout linearLayout = this.S;
        if (linearLayout == null || !this.J1) {
            return;
        }
        linearLayout.setVisibility(0);
        this.S.removeAllViews();
        this.S.setGravity(i16);
        View viewInflate = LayoutInflater.from(this.f198460h).inflate(R.layout.by3, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.odb);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.d0v);
        if (this.f198472r1) {
            imageView.setVisibility(0);
        }
        this.H1 = textView;
        textView.setText(charSequence);
        if (i17 != 0) {
            textView.setTextSize(0, i17);
        }
        textView.setGravity(i16 | 80);
        if (this.V1) {
            textView.setTextColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_8));
            imageView.setBackgroundColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_0_5));
        }
        this.S.addView(viewInflate, -1, -2);
    }

    public void r(View view, boolean z16) {
        if (view == null) {
            return;
        }
        this.J1 = true;
        ImageView imageView = this.D1;
        if (imageView != null) {
            imageView.setVisibility(z16 ? 4 : 0);
        }
        LinearLayout linearLayout = this.S;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            this.S.removeAllViews();
            this.S.setGravity(17);
            this.S.addView(view, -1, -2);
        }
    }

    public i1 s(boolean z16) {
        this.V1 = z16;
        View view = this.Q;
        if (view != null) {
            if (z16) {
                if (this.I1 == 0) {
                    view.setBackgroundResource(R.drawable.b8n);
                    TextView textView = this.Z;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    TextView textView2 = this.f198467p0;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                } else {
                    view.setBackgroundResource(R.drawable.b8l);
                    TextView textView3 = this.Z;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    TextView textView4 = this.f198467p0;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                }
                this.Y.setBackgroundColor(this.f198460h.getResources().getColor(R.color.v));
                this.Z.setTextColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_8));
                this.Z.setBackgroundResource(R.drawable.qv);
                this.f198467p0.setTextColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_8));
                this.f198467p0.setBackgroundResource(R.drawable.qv);
                ImageView imageView = this.E1;
                if (imageView != null) {
                    imageView.setBackgroundColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_0_5));
                }
                ImageView imageView2 = this.F1;
                if (imageView2 != null) {
                    imageView2.setBackgroundColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_0_5));
                }
                TextView textView5 = this.f198480v1;
                if (textView5 != null) {
                    textView5.setTextColor(this.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_8));
                }
            } else {
                view.setBackgroundResource(R.drawable.b8p);
                TextView textView6 = this.f198480v1;
                if (textView6 != null) {
                    textView6.setTextColor(this.f198460h.getResources().getColor(R.color.FG_0));
                }
            }
        }
        return this;
    }

    public void t() {
        kk.c("MicroMsg.MMBottomSheet", "tryHide mBottomSheetDialog:%s, mBehavior:%s, mContext:%s", this.f198459g, null, this.f198460h);
        Dialog dialog = this.f198459g;
        if (dialog != null) {
            if (!(this.f198460h instanceof Activity)) {
                dialog.dismiss();
                return;
            }
            kk.c("MicroMsg.MMBottomSheet", " cannot dismiss !", new Object[0]);
            Context context = this.f198460h;
            if (context == null || ((Activity) context).isFinishing() || ((Activity) this.f198460h).isDestroyed()) {
                return;
            }
            this.f198459g.dismiss();
        }
    }

    public void u() {
        h1 h1Var;
        View viewInflate;
        View viewInflate2;
        boolean z16 = false;
        this.N1 = false;
        this.f198490z1 = h();
        Context context = this.f198460h;
        this.A1 = context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
        o4 o4Var = this.f198461i;
        if (o4Var != null) {
            o4Var.onCreateMMMenu(this.f198449J);
        }
        o4 o4Var2 = this.f198463m;
        if (o4Var2 != null) {
            o4Var2.onCreateMMMenu(this.L);
        }
        o4 o4Var3 = this.f198464n;
        if (o4Var3 != null) {
            o4Var3.onCreateMMMenu(this.M);
            if (this.M.size() > 0 && this.f198478u1 == null) {
                g();
            }
        }
        o4 o4Var4 = this.f198465o;
        if (o4Var4 != null) {
            o4Var4.onCreateMMMenu(this.P);
        }
        if (this.f198459g != null) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            this.f198449J.size();
            if (!this.f198468p1 && this.K.size() > 0) {
                this.K.size();
            }
            boolean z17 = this.f198490z1;
            View view = this.B1;
            if (z17 && view != null) {
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                if (this.S1) {
                    layoutParams.width = (int) ((rect.right * 1.0f) / 2.0f);
                    int i16 = this.T1;
                    if (i16 != 0) {
                        layoutParams.width = i16;
                    }
                    if (nk.m(this.f198460h)) {
                        layoutParams.height = rect.bottom - nk.j(this.f198460h);
                    } else {
                        layoutParams.height = rect.bottom;
                    }
                } else {
                    layoutParams.width = Math.min(rect.right, rect.bottom);
                    int i17 = this.T1;
                    if (i17 != 0) {
                        layoutParams.width = i17;
                    }
                }
            }
            this.Q.setLayoutParams(layoutParams);
            if (this.f198474s1) {
                if (this.L.size() > 0) {
                    this.E1.setVisibility(8);
                    this.f198488y1.setVisibility(0);
                }
                this.F1.setVisibility(0);
                View view2 = this.Y;
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMBottomSheet", "tryShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/widget/dialog/MMBottomSheet", "tryShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView = this.Z;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                TextView textView2 = this.f198467p0;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (this.M.size() > 0) {
                    b(0);
                    View view3 = this.Y;
                    if (view3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/widget/dialog/MMBottomSheet", "tryShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/ui/widget/dialog/MMBottomSheet", "tryShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                int size = this.N.size();
                int i18 = R.id.jhi;
                int i19 = R.id.jgj;
                if (size > 0) {
                    LinearLayout linearLayout = this.S;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                        this.S.removeAllViews();
                        this.S.setGravity(17);
                    }
                    View viewInflate3 = View.inflate(this.f198460h, R.layout.ny, null);
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate3.findViewById(R.id.jh1);
                    int i26 = 0;
                    while (i26 < this.N.size()) {
                        h4 h4Var = (h4) ((ArrayList) this.N.f367632d).get(i26);
                        if (h4Var.f367653f) {
                            viewInflate2 = View.inflate(this.f198460h, R.layout.nw, null);
                        } else {
                            View viewInflate4 = View.inflate(this.f198460h, R.layout.nx, null);
                            WeImageView weImageView = (WeImageView) viewInflate4.findViewById(R.id.jgr);
                            TextView textView3 = (TextView) viewInflate4.findViewById(i18);
                            TextView textView4 = (TextView) viewInflate4.findViewById(i19);
                            j4 j4Var = this.C;
                            if (j4Var != null) {
                                j4Var.a(weImageView, null, h4Var);
                            } else {
                                weImageView.setImageDrawable(h4Var.getIcon());
                            }
                            weImageView.setIconColor(h4Var.f367665u);
                            textView3.setText(h4Var.getTitle());
                            if (h4Var.f367660p != null) {
                                textView4.setVisibility(0);
                                textView4.setText(h4Var.f367660p);
                            }
                            viewInflate4.setOnClickListener(new h0(this, i26));
                            viewInflate2 = viewInflate4;
                        }
                        linearLayout2.addView(viewInflate2);
                        i26++;
                        i18 = R.id.jhi;
                        i19 = R.id.jgj;
                    }
                    this.S.addView(viewInflate3);
                }
                if (this.P.size() > 0) {
                    LinearLayout linearLayout3 = this.V;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(0);
                        this.V.removeAllViews();
                        this.V.setGravity(17);
                    }
                    View viewInflate5 = View.inflate(this.f198460h, R.layout.nv, null);
                    LinearLayout linearLayout4 = (LinearLayout) viewInflate5.findViewById(R.id.jh1);
                    for (int i27 = 0; i27 < this.P.size(); i27++) {
                        h4 h4Var2 = (h4) ((ArrayList) this.P.f367632d).get(i27);
                        if (h4Var2.f367653f) {
                            viewInflate = View.inflate(this.f198460h, R.layout.nt, null);
                        } else {
                            View viewInflate6 = View.inflate(this.f198460h, R.layout.nu, null);
                            WeImageView weImageView2 = (WeImageView) viewInflate6.findViewById(R.id.jgr);
                            TextView textView5 = (TextView) viewInflate6.findViewById(R.id.jhi);
                            TextView textView6 = (TextView) viewInflate6.findViewById(R.id.jgj);
                            j4 j4Var2 = this.D;
                            if (j4Var2 != null) {
                                j4Var2.a(weImageView2, null, h4Var2);
                            } else {
                                weImageView2.setImageDrawable(h4Var2.getIcon());
                            }
                            weImageView2.setIconColor(h4Var2.f367665u);
                            l4 l4Var = this.E;
                            if (l4Var != null) {
                                l4Var.a(textView5, h4Var2);
                            } else {
                                textView5.setText(h4Var2.getTitle());
                            }
                            if (h4Var2.f367660p != null) {
                                textView6.setVisibility(0);
                                textView6.setText(h4Var2.f367660p);
                            }
                            viewInflate6.setOnClickListener(new i0(this, i27));
                            viewInflate = viewInflate6;
                        }
                        linearLayout4.addView(viewInflate);
                    }
                    LinearLayout linearLayout5 = this.V;
                    if (linearLayout5 != null) {
                        linearLayout5.addView(viewInflate5);
                    }
                } else {
                    LinearLayout linearLayout6 = this.V;
                    if (linearLayout6 != null) {
                        linearLayout6.setVisibility(8);
                    }
                }
                int iE = lk.e(this.f198460h, R.dimen.a27);
                int iE2 = lk.e(this.f198460h, R.dimen.cn);
                if ((this.J1 && this.S.getVisibility() == 0) || this.M.size() > 0) {
                    iE = lk.a(this.f198460h, 0);
                }
                RecyclerView recyclerView = this.f198485x1;
                recyclerView.setPadding(recyclerView.getPaddingLeft(), iE, this.f198485x1.getPaddingRight(), this.f198485x1.getPaddingBottom());
                LinearLayout linearLayout7 = this.V;
                if (linearLayout7 != null && linearLayout7.getVisibility() == 0) {
                    LinearLayout linearLayout8 = this.V;
                    linearLayout8.setPadding(0, linearLayout8.getPaddingTop(), this.V.getPaddingRight(), iE2);
                    RecyclerView recyclerView2 = this.f198488y1;
                    recyclerView2.setPadding(recyclerView2.getPaddingLeft(), this.f198488y1.getPaddingTop(), this.f198488y1.getPaddingRight(), iE2);
                } else if (h()) {
                    RecyclerView recyclerView3 = this.f198488y1;
                    recyclerView3.setPadding(recyclerView3.getPaddingLeft(), this.f198488y1.getPaddingTop(), this.f198488y1.getPaddingRight(), iE2);
                } else {
                    RecyclerView recyclerView4 = this.f198488y1;
                    recyclerView4.setPadding(recyclerView4.getPaddingLeft(), this.f198488y1.getPaddingTop(), this.f198488y1.getPaddingRight(), this.f198488y1.getPaddingBottom());
                }
                RecyclerView recyclerView5 = this.f198482w1;
                if (recyclerView5 != null) {
                    recyclerView5.setPadding(recyclerView5.getPaddingLeft(), 0, this.f198482w1.getPaddingRight(), this.f198482w1.getPaddingBottom());
                }
                this.W.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                if (this.W.getChildAt(0) != null && view != null) {
                    Rect rect2 = new Rect();
                    view.getWindowVisibleDisplayFrame(rect2);
                    if (this.W.getChildAt(0).getMeasuredHeight() + lk.e(this.f198460h, R.dimen.dj) > rect2.bottom) {
                        View view4 = this.X;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/ui/widget/dialog/MMBottomSheet", "tryShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/ui/widget/dialog/MMBottomSheet", "tryShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            } else {
                this.f198485x1.setPadding(0, 0, 0, 0);
            }
            if (this.K != null && (h1Var = this.f198484x0) != null) {
                h1Var.notifyDataSetChanged();
            }
            h1 h1Var2 = this.f198487y0;
            if (h1Var2 != null) {
                h1Var2.notifyDataSetChanged();
            }
            h1 h1Var3 = this.f198462l1;
            if (h1Var3 != null) {
                h1Var3.notifyDataSetChanged();
            }
            this.f198459g.getWindow().addFlags(Integer.MIN_VALUE);
            if (this.K1) {
                this.f198459g.getWindow().addFlags(1024);
            }
            if (this.O1) {
                this.f198459g.getWindow().setFlags(8, 8);
                this.f198459g.getWindow().addFlags(131200);
                this.f198459g.getWindow().getDecorView().setSystemUiVisibility(4102);
            } else {
                this.f198459g.getWindow().clearFlags(8);
                this.f198459g.getWindow().clearFlags(131072);
                this.f198459g.getWindow().clearFlags(128);
                this.f198459g.getWindow().getDecorView().setSystemUiVisibility(0);
            }
            if (this.f198453d != null) {
                this.f198459g.setOnDismissListener(new j0(this));
            }
            this.f198459g.setOnShowListener(new k0(this));
            if (view != null) {
                boolean z18 = this.C1 == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.C1 = viewTreeObserver;
                if (z18) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    Object obj = this.f198460h;
                    if (obj instanceof androidx.lifecycle.y) {
                        ((androidx.lifecycle.y) obj).getLifecycle().a(new androidx.lifecycle.v() { // from class: com.tencent.mm.ui.widget.dialog.MMBottomSheet$14
                            @Override // androidx.lifecycle.v
                            public void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m mVar) {
                                if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                                    i1 i1Var = this.f198295d;
                                    ViewTreeObserver viewTreeObserver2 = i1Var.C1;
                                    if (viewTreeObserver2 != null) {
                                        if (!viewTreeObserver2.isAlive()) {
                                            i1Var.C1 = i1Var.B1.getViewTreeObserver();
                                        }
                                        i1Var.C1.removeGlobalOnLayoutListener(i1Var);
                                        i1Var.C1 = null;
                                    }
                                    yVar.getLifecycle().c(this);
                                }
                            }
                        });
                    }
                }
            }
            Context context2 = this.f198460h;
            if ((context2 instanceof Activity) && !((Activity) context2).isFinishing() && this.f198456e2.f198496a) {
                if (this.f198490z1) {
                    Class<?> cls = ((Activity) this.f198460h).getClass();
                    int i28 = 0;
                    while (true) {
                        ArrayList arrayList4 = f198448g2;
                        if (i28 >= arrayList4.size()) {
                            break;
                        }
                        if (((Class) arrayList4.get(i28)).isAssignableFrom(cls)) {
                            z16 = true;
                            break;
                        }
                        i28++;
                    }
                    if (z16) {
                        Context context3 = this.f198460h;
                        int iMin = Math.min(nk.b(context3).y, nk.b(context3).x);
                        Window windowD = d();
                        WindowManager.LayoutParams attributes = windowD.getAttributes();
                        if (attributes != null) {
                            attributes.width = iMin;
                            attributes.gravity = 1;
                        }
                        windowD.setAttributes(attributes);
                    }
                }
                this.f198459g.show();
            }
        }
    }

    public i1(Context context, int i16, boolean z16, j1 j1Var) throws Resources.NotFoundException {
        this.R = Boolean.FALSE;
        this.f198468p1 = false;
        this.f198470q1 = false;
        this.f198472r1 = false;
        this.f198474s1 = false;
        this.f198490z1 = false;
        this.L1 = false;
        this.M1 = false;
        this.N1 = false;
        this.O1 = false;
        this.P1 = false;
        this.R1 = 0;
        this.S1 = false;
        this.T1 = 0;
        this.U1 = false;
        this.V1 = false;
        this.W1 = null;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = true;
        this.f198450a2 = null;
        this.f198451b2 = null;
        this.f198452c2 = null;
        this.f198454d2 = null;
        this.f198458f2 = false;
        this.I1 = i16;
        this.f198460h = context;
        this.J1 = z16;
        this.Q1 = false;
        this.f198456e2 = j1Var;
        if (context instanceof Activity) {
            this.B1 = ((ViewGroup) ((Activity) context).getWindow().getDecorView()).findViewById(android.R.id.content);
        }
        f(this.f198460h);
    }

    public i1(Context context, boolean z16, int i16) throws Resources.NotFoundException {
        j1 j1Var = new j1(true);
        this.R = Boolean.FALSE;
        this.f198468p1 = false;
        this.f198470q1 = false;
        this.f198472r1 = false;
        this.f198474s1 = false;
        this.f198490z1 = false;
        this.L1 = false;
        this.M1 = false;
        this.N1 = false;
        this.O1 = false;
        this.P1 = false;
        this.Q1 = false;
        this.R1 = 0;
        this.S1 = false;
        this.T1 = 0;
        this.U1 = false;
        this.V1 = false;
        this.W1 = null;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = true;
        this.f198450a2 = null;
        this.f198451b2 = null;
        this.f198452c2 = null;
        this.f198454d2 = null;
        this.f198458f2 = false;
        this.I1 = i16;
        this.f198460h = context;
        this.S1 = z16;
        this.f198456e2 = j1Var;
        if (context instanceof Activity) {
            this.B1 = ((ViewGroup) ((Activity) context).getWindow().getDecorView()).findViewById(android.R.id.content);
        }
        f(this.f198460h);
    }
}
