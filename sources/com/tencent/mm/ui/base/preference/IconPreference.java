package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.setting.ui.setting.pf;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class IconPreference extends Preference {
    public TextView A1;
    public TextView B1;
    public TextView C1;
    public ImageView D1;
    public boolean E1;
    public String F1;
    public final int G1;
    public final int H1;
    public final Context I1;
    public boolean J1;
    public TextView K;
    public boolean K1;
    public int L;
    public int L1;
    public Drawable M;
    public boolean M1;
    public ImageView N;
    public boolean N1;
    public View O1;
    public int P;
    public t P1;
    public Drawable Q;
    public ImageView R;
    public RelativeLayout.LayoutParams S;
    public Drawable T;
    public String U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public String Z;

    /* renamed from: l1, reason: collision with root package name */
    public int f186154l1;

    /* renamed from: p0, reason: collision with root package name */
    public String f186155p0;

    /* renamed from: p1, reason: collision with root package name */
    public int f186156p1;

    /* renamed from: q1, reason: collision with root package name */
    public Bitmap f186157q1;

    /* renamed from: r1, reason: collision with root package name */
    public int f186158r1;

    /* renamed from: s1, reason: collision with root package name */
    public int f186159s1;

    /* renamed from: t1, reason: collision with root package name */
    public int f186160t1;

    /* renamed from: u1, reason: collision with root package name */
    public final int f186161u1;

    /* renamed from: v1, reason: collision with root package name */
    public ImageView f186162v1;

    /* renamed from: w1, reason: collision with root package name */
    public ViewGroup f186163w1;

    /* renamed from: x0, reason: collision with root package name */
    public int f186164x0;

    /* renamed from: x1, reason: collision with root package name */
    public View f186165x1;

    /* renamed from: y0, reason: collision with root package name */
    public int f186166y0;

    /* renamed from: y1, reason: collision with root package name */
    public View f186167y1;

    /* renamed from: z1, reason: collision with root package name */
    public TextView f186168z1;

    public IconPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        this.K = (TextView) view.findViewById(R.id.summary);
        ImageView imageView = (ImageView) view.findViewById(com.tencent.mm.R.id.h9o);
        this.D1 = imageView;
        Context context = this.f186180d;
        if (imageView != null) {
            Drawable drawable = this.T;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                this.D1.setVisibility(0);
            } else if (this.f186187n != 0) {
                Drawable drawable2 = context.getResources().getDrawable(this.f186187n);
                this.T = drawable2;
                imageView.setImageDrawable(drawable2);
                this.D1.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            int i16 = this.f186188o;
            if (i16 != 0) {
                this.D1.getDrawable().setColorFilter(i16, PorterDuff.Mode.SRC_ATOP);
            } else if (this.D1.getDrawable() != null) {
                this.D1.getDrawable().clearColorFilter();
            }
            if (this.E1) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.D1.getLayoutParams();
                layoutParams.topMargin = lk.e(context, com.tencent.mm.R.dimen.f36506cn);
                layoutParams.gravity = 48;
                this.D1.setLayoutParams(layoutParams);
            } else {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.D1.getLayoutParams();
                layoutParams2.topMargin = 0;
                layoutParams2.gravity = 16;
                this.D1.setLayoutParams(layoutParams2);
            }
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(com.tencent.mm.R.id.jlx);
        int i17 = this.H1;
        if (i17 > 0) {
            linearLayout.setMinimumHeight(i17);
        }
        int i18 = this.G1;
        if (i18 != -1) {
            linearLayout.setMinimumHeight(i18);
        }
        TextView textView = (TextView) view.findViewById(com.tencent.mm.R.id.o58);
        this.C1 = textView;
        Context context2 = this.I1;
        if (textView != null) {
            if (this.K1) {
                textView.setCompoundDrawablesWithIntrinsicBounds(com.tencent.mm.R.drawable.b8i, 0, 0, 0);
                this.C1.setCompoundDrawablePadding((int) context2.getResources().getDimension(com.tencent.mm.R.dimen.f36735j3));
            } else {
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            this.C1.setVisibility(this.W);
            this.C1.setText(this.U);
            oj.p0(this.C1.getPaint());
            int i19 = this.V;
            if (i19 != -1) {
                if (i19 == com.tencent.mm.R.drawable.asx) {
                    this.C1.setTextSize(0, is4.a.f(context, com.tencent.mm.R.dimen.f37438ad4) * is4.a.m(context2));
                } else {
                    this.C1.setTextSize(0, is4.a.f(context, com.tencent.mm.R.dimen.f37437ad3) * is4.a.m(context2));
                }
                this.C1.setBackgroundDrawable(context2.getResources().getDrawable(this.V));
            }
        }
        TextView textView2 = (TextView) view.findViewById(this.N1 ? com.tencent.mm.R.id.o59 : com.tencent.mm.R.id.o5_);
        this.B1 = textView2;
        if (textView2 != null) {
            textView2.setVisibility(this.f186166y0);
            this.B1.setText(this.f186155p0);
            if (this.f186164x0 != -1) {
                this.B1.setBackgroundDrawable(context2.getResources().getDrawable(this.f186164x0));
                if (this.f186164x0 == com.tencent.mm.R.drawable.asx) {
                    this.B1.setTextSize(0, is4.a.f(context2, com.tencent.mm.R.dimen.f37438ad4) * is4.a.m(context2));
                }
            }
            if (this.f186154l1 != -1) {
                this.B1.setTextSize(0, is4.a.f(context2, r3) * is4.a.m(context2));
            }
            int i26 = this.f186156p1;
            if (i26 != -1) {
                this.B1.setTextColor(i26);
            }
            if (this.J1) {
                this.B1.setCompoundDrawablesWithIntrinsicBounds(0, 0, com.tencent.mm.R.drawable.b8i, 0);
                this.B1.setCompoundDrawablePadding((int) context2.getResources().getDimension(com.tencent.mm.R.dimen.f36735j3));
            } else {
                this.B1.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
        }
        ImageView imageView2 = (ImageView) view.findViewById(com.tencent.mm.R.id.o4r);
        this.f186162v1 = imageView2;
        imageView2.setVisibility(this.X);
        int i27 = this.L1;
        if (i27 != -1) {
            this.f186162v1.setImageResource(i27);
        }
        this.R = (ImageView) view.findViewById(com.tencent.mm.R.id.h_s);
        this.f186163w1 = (ViewGroup) view.findViewById(com.tencent.mm.R.id.m4_);
        View viewFindViewById = view.findViewById(com.tencent.mm.R.id.m3q);
        this.f186167y1 = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f186161u1));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(com.tencent.mm.R.id.m47);
        this.f186165x1 = viewFindViewById2;
        int i28 = this.f186160t1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i28));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/base/preference/IconPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Bitmap bitmap = this.f186157q1;
        if (bitmap != null) {
            this.R.setImageBitmap(bitmap);
        } else {
            int i29 = this.P;
            if (i29 != -1) {
                this.R.setImageResource(i29);
            } else {
                Drawable drawable3 = this.Q;
                if (drawable3 != null) {
                    this.R.setImageDrawable(drawable3);
                }
            }
        }
        ImageView imageView3 = (ImageView) view.findViewById(com.tencent.mm.R.id.rrl);
        this.N = imageView3;
        if (imageView3 != null) {
            Drawable drawable4 = this.M;
            if (drawable4 != null) {
                imageView3.setImageDrawable(drawable4);
            }
            this.N.setVisibility(this.L);
        }
        this.R.setVisibility(this.f186158r1);
        this.f186163w1.setVisibility(this.f186159s1);
        RelativeLayout.LayoutParams layoutParams3 = this.S;
        if (layoutParams3 != null) {
            this.R.setLayoutParams(layoutParams3);
        }
        this.f186168z1 = (TextView) view.findViewById(R.id.title);
        TextView textView3 = (TextView) view.findViewById(com.tencent.mm.R.id.f40666cu2);
        this.A1 = textView3;
        if (textView3 != null) {
            textView3.setVisibility(this.Y);
            this.A1.setText(this.Z);
            if (this.M1) {
                this.A1.setTextColor(context2.getResources().getColor(com.tencent.mm.R.color.f35727k4));
            } else {
                this.A1.setTextColor(context2.getResources().getColor(com.tencent.mm.R.color.f35705jj));
            }
        }
        TextView textView4 = this.f186168z1;
        if (textView4 != null) {
            if (this.M1) {
                textView4.setTextColor(context2.getResources().getColor(com.tencent.mm.R.color.f35727k4));
            } else {
                textView4.setTextColor(context2.getResources().getColor(com.tencent.mm.R.color.FG_0));
            }
        }
        view.setEnabled(!this.M1);
        t tVar = this.P1;
        if (tVar != null) {
            pf pfVar = (pf) tVar;
            pfVar.getClass();
            TextView textView5 = (TextView) view.findViewById(R.id.summary);
            IconPreference iconPreference = pfVar.f151910a;
            if (textView5 != null) {
                textView5.setTextSize(0, is4.a.f(iconPreference.f186180d, com.tencent.mm.R.dimen.f36392r) * is4.a.m(iconPreference.f186180d));
                textView5.setGravity(8388613);
                textView5.setEllipsize(TextUtils.TruncateAt.END);
            }
            TextView textView6 = (TextView) view.findViewById(R.id.title);
            if (textView6 != null) {
                textView6.setTextSize(0, is4.a.f(iconPreference.f186180d, com.tencent.mm.R.dimen.f36392r) * is4.a.m(iconPreference.f186180d));
                textView6.setMaxLines(1);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(com.tencent.mm.R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, T(), viewGroup2);
        this.O1 = viewG;
        String str = this.F1;
        if (str != null && str.length() > 0) {
            this.O1.setContentDescription(this.F1);
        }
        return this.O1;
    }

    public int T() {
        return com.tencent.mm.R.layout.bzh;
    }

    public void V() {
        TextView textView = this.B1;
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(r2, com.tencent.mm.R.dimen.f36736j4) * is4.a.m(this.I1));
            this.B1.setBackground(null);
        }
    }

    public void W(String str) {
        this.Z = str;
        TextView textView = this.A1;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void X(int i16) {
        this.Y = i16;
        TextView textView = this.A1;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public void Y(Bitmap bitmap) {
        this.f186157q1 = bitmap;
        this.P = -1;
        this.Q = null;
        ImageView imageView = this.R;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }

    public void Z(int i16) {
        this.P = i16;
        this.f186157q1 = null;
        ImageView imageView = this.R;
        if (imageView != null) {
            imageView.setImageResource(i16);
        }
    }

    public void a0(int i16) {
        this.f186158r1 = i16;
        ImageView imageView = this.R;
        if (imageView != null) {
            imageView.setVisibility(i16);
        }
    }

    public void b0(int i16) {
        this.f186160t1 = i16;
        View view = this.f186165x1;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/preference/IconPreference", "setRightProspectVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/base/preference/IconPreference", "setRightProspectVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void c0(int i16, int i17) {
        ViewGroup viewGroup = this.f186163w1;
        if (viewGroup != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewGroup.getLayoutParams();
            layoutParams.height = i17;
            layoutParams.width = i16;
            this.f186163w1.setLayoutParams(layoutParams);
        }
    }

    public void d0(int i16) {
        this.f186159s1 = i16;
        ViewGroup viewGroup = this.f186163w1;
        if (viewGroup != null) {
            viewGroup.setVisibility(i16);
        }
    }

    public void f0(int i16, int i17) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i16, i17);
        this.S = layoutParams;
        layoutParams.addRule(13);
        ImageView imageView = this.R;
        if (imageView == null) {
            return;
        }
        imageView.setLayoutParams(this.S);
    }

    public void g0(int i16) {
        this.W = i16;
        TextView textView = this.C1;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public void h0(int i16) {
        this.f186166y0 = i16;
        TextView textView = this.B1;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public void i0(int i16) {
        this.X = i16;
        ImageView imageView = this.f186162v1;
        if (imageView != null) {
            imageView.setVisibility(i16);
        }
    }

    public void j0(String str, int i16, int i17) {
        this.f186155p0 = str;
        this.f186164x0 = i16;
        this.f186156p1 = i17;
        TextView textView = this.B1;
        if (textView != null) {
            textView.setText(str);
            if (i16 != -1) {
                TextView textView2 = this.B1;
                Context context = this.I1;
                textView2.setBackgroundDrawable(context.getResources().getDrawable(i16));
                if (this.f186164x0 == com.tencent.mm.R.drawable.asx) {
                    this.B1.setTextSize(0, is4.a.f(context, com.tencent.mm.R.dimen.f37438ad4) * is4.a.m(context));
                }
            }
            this.B1.setTextColor(i17);
        }
    }

    public void k0(boolean z16) {
        this.J1 = z16;
        TextView textView = this.B1;
        if (textView != null) {
            if (!z16) {
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, com.tencent.mm.R.drawable.b8i, 0);
                this.B1.setCompoundDrawablePadding((int) this.I1.getResources().getDimension(com.tencent.mm.R.dimen.f36735j3));
            }
        }
    }

    public void l0(String str, int i16) {
        this.U = str;
        this.V = i16;
        TextView textView = this.C1;
        if (textView != null) {
            if (str != null) {
                textView.setText(str);
            }
            if (this.V != -1) {
                this.C1.setBackgroundDrawable(this.I1.getResources().getDrawable(this.V));
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public String w() {
        return !TextUtils.isEmpty(this.f186155p0) ? this.f186155p0 : super.w();
    }

    public IconPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IconPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = 8;
        this.N = null;
        this.P = -1;
        this.R = null;
        this.U = "";
        this.V = -1;
        this.W = 8;
        this.X = 8;
        this.Y = 8;
        this.Z = "";
        this.f186155p0 = "";
        this.f186164x0 = -1;
        this.f186166y0 = 8;
        this.f186154l1 = -1;
        this.f186156p1 = -1;
        this.f186157q1 = null;
        this.f186158r1 = 8;
        this.f186159s1 = 8;
        this.f186160t1 = 8;
        this.f186161u1 = 8;
        this.f186162v1 = null;
        this.f186163w1 = null;
        this.f186165x1 = null;
        this.f186167y1 = null;
        this.G1 = -1;
        this.H1 = -1;
        this.J1 = false;
        this.K1 = false;
        this.L1 = -1;
        this.M1 = false;
        this.N1 = false;
        this.P1 = null;
        this.I1 = context;
        this.H1 = a3.f181960a.getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36686ho);
        this.G = com.tencent.mm.R.layout.byv;
    }
}
