package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.textstatus.ui.e1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import com.tencent.mm.ui.base.preference.Preference;
import dq4.b;
import dq4.c;
import fy0.j;
import ia0.f1;
import is4.a;
import ja0.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import kotlin.jvm.internal.o;
import p14.e;
import rg0.j1;
import rt.z;
import s14.f;
import s44.i0;
import s44.r1;
import v14.j0;

/* loaded from: classes9.dex */
public class AccountInfoPreference extends Preference {
    public SpannableString K;
    public String L;
    public String M;
    public View N;
    public View P;
    public View Q;
    public View R;
    public View S;
    public i0 T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public NoMeasuredTextView Y;
    public ImageView Z;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f180618l1;

    /* renamed from: p0, reason: collision with root package name */
    public RelativeLayout f180619p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f180620p1;

    /* renamed from: q1, reason: collision with root package name */
    public View.OnLayoutChangeListener f180621q1;

    /* renamed from: r1, reason: collision with root package name */
    public View.OnClickListener f180622r1;

    /* renamed from: s1, reason: collision with root package name */
    public final View.OnClickListener f180623s1;

    /* renamed from: x0, reason: collision with root package name */
    public FrameLayout f180624x0;

    /* renamed from: y0, reason: collision with root package name */
    public LinearLayout f180625y0;

    public AccountInfoPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        this.R = view;
        View.OnLayoutChangeListener onLayoutChangeListener = this.f180621q1;
        this.f180621q1 = onLayoutChangeListener;
        if (onLayoutChangeListener != null) {
            view.addOnLayoutChangeListener(onLayoutChangeListener);
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.a_4);
        if (this.L != null && imageView != null && j1.a()) {
            ((w) ((z) n0.c(z.class))).aa(imageView, this.L);
        }
        View.OnClickListener onClickListener = this.f180623s1;
        imageView.setOnClickListener(onClickListener);
        NoMeasuredTextView noMeasuredTextView = (NoMeasuredTextView) view.findViewById(R.id.kbb);
        this.Y = noMeasuredTextView;
        String str = this.L;
        Context context = this.f186180d;
        if (str != null && noMeasuredTextView != null) {
            noMeasuredTextView.setShouldEllipsize(true);
            this.Y.i(0, a.h(context, R.dimen.f36666h3));
            if (!this.U) {
                if (this.W) {
                    this.Y.setTextColor(a.e(context, R.color.f36366ab0));
                } else {
                    this.Y.setTextColor(context.getResources().getColor(R.color.FG_0));
                }
            }
            NoMeasuredTextView noMeasuredTextView2 = this.Y;
            CharSequence charSequence = this.K;
            if (charSequence == null) {
                charSequence = this.L;
            }
            noMeasuredTextView2.setText(charSequence);
            if (this.Y.getPaint() != null) {
                this.Y.getPaint().setFakeBoldText(true);
            }
        }
        TextView textView = (TextView) view.findViewById(R.id.ouv);
        if (this.M != null && textView != null) {
            textView.setText(context.getResources().getString(R.string.f45977i5, this.M));
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        textView.setOnClickListener(onClickListener);
        TextView textView2 = (TextView) view.findViewById(R.id.m47);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        view.findViewById(R.id.leo).setOnClickListener(new b(this));
        this.N = view.findViewById(R.id.gxn);
        this.P = view.findViewById(R.id.gxp);
        this.Q = view.findViewById(R.id.gxv);
        this.S = view.findViewById(R.id.ovx);
        if (this.Q != null) {
            int iF = (this.W || !this.X) ? a.f(context, R.dimen.a8f) : a.f(context, R.dimen.a8g);
            if (this.U) {
                iF = a.f(context, R.dimen.a8g);
            }
            View view2 = this.Q;
            view2.setPadding(view2.getPaddingLeft(), iF, this.Q.getPaddingRight(), this.Q.getPaddingBottom());
            if (this.U) {
                this.Q.setOnClickListener(onClickListener);
            } else {
                this.Q.setOnClickListener(this.f180622r1);
            }
        }
        View view3 = this.Q;
        i0 i0Var = this.T;
        if (i0Var == null) {
            if (r1.f() && (view instanceof RelativeLayout)) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                ((f1) ((k0) n0.c(k0.class))).getClass();
                o.g(context, "context");
                e1 e1Var = new e1(context, relativeLayout, (LinearLayout) view3, 0);
                View view4 = e1Var.f163893g;
                relativeLayout.addView(view4);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                layoutParams.addRule(3, R.id.gxv);
                e1Var.o2(this.L);
                this.T = e1Var;
            }
        } else if (((e1) i0Var).q(view, view3)) {
            ((e1) this.T).d();
            if (r1.f()) {
                RelativeLayout relativeLayout2 = (RelativeLayout) view;
                ((f1) ((k0) n0.c(k0.class))).getClass();
                o.g(context, "context");
                e1 e1Var2 = new e1(context, relativeLayout2, (LinearLayout) view3, 0);
                View view42 = e1Var2.f163893g;
                relativeLayout2.addView(view42);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view42.getLayoutParams();
                layoutParams2.width = -2;
                layoutParams2.height = -2;
                layoutParams2.addRule(3, R.id.gxv);
                e1Var2.o2(this.L);
                this.T = e1Var2;
            }
        }
        W(this.W, this.X, this.V);
        view.post(new c(this, view));
    }

    public void T() {
        m2.j("MicroMsg.AccountInfoPreference", "checkUnreadBubbleTip isListVisible:%s", Boolean.valueOf(this.f180618l1));
        V();
        if (this.f180620p1) {
            m2.j("MicroMsg.AccountInfoPreference", "checkUnreadBubbleTip mBubbleContentNewGroup.visible:%s, mStoryBubbleTipViews.visible:%s", Integer.valueOf(this.f180625y0.getVisibility()), Integer.valueOf(this.Z.getVisibility()));
        }
    }

    public void V() {
        m2.j("MicroMsg.AccountInfoPreference", "forceStopBubbleTip this:%s, bindView:%s", this, Boolean.valueOf(this.f180620p1));
        if (this.f180620p1) {
            this.f180619p0.setVisibility(8);
            ((e) n0.c(e.class)).getClass();
            if (f.f351463b.f()) {
                this.f180625y0.setVisibility(8);
                return;
            }
            this.Z.setVisibility(8);
            this.f180624x0.setVisibility(8);
            ((e) ((q14.f) n0.c(q14.f.class))).getClass();
            fy0.f fVar = j0.f377860a;
            ImageView anchor = this.Z;
            o.g(anchor, "anchor");
            ArrayList arrayList = j0.f377862c;
            Objects.toString(arrayList);
            j jVar = (j) j0.f377861b.get(anchor);
            if (jVar == null || !arrayList.contains(jVar)) {
                return;
            }
            m2.m("MicroMsg.StoryUIFactory", "stopUnreadBubbleConfetti", new Object[0]);
            jVar.g();
            arrayList.remove(jVar);
        }
    }

    public void W(boolean z16, boolean z17, boolean z18) {
        View view;
        this.W = z16;
        this.X = z17;
        this.V = z18;
        boolean zF = r1.f();
        this.U = zF;
        NoMeasuredTextView noMeasuredTextView = this.Y;
        Context context = this.f186180d;
        if (noMeasuredTextView != null && !zF) {
            if (z16) {
                noMeasuredTextView.setTextColor(a.e(context, R.color.f36366ab0));
            } else {
                noMeasuredTextView.setTextColor(context.getResources().getColor(R.color.FG_0));
            }
        }
        if (this.U && z18) {
            View view2 = this.P;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view3 = this.P;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (!this.U || z18) {
            View view4 = this.N;
            if (view4 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view5 = this.N;
            if (view5 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/pluginsdk/ui/preference/AccountInfoPreference", "updateAccountStoryStatus", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.U && (view = this.Q) != null) {
            view.setOnClickListener(this.f180623s1);
        }
        if (this.Q != null) {
            int iF = (z16 || !z17) ? a.f(context, R.dimen.a8f) : a.f(context, R.dimen.a8g);
            if (this.U) {
                iF = a.f(context, R.dimen.a8g);
            }
            View view6 = this.Q;
            view6.setPadding(view6.getPaddingLeft(), iF, this.Q.getPaddingRight(), this.Q.getPaddingBottom());
        }
    }

    public AccountInfoPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AccountInfoPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.T = null;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = true;
        this.Y = null;
        this.Z = null;
        this.f180619p0 = null;
        this.f180624x0 = null;
        this.f180625y0 = null;
        this.f180618l1 = true;
        this.f180620p1 = false;
        this.f180621q1 = null;
        this.f180622r1 = null;
        this.f180623s1 = new dq4.a(this);
    }
}
