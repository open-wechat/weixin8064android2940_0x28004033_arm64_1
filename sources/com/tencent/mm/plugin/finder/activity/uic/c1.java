package com.tencent.mm.plugin.finder.activity.uic;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r3;
import dz0.qa;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import md2.k4;

/* loaded from: classes7.dex */
public final class c1 extends UIComponent implements w3 {
    public static final i0 N = new i0(null);
    public static final oh5.g P = oh5.h.a(h0.f96388d);
    public String A;
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public String G;
    public String H;
    public z3 I;

    /* renamed from: J */
    public final oh5.g f96352J;
    public final oh5.g K;
    public final oh5.g L;
    public final oh5.g M;

    /* renamed from: d */
    public TextView f96353d;

    /* renamed from: e */
    public MMEditText f96354e;

    /* renamed from: f */
    public MMEditText f96355f;

    /* renamed from: g */
    public TextView f96356g;

    /* renamed from: h */
    public ImageView f96357h;

    /* renamed from: i */
    public ScrollView f96358i;

    /* renamed from: m */
    public Button f96359m;

    /* renamed from: n */
    public TextView f96360n;

    /* renamed from: o */
    public LinearLayout f96361o;

    /* renamed from: p */
    public RelativeLayout f96362p;

    /* renamed from: q */
    public TextView f96363q;

    /* renamed from: r */
    public CheckBox f96364r;

    /* renamed from: s */
    public ViewGroup f96365s;

    /* renamed from: t */
    public TextView f96366t;

    /* renamed from: u */
    public TextView f96367u;

    /* renamed from: v */
    public TextView f96368v;

    /* renamed from: w */
    public long f96369w;

    /* renamed from: x */
    public String f96370x;

    /* renamed from: y */
    public int f96371y;

    /* renamed from: z */
    public int f96372z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96370x = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.G = "";
        this.H = "";
        this.f96352J = oh5.h.a(new y0(this));
        this.K = oh5.h.a(new z0(this));
        this.L = oh5.h.a(new n0(this));
        this.M = oh5.h.a(new o0(this));
    }

    public static final void B3(c1 c1Var, boolean z16) {
        MMEditText mMEditText = c1Var.f96355f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        int paddingBottom = mMEditText.getPaddingBottom();
        if (z16 && paddingBottom == c1Var.F) {
            m2.j("FinderActivityPostUIC", "animateDesc isBig:" + paddingBottom + " paddingBottom:" + paddingBottom + " return", null);
            return;
        }
        if (!z16 && paddingBottom == c1Var.E) {
            m2.j("FinderActivityPostUIC", "animateDesc isBig:" + paddingBottom + " paddingBottom:" + paddingBottom + " return", null);
            return;
        }
        MMEditText mMEditText2 = c1Var.f96355f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        int paddingStart = mMEditText2.getPaddingStart();
        MMEditText mMEditText3 = c1Var.f96355f;
        if (mMEditText3 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        int paddingTop = mMEditText3.getPaddingTop();
        MMEditText mMEditText4 = c1Var.f96355f;
        if (mMEditText4 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        int paddingEnd = mMEditText4.getPaddingEnd();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(paddingBottom, z16 ? c1Var.F : c1Var.E);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new j0(c1Var, paddingStart, paddingTop, paddingEnd));
        valueAnimatorOfInt.start();
    }

    public static final void C3(c1 c1Var) {
        AppCompatActivity activity = c1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        r3 r3Var = ((h1) d05.z.f207384a.a(activity).a(h1.class)).f96389d;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        r3Var.dismiss();
    }

    public static final void D3(c1 c1Var, int i16, int i17) {
        CheckBox checkBox = c1Var.f96364r;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        if (checkBox.isChecked()) {
            boolean z16 = false;
            if (1 <= i16 && i16 < 11) {
                if (1 <= i17 && i17 <= i0.a(N)) {
                    z16 = true;
                }
                if (z16) {
                    Button button = c1Var.f96359m;
                    if (button == null) {
                        kotlin.jvm.internal.o.o("postBtn");
                        throw null;
                    }
                    button.setBackgroundResource(R.drawable.jk);
                    Button button2 = c1Var.f96359m;
                    if (button2 != null) {
                        button2.setTextColor(c1Var.getResources().getColor(R.color.gj));
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("postBtn");
                        throw null;
                    }
                }
            }
        }
        Button button3 = c1Var.f96359m;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("postBtn");
            throw null;
        }
        button3.setBackgroundResource(R.drawable.jy);
        Button button4 = c1Var.f96359m;
        if (button4 != null) {
            button4.setTextColor(c1Var.getResources().getColor(R.color.gg));
        } else {
            kotlin.jvm.internal.o.o("postBtn");
            throw null;
        }
    }

    public final void E3(pj0.d dVar) {
        MMEditText mMEditText = this.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        String string = mMEditText.getText().toString();
        MMEditText mMEditText2 = this.f96355f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        String string2 = mMEditText2.getText().toString();
        this.G = dVar instanceof im2.g0 ? ((im2.g0) dVar).f270967g : "";
        CheckBox checkBox = this.f96364r;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        checkBox.setEnabled(false);
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ap.m0.j((ap.i) mVarC, this.B, string, string2, this.G, this.f96369w, 0, new l0(this), new m0(this), 32, null);
    }

    public final void F3(boolean z16) throws Resources.NotFoundException {
        String string = getContext().getResources().getString(R.string.ci_);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = getResources().getString(R.string.cj6, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new rj(string2, getResources().getColor(R.color.uf), getContext().getResources().getColor(R.color.a9e), false, false, new a1(this)), string2.length() - string.length(), string2.length(), 17);
        if (z16) {
            TextView textView = this.f96363q;
            if (textView != null) {
                textView.setTextColor(getResources().getColor(R.color.BW_100_Alpha_0_5));
            }
        } else {
            TextView textView2 = this.f96363q;
            if (textView2 != null) {
                textView2.setTextColor(getResources().getColor(R.color.FG_1));
            }
        }
        if (z16) {
            CheckBox checkBox = this.f96364r;
            if (checkBox == null) {
                kotlin.jvm.internal.o.o("announceCheckBox");
                throw null;
            }
            checkBox.setBackgroundResource(R.drawable.aoh);
        } else {
            CheckBox checkBox2 = this.f96364r;
            if (checkBox2 == null) {
                kotlin.jvm.internal.o.o("announceCheckBox");
                throw null;
            }
            checkBox2.setBackgroundResource(R.drawable.aoe);
        }
        TextView textView3 = this.f96363q;
        if (textView3 != null) {
            textView3.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
        }
        TextView textView4 = this.f96363q;
        if (textView4 == null) {
            return;
        }
        textView4.setText(spannableString);
    }

    public final void G3(int i16) {
        MMEditText mMEditText = this.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        mMEditText.setTextColor(i16);
        MMEditText mMEditText2 = this.f96355f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText2.setTextColor(i16);
        TextView textView = this.f96353d;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleText");
            throw null;
        }
        textView.setTextColor(i16);
        TextView textView2 = this.f96366t;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        textView2.setTextColor(i16);
        TextView textView3 = this.f96360n;
        if (textView3 != null) {
            textView3.setTextColor(i16);
        } else {
            kotlin.jvm.internal.o.o("selectTimeText");
            throw null;
        }
    }

    public final void I3(boolean z16, int i16) {
        oh5.g gVar = this.L;
        if (!z16) {
            View view = (View) ((oh5.n) gVar).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC", "showErrorTips", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC", "showErrorTips", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC", "showErrorTips", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC", "showErrorTips", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oh5.g gVar2 = this.M;
        if (i16 == -4066) {
            ((TextView) ((oh5.n) gVar2).getValue()).setText(R.string.cie);
        } else if (i16 != -4055) {
            ((TextView) ((oh5.n) gVar2).getValue()).setText(R.string.cig);
        } else {
            ((TextView) ((oh5.n) gVar2).getValue()).setText(R.string.cif);
        }
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        int iIntValue = ((Number) ((oh5.n) this.K).getValue()).intValue() - i16;
        oh5.g gVar = this.f96352J;
        if (iIntValue < ((Number) ((oh5.n) gVar).getValue()).intValue()) {
            iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
        }
        LinearLayout linearLayout = this.f96361o;
        if (linearLayout != null) {
            linearLayout.setMinimumHeight(iIntValue);
        } else {
            kotlin.jvm.internal.o.o("profileLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String strValueOf;
        View viewFindViewById = getActivity().findViewById(R.id.e9b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f96358i = (ScrollView) viewFindViewById;
        String stringExtra = getIntent().getStringExtra("key_nick_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.A = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_user_name");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.B = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_activity_name");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.C = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("key_activity_desc");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.D = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("key_activity_local_cover_url");
        this.H = stringExtra5 != null ? stringExtra5 : "";
        getIntent().getIntExtra("key_activity_type", 101);
        boolean z16 = x8.f182599a;
        this.E = (int) getResources().getDimension(R.dimen.cn);
        this.F = (int) getResources().getDimension(R.dimen.dd);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity activity = getActivity();
        String str = this.A;
        ((w90.e) xVar).getClass();
        String string = com.tencent.mm.pluginsdk.ui.span.a0.i(activity, str).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        View viewFindViewById2 = getActivity().findViewById(R.id.e95);
        ((TextView) viewFindViewById2).setOnClickListener(new q0(this));
        kotlin.jvm.internal.o.f(viewFindViewById2, "apply(...)");
        this.f96366t = (TextView) viewFindViewById2;
        View viewFindViewById3 = getActivity().findViewById(R.id.e9c);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f96353d = textView;
        oj.o0(textView.getPaint(), 0.8f);
        AppCompatActivity activity2 = getActivity();
        View viewFindViewById4 = activity2.findViewById(R.id.e98);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f96354e = (MMEditText) viewFindViewById4;
        if (!TextUtils.isEmpty(this.C)) {
            MMEditText mMEditText = this.f96354e;
            if (mMEditText == null) {
                kotlin.jvm.internal.o.o("nameEdit");
                throw null;
            }
            mMEditText.setText(this.C);
        }
        View viewFindViewById5 = activity2.findViewById(R.id.e96);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f96355f = (MMEditText) viewFindViewById5;
        if (!TextUtils.isEmpty(this.D)) {
            MMEditText mMEditText2 = this.f96355f;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("descEdit");
                throw null;
            }
            mMEditText2.setText(this.D);
        }
        View viewFindViewById6 = activity2.findViewById(R.id.iw);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f96356g = (TextView) viewFindViewById6;
        View viewFindViewById7 = activity2.findViewById(R.id.ip);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f96357h = (ImageView) viewFindViewById7;
        TextView textView2 = this.f96356g;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("nickNameText");
            throw null;
        }
        textView2.setText(string);
        String stringExtra6 = getIntent().getStringExtra("key_avatar_url");
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(stringExtra6, null, 2, null);
        ImageView imageView = this.f96357h;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("avatarImage");
            throw null;
        }
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        StringBuilder sb6 = new StringBuilder("nameEdit size ");
        MMEditText mMEditText3 = this.f96354e;
        if (mMEditText3 == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        sb6.append(mMEditText3.getTextSize());
        sb6.append("  descEdit size ");
        MMEditText mMEditText4 = this.f96355f;
        if (mMEditText4 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        sb6.append(mMEditText4.getTextSize());
        m2.j("FinderActivityPostUIC", sb6.toString(), null);
        p0 p0Var = new p0(this);
        MMEditText mMEditText5 = this.f96354e;
        if (mMEditText5 == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        mMEditText5.setOnTouchListener(p0Var);
        MMEditText mMEditText6 = this.f96355f;
        if (mMEditText6 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText6.setOnTouchListener(p0Var);
        View viewFindViewById8 = getActivity().findViewById(R.id.jc);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f96361o = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = getActivity().findViewById(R.id.hz);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f96362p = (RelativeLayout) viewFindViewById9;
        View viewFindViewById10 = getActivity().findViewById(R.id.e94);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        Button button = (Button) viewFindViewById10;
        this.f96359m = button;
        button.setOnClickListener(new r0(this));
        this.f96363q = (TextView) getActivity().findViewById(R.id.i0);
        View viewFindViewById11 = getActivity().findViewById(R.id.i1);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f96364r = (CheckBox) viewFindViewById11;
        View viewFindViewById12 = getActivity().findViewById(R.id.i2);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f96365s = (ViewGroup) viewFindViewById12;
        CheckBox checkBox = this.f96364r;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        Object objM = rg0.j1.u().d().m(y2.USERINFO_FINDER_POST_ACTIVITY_READ_LICENSE_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        checkBox.setChecked(((Boolean) objM).booleanValue());
        ViewGroup viewGroup = this.f96365s;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("announceCheckBoxContainer");
            throw null;
        }
        viewGroup.setOnClickListener(new s0(this));
        CheckBox checkBox2 = this.f96364r;
        if (checkBox2 == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        checkBox2.setOnCheckedChangeListener(new t0(this));
        F3(false);
        MMEditText mMEditText7 = this.f96354e;
        if (mMEditText7 == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        mMEditText7.addTextChangedListener(new u0(this));
        MMEditText mMEditText8 = this.f96354e;
        if (mMEditText8 == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        oj.o0(mMEditText8.getPaint(), 0.8f);
        this.f96367u = (TextView) getActivity().findViewById(R.id.e99);
        this.f96368v = (TextView) getActivity().findViewById(R.id.e97);
        MMEditText mMEditText9 = this.f96355f;
        if (mMEditText9 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText9.addTextChangedListener(new v0(this));
        View viewFindViewById13 = getActivity().findViewById(R.id.e9i);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById13;
        this.f96360n = textView3;
        textView3.setOnClickListener(new w0(this));
        Calendar calendar = Calendar.getInstance();
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        k4 k4Var = k4.f304092a;
        calendar.setTimeInMillis(k4Var.P0());
        calendar.set(12, 0);
        calendar.set(13, 0);
        Calendar calendar2 = Calendar.getInstance();
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        calendar2.setTimeInMillis(k4Var.P0());
        calendar2.add(2, 1);
        calendar2.add(11, 1);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        Calendar calendar3 = Calendar.getInstance();
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        calendar3.setTimeInMillis(k4Var.P0());
        calendar3.set(2, 11);
        calendar3.set(5, 31);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        int i16 = calendar3.get(6);
        int i17 = calendar2.get(6) - calendar.get(6);
        if (i17 < 0) {
            i17 += i16;
        }
        this.f96371y = i17;
        m2.j("FinderActivityPostUIC", "selectedDateIndex :" + this.f96371y + " yearCount:" + i16, null);
        int i18 = calendar2.get(11);
        this.f96372z = i18;
        if (i18 > 23) {
            this.f96372z = 23;
        }
        m2.j("FinderActivityPostUIC", "initSelectTime time:" + calendar2.getTime() + ",timeInMills:" + calendar2.getTimeInMillis(), null);
        this.f96369w = calendar2.getTimeInMillis() / ((long) 1000);
        int i19 = calendar2.get(7);
        int i26 = i19 + (-2) >= 0 ? i19 - 1 : 7;
        int i27 = calendar2.get(5);
        String str2 = getContext().getResources().getString(R.string.e0g, Integer.valueOf(calendar2.get(2) + 1), Integer.valueOf(i27)) + ' ' + w2.q(getContext(), i26, oa.b.CAMPAIGN);
        int i28 = calendar2.get(11);
        if (i28 < 10) {
            strValueOf = "0" + i28;
        } else {
            strValueOf = String.valueOf(i28);
        }
        String string2 = getContext().getResources().getString(R.string.cmx, strValueOf);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str3 = str2 + ' ' + string2;
        this.f96370x = str3;
        TextView textView4 = this.f96360n;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("selectTimeText");
            throw null;
        }
        textView4.setText(str3);
        z3 z3Var = new z3(getActivity());
        this.I = z3Var;
        z3Var.f197543b = this;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z3 z3Var = this.I;
        if (z3Var != null) {
            z3Var.d();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        Button button = this.f96359m;
        if (button != null) {
            button.post(new x0(this));
        } else {
            kotlin.jvm.internal.o.o("postBtn");
            throw null;
        }
    }
}
