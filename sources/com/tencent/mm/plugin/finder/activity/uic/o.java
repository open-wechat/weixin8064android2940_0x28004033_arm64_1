package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fk2.f3;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import oe2.z3;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.sw0;
import wq4.uw0;
import wq4.vr2;
import y42.t2;

/* loaded from: classes2.dex */
public final class o extends b22.q {
    public TextView A;
    public TextView B;
    public RelativeLayout C;
    public TextView D;
    public TextView E;
    public ProgressBar F;
    public RelativeLayout G;
    public TextView H;
    public WeImageView I;

    /* renamed from: J */
    public TextView f96425J;
    public LinearLayout K;
    public View L;
    public o9.i M;
    public String N;
    public String P;
    public String Q;
    public int R;
    public String S;
    public long T;
    public boolean U;
    public boolean V;
    public final DecimalFormat W;
    public JSONObject X;

    /* renamed from: g */
    public TextView f96426g;

    /* renamed from: h */
    public TextView f96427h;

    /* renamed from: i */
    public ImageView f96428i;

    /* renamed from: m */
    public LinearLayout f96429m;

    /* renamed from: n */
    public ImageView f96430n;

    /* renamed from: o */
    public View f96431o;

    /* renamed from: p */
    public TextView f96432p;

    /* renamed from: q */
    public TextView f96433q;

    /* renamed from: r */
    public TextView f96434r;

    /* renamed from: s */
    public TextView f96435s;

    /* renamed from: t */
    public TextView f96436t;

    /* renamed from: u */
    public RelativeLayout f96437u;

    /* renamed from: v */
    public LinearLayout f96438v;

    /* renamed from: w */
    public TextView f96439w;

    /* renamed from: x */
    public WeImageView f96440x;

    /* renamed from: y */
    public ImageView f96441y;

    /* renamed from: z */
    public WeImageView f96442z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.N = "";
        this.P = "";
        this.Q = "";
        this.S = "";
        this.V = true;
        this.W = new DecimalFormat("0.##");
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void J3(com.tencent.mm.plugin.finder.activity.uic.o r43) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.uic.o.J3(com.tencent.mm.plugin.finder.activity.uic.o):void");
    }

    @Override // b22.q
    public void B3(int i16, String str) {
        FrameLayout frameLayout = this.f11290e;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    @Override // b22.q
    public void D3() {
        super.D3();
        Intent intent = getContext().getIntent();
        this.N = intent.getStringExtra("key_nick_name");
        this.P = intent.getStringExtra("key_activity_name");
        this.Q = intent.getStringExtra("key_activity_desc");
        this.S = intent.getStringExtra("key_avatar_url");
        this.R = intent.getIntExtra("key_activity_participate_count", 0);
        this.T = intent.getLongExtra("key_activity_id", 0L);
    }

    @Override // b22.q
    public void E3() throws Resources.NotFoundException {
        super.E3();
        FrameLayout frameLayout = this.f11290e;
        if (frameLayout != null) {
            this.f96426g = (TextView) frameLayout.findViewById(R.id.j9);
            this.K = (LinearLayout) frameLayout.findViewById(R.id.cg8);
            this.f96427h = (TextView) frameLayout.findViewById(R.id.iq);
            this.f96428i = (ImageView) frameLayout.findViewById(R.id.ip);
            TextView textView = (TextView) frameLayout.findViewById(R.id.iw);
            if (textView != null) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                textView = null;
            }
            this.f96425J = textView;
            TextView textView2 = this.f96427h;
            if (textView2 != null) {
                textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(textView2.getContext()));
            }
            this.f96433q = (TextView) frameLayout.findViewById(R.id.in);
            this.f96434r = (TextView) frameLayout.findViewById(R.id.il);
            this.f96438v = (LinearLayout) getContext().findViewById(R.id.i9);
            this.f96439w = (TextView) getContext().findViewById(R.id.jd);
            this.f96440x = (WeImageView) getContext().findViewById(R.id.jb);
            this.f96441y = (ImageView) getContext().findViewById(R.id.ja);
            this.f96442z = (WeImageView) getContext().findViewById(R.id.fz7);
            this.f96437u = (RelativeLayout) getContext().findViewById(R.id.if_res_0x7f090188);
            this.A = (TextView) getContext().findViewById(R.id.ia);
            this.B = (TextView) getContext().findViewById(R.id.i_);
            this.f96435s = (TextView) frameLayout.findViewById(R.id.fcr);
            this.f96436t = (TextView) frameLayout.findViewById(R.id.ema);
            this.C = (RelativeLayout) getContext().findViewById(R.id.ic);
            this.D = (TextView) getContext().findViewById(R.id.ie);
            this.E = (TextView) getContext().findViewById(R.id.id);
            this.F = (ProgressBar) getContext().findViewById(R.id.ib);
            this.G = (RelativeLayout) getContext().findViewById(R.id.e82);
            this.H = (TextView) getContext().findViewById(R.id.e83);
            this.I = (WeImageView) getContext().findViewById(R.id.fwz);
            RelativeLayout relativeLayout = this.G;
            if (relativeLayout != null) {
                relativeLayout.setOnClickListener(new d(this));
            }
            LinearLayout linearLayout = this.f96438v;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new e(this));
                w12.g.d(w12.g.f388338a, getActivity(), linearLayout, "activity_link", 0, 8, null);
            }
            ImageView imageView = this.f96428i;
            if (imageView != null) {
                imageView.setOnClickListener(new f(this));
            }
            this.L = getContext().findViewById(R.id.it);
            this.f96429m = (LinearLayout) getContext().findViewById(R.id.ix);
            this.f96430n = (ImageView) getContext().findViewById(R.id.iy);
            this.f96432p = (TextView) getContext().findViewById(R.id.j0);
            this.f96431o = getContext().findViewById(R.id.iz);
            S3();
        }
    }

    @Override // b22.q
    public void G3(com.tencent.mm.protobuf.f fVar) {
        sw0 sw0Var;
        vr2 vr2Var = (vr2) fVar;
        super.G3(vr2Var);
        if (!this.U) {
            O3();
            this.U = true;
        }
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        long j16 = (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null) ? 0L : sw0Var.getLong(0);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3Var.Ye(1L, 1L, j16, jzVar != null ? jzVar.J3() : null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(getActivity(), w12.g.f388338a.b(getActivity()));
    }

    @Override // b22.q
    public void I3() throws Resources.NotFoundException {
        sw0 sw0Var;
        String string;
        a3();
        vr2 vr2Var = (vr2) this.f11289d;
        if (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null) {
            return;
        }
        this.P = sw0Var.getString(2);
        this.Q = sw0Var.getString(3);
        vr2 vr2Var2 = (vr2) this.f11289d;
        this.R = vr2Var2 != null ? vr2Var2.getInteger(2) : 0;
        this.T = sw0Var.getLong(0);
        sw0Var.getLong(6);
        FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
        this.N = finderContact != null ? finderContact.getNickname() : null;
        FinderContact finderContact2 = (FinderContact) sw0Var.getCustom(1);
        this.S = finderContact2 != null ? finderContact2.getHeadUrl() : null;
        m2.j("FinderActivityEventUIC", "avatarUrl: " + this.S + " activityParticipateCount:" + this.R + " coverUrl:" + sw0Var.getString(5) + " nickName:" + this.N + " activityParticipateCount:" + this.R + " displayMask:" + sw0Var.getLong(17), null);
        if (j42.v.c(sw0Var.getLong(17))) {
            LinearLayout linearLayout = this.K;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout2 = this.K;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        S3();
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) sw0Var.getCustom(15);
        w12.g gVar = w12.g.f388338a;
        if (finderJumpInfo != null) {
            m2.j("FinderActivityEventUIC", "showJumpView by jumpInfo", null);
            if (x8.K0(finderJumpInfo.getWording())) {
                LinearLayout linearLayout3 = this.f96438v;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
            } else {
                LinearLayout linearLayout4 = this.f96438v;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                TextView textView = this.f96439w;
                if (textView != null) {
                    textView.setText(finderJumpInfo.getWording());
                }
                WeImageView weImageView = this.f96440x;
                if (weImageView != null) {
                    weImageView.setVisibility(8);
                }
                ImageView imageView = this.f96441y;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ImageView imageView2 = this.f96441y;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    p1Var.e().b(new z3(finderJumpInfo.getIcon_url(), f40.f119622f), p1Var.h(oe2.o1.f319036r)).c(imageView2);
                }
                w12.g.c(gVar, getContext(), "feed_jumpicon", 0, 0, 0, null, null, 120, null);
            }
        } else if (x8.K0(sw0Var.getString(9))) {
            LinearLayout linearLayout5 = this.f96438v;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout6 = this.f96438v;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
            }
            TextView textView2 = this.f96439w;
            if (textView2 != null) {
                textView2.setText(sw0Var.getString(11));
            }
            WeImageView weImageView2 = this.f96440x;
            if (weImageView2 != null) {
                weImageView2.setVisibility(0);
            }
            ImageView imageView3 = this.f96441y;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            w12.g.c(gVar, getContext(), "link_miniprogram", 0, 0, 0, null, null, 120, null);
        }
        m2.j("FinderActivityEventUIC", "showQuestInfo", null);
        if (((uw0) sw0Var.getCustom(29)) == null) {
            RelativeLayout relativeLayout = this.f96437u;
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setVisibility(8);
            return;
        }
        uw0 uw0Var = (uw0) sw0Var.getCustom(29);
        boolean z16 = uw0Var != null && uw0Var.getLong(0) == 0;
        DecimalFormat decimalFormat = this.W;
        if (z16) {
            TextView textView3 = this.B;
            if (textView3 != null) {
                textView3.setText(getActivity().getResources().getString(R.string.lst));
            }
        } else {
            uw0 uw0Var2 = (uw0) sw0Var.getCustom(29);
            BigDecimal bigDecimalDivide = new BigDecimal(uw0Var2 != null ? uw0Var2.getLong(0) : 0L).divide(new BigDecimal(100));
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
            String string2 = getActivity().getResources().getString(R.string.lpx, decimalFormat.format(bigDecimalDivide.doubleValue()));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            uw0 uw0Var3 = (uw0) sw0Var.getCustom(29);
            String string3 = uw0Var3 != null ? uw0Var3.getString(3) : null;
            if (!(string3 == null || string3.length() == 0)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string2);
                uw0 uw0Var4 = (uw0) sw0Var.getCustom(29);
                sb6.append(uw0Var4 != null ? uw0Var4.getString(3) : null);
                string2 = sb6.toString();
            }
            TextView textView4 = this.B;
            if (textView4 != null) {
                textView4.setText(string2);
            }
        }
        uw0 uw0Var5 = (uw0) sw0Var.getCustom(29);
        if (uw0Var5 == null || (string = uw0Var5.getString(2)) == null) {
            string = "";
        }
        if (string.length() == 0) {
            TextView textView5 = this.D;
            if (textView5 != null) {
                textView5.setText(getString(R.string.cjj));
            }
            ProgressBar progressBar = this.F;
            if (progressBar != null) {
                uw0 uw0Var6 = (uw0) sw0Var.getCustom(29);
                progressBar.setProgress((uw0Var6 != null ? uw0Var6.getInteger(1) : 0) / 100);
            }
            TextView textView6 = this.E;
            if (textView6 != null) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(decimalFormat.format(Float.valueOf((((uw0) sw0Var.getCustom(29)) != null ? r1.getInteger(1) : 0) / 100.0f)));
                sb7.append('%');
                textView6.setText(sb7.toString());
            }
            TextView textView7 = this.E;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            ProgressBar progressBar2 = this.F;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
            }
        } else {
            TextView textView8 = this.D;
            if (textView8 != null) {
                textView8.setText(string);
            }
            TextView textView9 = this.E;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            ProgressBar progressBar3 = this.F;
            if (progressBar3 != null) {
                progressBar3.setVisibility(8);
            }
        }
        TextView textView10 = this.B;
        if (textView10 != null) {
            textView10.setVisibility(0);
        }
        TextView textView11 = this.A;
        if (textView11 != null) {
            textView11.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.C;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        RelativeLayout relativeLayout3 = this.f96437u;
        if (relativeLayout3 == null) {
            return;
        }
        relativeLayout3.setVisibility(0);
    }

    public final void K3(Context context, long j16, sw0 sw0Var, FinderJumpInfo finderJumpInfo, String str) {
        String username;
        String string;
        FinderContact finderContact;
        if (finderJumpInfo.getJumpinfo_type() == 1) {
            StringBuilder sb6 = new StringBuilder();
            String str2 = "";
            if (sw0Var == null || (finderContact = (FinderContact) sw0Var.getCustom(1)) == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            sb6.append(username);
            sb6.append(':');
            sb6.append(x8.r0());
            String string2 = sb6.toString();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            f3 f3Var = (f3) bv4.n0.c(f3.class);
            if (sw0Var != null && (string = sw0Var.getString(9)) != null) {
                str2 = string;
            }
            f3Var.cf(str2, 2, al2VarJ3, ah0.v.t(j16));
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429622l = string2;
            t2.L(t2.f429717a, context, l0Var, com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, false, null, 0.0f, 56, null);
        } else {
            t2.g(t2.f429717a, context, new y42.l0(finderJumpInfo), 0, null, 12, null);
        }
        w12.g.c(w12.g.f388338a, context, str, 1, 0, 0, sw0Var, null, 88, null);
    }

    public final void L3(Context context, long j16, sw0 sw0Var) {
        String username;
        if (sw0Var != null) {
            StringBuilder sb6 = new StringBuilder();
            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            sb6.append(username);
            sb6.append(':');
            sb6.append(x8.r0());
            String string = sb6.toString();
            f3 f3Var = (f3) bv4.n0.c(f3.class);
            String string2 = sw0Var.getString(9);
            if (string2 == null) {
                string2 = "";
            }
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            f3Var.cf(string2, 2, jzVar != null ? jzVar.J3() : null, ah0.v.t(j16));
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            String string3 = sw0Var.getString(9);
            String str = string3 == null ? "" : string3;
            String string4 = sw0Var.getString(10);
            j0Var.rh(context, str, string4 == null ? "" : string4, com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, string);
            w12.g.c(w12.g.f388338a, context, "link_miniprogram", 1, 0, 0, sw0Var, null, 88, null);
        }
    }

    public final void M3(Context context, sw0 sw0Var, String str, String str2, String str3, int i16, int i17, int i18) throws JSONException {
        Intent intent = new Intent();
        intent.putExtra("finder_username", str);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_udf_kv", str2);
        fz.e(jz.f126821y1, context, intent, 0L, null, 0, 1, false, 0, 192, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
        w12.g.c(w12.g.f388338a, context, str3, i16, i17, i18, sw0Var, null, 64, null);
    }

    public final void O3() {
        sw0 sw0Var;
        vr2 vr2Var = (vr2) this.f11289d;
        String string = (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null) ? null : sw0Var.getString(9);
        if (x8.K0(string)) {
            return;
        }
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        if (string == null) {
            string = "";
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3Var.cf(string, 1, jzVar != null ? jzVar.J3() : null, ah0.v.t(this.T));
    }

    public final void P3(TextView textView, String str, int i16, int i17, di5.l lVar) {
        int i18;
        SpannableString spannableString = new SpannableString(str);
        View view = this.L;
        if (view == null) {
            i18 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC", "setSuffixedIcon", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            i18 = 0;
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC", "setSuffixedIcon", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((WeImageView) getContext().findViewById(R.id.is)).setIconColor(i16);
        int dimension = (int) getContext().getResources().getDimension(R.dimen.cn);
        TextView textView2 = this.f96427h;
        if (textView2 != null) {
            Paint.FontMetricsInt fontMetricsInt = textView2.getPaint().getFontMetricsInt();
            int i19 = ((fontMetricsInt.descent - fontMetricsInt.ascent) / 2) - (dimension / 2);
            m2.j("FinderActivityEventUIC", "gap :" + i19, null);
            View view2 = this.L;
            Object layoutParams = view2 != null ? view2.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = i19;
                layoutParams2.leftMargin = i17;
                View view3 = this.L;
                if (view3 != null) {
                    view3.setLayoutParams(layoutParams2);
                }
            }
        }
        spannableString.setSpan(new rj(str, i16, getContext().getResources().getColor(R.color.a9e), false, false, new g(lVar)), i18, str.length(), 17);
        textView.setText(spannableString);
    }

    public final void Q3(TextView textView, TextView textView2) {
        sw0 sw0Var;
        sw0 sw0Var2;
        vr2 vr2Var = (vr2) this.f11289d;
        long j16 = 0;
        long j17 = (vr2Var == null || (sw0Var2 = (sw0) vr2Var.getCustom(16)) == null) ? 0L : sw0Var2.getLong(13);
        if (j17 != 0) {
            vr2 vr2Var2 = (vr2) this.f11289d;
            if (vr2Var2 != null && (sw0Var = (sw0) vr2Var2.getCustom(16)) != null) {
                j16 = sw0Var.getLong(17);
            }
            if ((j16 & 2) != 2) {
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (textView2 == null) {
                    return;
                }
                textView2.setText(j42.h.a(getContext(), j17 * 1000, R.string.cmv));
                return;
            }
        }
        m2.j("FinderActivityEventUIC", "no endTime", null);
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void R3(int i16, int i17) {
        TextView textView = this.f96425J;
        if (textView != null) {
            textView.setTextColor(i17);
        }
        TextView textView2 = this.f96427h;
        if (textView2 != null) {
            textView2.setTextColor(i17);
        }
        TextView textView3 = this.f96434r;
        if (textView3 != null) {
            textView3.setTextColor(i17);
        }
        TextView textView4 = this.f96432p;
        if (textView4 != null) {
            textView4.setTextColor(i17);
        }
        WeImageView weImageView = this.I;
        if (weImageView != null) {
            weImageView.setIconColor(i17);
        }
        TextView textView5 = this.f96433q;
        if (textView5 != null) {
            textView5.setTextColor(i16);
        }
        TextView textView6 = this.f96434r;
        if (textView6 != null) {
            textView6.setTextColor(i17);
        }
        TextView textView7 = this.A;
        if (textView7 != null) {
            textView7.setTextColor(i16);
        }
        TextView textView8 = this.B;
        if (textView8 != null) {
            textView8.setTextColor(i17);
        }
        TextView textView9 = this.D;
        if (textView9 != null) {
            textView9.setTextColor(i16);
        }
        TextView textView10 = this.E;
        if (textView10 != null) {
            textView10.setTextColor(i17);
        }
        TextView textView11 = this.H;
        if (textView11 != null) {
            textView11.setTextColor(i16);
        }
        TextView textView12 = this.f96439w;
        if (textView12 != null) {
            textView12.setTextColor(i17);
        }
        WeImageView weImageView2 = this.f96440x;
        if (weImageView2 != null) {
            weImageView2.setIconColor(i17);
        }
        WeImageView weImageView3 = this.f96442z;
        if (weImageView3 != null) {
            weImageView3.setIconColor(i17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.uic.o.S3():void");
    }

    @Override // b22.q, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("Finder.ActivityParamStore", "reset", null);
        w12.b.f388323b = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("Finder.ActivityParamStore", "reset", null);
        w12.b.f388323b = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.X = null;
        if (this.V) {
            this.V = false;
        } else {
            O3();
        }
    }

    @Override // b22.q, b22.p
    public void p1() {
        TextView textView = this.f96426g;
        if (textView != null) {
            textView.setTextColor(getContext().getResources().getColor(R.color.an));
        }
        R3(getContext().getResources().getColor(R.color.BW_100_Alpha_0_5), getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
        View view = this.f96431o;
        if (view != null) {
            view.setBackgroundColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        RelativeLayout relativeLayout = this.G;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(R.drawable.abm);
        }
        ProgressBar progressBar = this.F;
        if (progressBar != null) {
            progressBar.setProgressDrawable(getContext().getResources().getDrawable(R.drawable.vf));
        }
        LinearLayout linearLayout = this.f96438v;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setBackground(getContext().getResources().getDrawable(R.drawable.abm));
    }

    @Override // b22.q, b22.p
    public void setNormalStyle() {
        R3(getContext().getResources().getColor(R.color.FG_1), getContext().getResources().getColor(R.color.FG_0));
        View view = this.f96431o;
        if (view != null) {
            view.setBackgroundColor(getContext().getResources().getColor(R.color.FG_1));
        }
        RelativeLayout relativeLayout = this.G;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(R.drawable.abl);
        }
        ProgressBar progressBar = this.F;
        if (progressBar != null) {
            progressBar.setProgressDrawable(getContext().getResources().getDrawable(R.drawable.ve));
        }
        LinearLayout linearLayout = this.f96438v;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setBackground(getContext().getResources().getDrawable(R.drawable.abp));
    }
}
