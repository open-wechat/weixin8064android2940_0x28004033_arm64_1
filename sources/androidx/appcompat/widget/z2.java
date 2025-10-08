package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class z2 implements x0 {

    /* renamed from: a */
    public final Toolbar f5606a;

    /* renamed from: b */
    public int f5607b;

    /* renamed from: c */
    public View f5608c;

    /* renamed from: d */
    public View f5609d;

    /* renamed from: e */
    public Drawable f5610e;

    /* renamed from: f */
    public Drawable f5611f;

    /* renamed from: g */
    public Drawable f5612g;

    /* renamed from: h */
    public boolean f5613h;

    /* renamed from: i */
    public CharSequence f5614i;

    /* renamed from: j */
    public CharSequence f5615j;

    /* renamed from: k */
    public CharSequence f5616k;

    /* renamed from: l */
    public Window.Callback f5617l;

    /* renamed from: m */
    public boolean f5618m;

    /* renamed from: n */
    public q f5619n;

    /* renamed from: o */
    public int f5620o;

    /* renamed from: p */
    public Drawable f5621p;

    public z2(Toolbar toolbar, boolean z16) {
        Drawable drawable;
        this.f5620o = 0;
        this.f5606a = toolbar;
        this.f5614i = toolbar.getTitle();
        this.f5615j = toolbar.getSubtitle();
        this.f5613h = this.f5614i != null;
        this.f5612g = toolbar.getNavigationIcon();
        q2 q2VarL = q2.l(toolbar.getContext(), null, g0.a.f234455a, R.attr.o, 0);
        int i16 = 15;
        this.f5621p = q2VarL.e(15);
        if (z16) {
            CharSequence charSequenceJ = q2VarL.j(27);
            if (!TextUtils.isEmpty(charSequenceJ)) {
                this.f5613h = true;
                this.f5614i = charSequenceJ;
                if ((this.f5607b & 8) != 0) {
                    toolbar.setTitle(charSequenceJ);
                }
            }
            CharSequence charSequenceJ2 = q2VarL.j(25);
            if (!TextUtils.isEmpty(charSequenceJ2)) {
                this.f5615j = charSequenceJ2;
                if ((this.f5607b & 8) != 0) {
                    toolbar.setSubtitle(charSequenceJ2);
                }
            }
            Drawable drawableE = q2VarL.e(20);
            if (drawableE != null) {
                this.f5611f = drawableE;
                h();
            }
            Drawable drawableE2 = q2VarL.e(17);
            if (drawableE2 != null) {
                this.f5610e = drawableE2;
                h();
            }
            if (this.f5612g == null && (drawable = this.f5621p) != null) {
                this.f5612g = drawable;
                if ((this.f5607b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            d(q2VarL.h(10, 0));
            int i17 = q2VarL.i(9, 0);
            if (i17 != 0) {
                c(LayoutInflater.from(toolbar.getContext()).inflate(i17, (ViewGroup) toolbar, false));
                d(this.f5607b | 16);
            }
            int layoutDimension = q2VarL.f5552b.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int iC = q2VarL.c(7, -1);
            int iC2 = q2VarL.c(3, -1);
            if (iC >= 0 || iC2 >= 0) {
                int iMax = Math.max(iC, 0);
                int iMax2 = Math.max(iC2, 0);
                if (toolbar.f5356z == null) {
                    toolbar.f5356z = new q1();
                }
                toolbar.f5356z.a(iMax, iMax2);
            }
            int i18 = q2VarL.i(28, 0);
            if (i18 != 0) {
                Context context = toolbar.getContext();
                toolbar.f5348r = i18;
                TextView textView = toolbar.f5338e;
                if (textView != null) {
                    textView.setTextAppearance(context, i18);
                }
            }
            int i19 = q2VarL.i(26, 0);
            if (i19 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f5349s = i19;
                TextView textView2 = toolbar.f5339f;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, i19);
                }
            }
            int i26 = q2VarL.i(22, 0);
            if (i26 != 0) {
                toolbar.setPopupTheme(i26);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f5621p = toolbar.getNavigationIcon();
            } else {
                i16 = 11;
            }
            this.f5607b = i16;
        }
        q2VarL.m();
        if (R.string.b9 != this.f5620o) {
            this.f5620o = R.string.b9;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i27 = this.f5620o;
                String string = i27 != 0 ? a().getString(i27) : null;
                this.f5616k = string;
                if ((this.f5607b & 4) != 0) {
                    if (TextUtils.isEmpty(string)) {
                        toolbar.setNavigationContentDescription(this.f5620o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f5616k);
                    }
                }
            }
        }
        this.f5616k = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new x2(this));
    }

    public Context a() {
        return this.f5606a.getContext();
    }

    public boolean b() {
        ActionMenuView actionMenuView = this.f5606a.f5337d;
        if (actionMenuView == null) {
            return false;
        }
        q qVar = actionMenuView.f5193z;
        return qVar != null && qVar.l();
    }

    public void c(View view) {
        View view2 = this.f5609d;
        Toolbar toolbar = this.f5606a;
        if (view2 != null && (this.f5607b & 16) != 0) {
            toolbar.removeView(view2);
        }
        this.f5609d = view;
        if (view == null || (this.f5607b & 16) == 0) {
            return;
        }
        toolbar.addView(view);
    }

    public void d(int i16) {
        View view;
        int i17 = this.f5607b ^ i16;
        this.f5607b = i16;
        if (i17 != 0) {
            int i18 = i17 & 4;
            Toolbar toolbar = this.f5606a;
            if (i18 != 0) {
                if ((i16 & 4) != 0 && (i16 & 4) != 0) {
                    if (TextUtils.isEmpty(this.f5616k)) {
                        toolbar.setNavigationContentDescription(this.f5620o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f5616k);
                    }
                }
                if ((this.f5607b & 4) != 0) {
                    Drawable drawable = this.f5612g;
                    if (drawable == null) {
                        drawable = this.f5621p;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i17 & 3) != 0) {
                h();
            }
            if ((i17 & 8) != 0) {
                if ((i16 & 8) != 0) {
                    toolbar.setTitle(this.f5614i);
                    toolbar.setSubtitle(this.f5615j);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i17 & 16) == 0 || (view = this.f5609d) == null) {
                return;
            }
            if ((i16 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public void e(int i16) {
        this.f5610e = i16 != 0 ? h0.a.a(a(), i16) : null;
        h();
    }

    public void f(Menu menu, l0.f0 f0Var) {
        q qVar = this.f5619n;
        Toolbar toolbar = this.f5606a;
        if (qVar == null) {
            q qVar2 = new q(toolbar.getContext());
            this.f5619n = qVar2;
            qVar2.f294864o = R.id.fk;
        }
        q qVar3 = this.f5619n;
        qVar3.f294860h = f0Var;
        l0.r rVar = (l0.r) menu;
        if (rVar == null && toolbar.f5337d == null) {
            return;
        }
        toolbar.d();
        l0.r rVar2 = toolbar.f5337d.f5189v;
        if (rVar2 == rVar) {
            return;
        }
        if (rVar2 != null) {
            rVar2.r(toolbar.Q);
            rVar2.r(toolbar.R);
        }
        if (toolbar.R == null) {
            toolbar.R = new u2(toolbar);
        }
        qVar3.f5538x = true;
        if (rVar != null) {
            rVar.b(qVar3, toolbar.f5346p);
            rVar.b(toolbar.R, toolbar.f5346p);
        } else {
            qVar3.b(toolbar.f5346p, null);
            toolbar.R.b(toolbar.f5346p, null);
            qVar3.e(true);
            toolbar.R.e(true);
        }
        toolbar.f5337d.setPopupTheme(toolbar.f5347q);
        toolbar.f5337d.setPresenter(qVar3);
        toolbar.Q = qVar3;
    }

    public g4.b2 g(int i16, long j16) {
        g4.b2 b2VarA = g4.o1.a(this.f5606a);
        b2VarA.a(i16 == 0 ? 1.0f : 0.0f);
        b2VarA.c(j16);
        b2VarA.d(new y2(this, i16));
        return b2VarA;
    }

    public final void h() {
        Drawable drawable;
        int i16 = this.f5607b;
        if ((i16 & 2) == 0) {
            drawable = null;
        } else if ((i16 & 1) == 0 || (drawable = this.f5611f) == null) {
            drawable = this.f5610e;
        }
        this.f5606a.setLogo(drawable);
    }
}
