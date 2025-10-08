package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.rw0;
import wq4.sw0;
import wq4.xw0;

@tw4.a(3)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderActivityDescUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/f", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderActivityDescUI extends MMFinderUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: y0, reason: collision with root package name */
    public static final f f120786y0 = new f(null);
    public int B;
    public long C;
    public int G;
    public sw0 I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f120787J;
    public WeImageView K;
    public ImageView L;
    public long M;
    public TextView N;
    public TextView P;
    public ImageView Q;
    public TextView R;
    public ViewGroup S;
    public ImageView T;
    public LinearLayout U;
    public xw0 V;
    public View W;
    public LinearLayout X;
    public ImageView Y;
    public View Z;

    /* renamed from: p0, reason: collision with root package name */
    public TextView f120788p0;

    /* renamed from: q, reason: collision with root package name */
    public View f120789q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f120790r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f120791s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f120792t;

    /* renamed from: u, reason: collision with root package name */
    public o9.i f120793u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f120794v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f120795w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f120796x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f120798y;

    /* renamed from: z, reason: collision with root package name */
    public WeImageView f120799z;
    public final int A = 100;
    public String D = "";
    public String E = "";
    public String F = "";
    public String H = "";

    /* renamed from: x0, reason: collision with root package name */
    public String f120797x0 = "";

    public static final String T6(FinderActivityDescUI finderActivityDescUI) throws Resources.NotFoundException {
        String string;
        xw0 xw0Var = finderActivityDescUI.V;
        if (xw0Var != null) {
            string = xw0Var.getString(9);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        String string2 = finderActivityDescUI.getResources().getString(R.string.cip);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    public static final void U6(FinderActivityDescUI finderActivityDescUI, String str) {
        finderActivityDescUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("finder_username", str);
        fz fzVar = jz.f126821y1;
        AppCompatActivity context = finderActivityDescUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 1, false, 0, 192, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context2 = finderActivityDescUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        j0Var.pe(context2, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void V6(com.tencent.mm.plugin.finder.ui.FinderActivityDescUI r31) {
        /*
            Method dump skipped, instructions count: 986
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderActivityDescUI.V6(com.tencent.mm.plugin.finder.ui.FinderActivityDescUI):void");
    }

    public final void W6(sw0 sw0Var, FinderJumpInfo finderJumpInfo) {
        String username;
        FinderContact finderContact;
        int jumpinfo_type = finderJumpInfo.getJumpinfo_type();
        if (jumpinfo_type != 1) {
            if (jumpinfo_type != 2) {
                return;
            }
            y42.t2 t2Var = y42.t2.f429717a;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t2Var.G(context, new y42.l0(finderJumpInfo), null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if (sw0Var == null || (finderContact = (FinderContact) sw0Var.getCustom(1)) == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        sb6.append(username);
        sb6.append(':');
        sb6.append(com.tencent.mm.sdk.platformtools.x8.r0());
        String string = sb6.toString();
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429622l = string;
        y42.t2 t2Var2 = y42.t2.f429717a;
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        y42.t2.L(t2Var2, context2, l0Var, com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, false, null, 0.0f, 56, null);
    }

    public final void X6() {
        oh5.f0 f0Var;
        String string;
        String string2;
        rw0 rw0Var;
        String string3;
        rw0 rw0Var2;
        FinderContact finderContact;
        sw0 sw0Var = this.I;
        if (sw0Var == null || (rw0Var2 = (rw0) sw0Var.getCustom(20)) == null || (finderContact = (FinderContact) rw0Var2.getCustom(0)) == null) {
            f0Var = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActivityDescUI", "descriptionContactInfo not null", null);
            LinearLayout linearLayout = this.X;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ImageView imageView = this.Y;
            if (imageView != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.a().c(new oe2.w(finderContact.getHeadUrl(), null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
                imageView.setOnClickListener(new p(this, finderContact));
            }
            TextView textView = this.f120788p0;
            if (textView != null) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context = getContext();
                String nickname = finderContact.getNickname();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, nickname));
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActivityDescUI", "descriptionContactInfo null", null);
            LinearLayout linearLayout2 = this.X;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        TextView textView2 = this.f120790r;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("activityDesc");
            throw null;
        }
        String stringExtra = getIntent().getStringExtra("key_activity_desc");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        xw0 xw0Var = this.V;
        boolean z16 = true;
        if (xw0Var != null && (string3 = xw0Var.getString(1)) != null) {
            str = string3;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            string = textView2.getResources().getString(R.string.cja, stringExtra);
            kotlin.jvm.internal.o.d(string);
        } else {
            string = str.concat(stringExtra);
        }
        if (wk5.i0.m(string, "\n", false, 2, null)) {
            string = string.substring(0, string.length() - 1);
            kotlin.jvm.internal.o.f(string, "substring(...)");
        }
        String strA = f120786y0.a(string);
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(this.H);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "desc " + strA + ", maxLineNum:2", null);
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getContext().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int iF = displayMetrics.widthPixels - is4.a.f(getContext(), R.dimen.f36535df);
        TextPaint paint = textView2.getPaint();
        int color = z17 ? getContext().getResources().getColor(R.color.BW_100_Alpha_0_8) : getContext().getResources().getColor(R.color.FG_0);
        StaticLayout staticLayout = new StaticLayout(strA, 0, strA.length(), paint, iF, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
        if (staticLayout.getLineCount() <= 2) {
            sw0 sw0Var2 = this.I;
            if ((sw0Var2 != null ? (FinderJumpInfo) sw0Var2.getCustom(19) : null) == null) {
                sw0 sw0Var3 = this.I;
                if (((sw0Var3 == null || (rw0Var = (rw0) sw0Var3.getCustom(20)) == null) ? null : (FinderContact) rw0Var.getCustom(0)) == null) {
                    z16 = false;
                }
            }
            if (z16) {
                Y6(textView2, strA.concat(" "), color, (int) (textView2.getPaint().measureText(strA.subSequence(staticLayout.getLineCount() == 2 ? staticLayout.getLineEnd(0) : 0, strA.length()).toString()) + getContext().getResources().getDimension(R.dimen.f37236xe)), new t(this));
                return;
            }
            textView2.setText(strA);
            View view = this.W;
            if (view == null) {
                kotlin.jvm.internal.o.o("descIconView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI", "setSuffixedDesc", "(Ljava/lang/String;ILandroid/widget/TextView;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI", "setSuffixedDesc", "(Ljava/lang/String;ILandroid/widget/TextView;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int lineEnd = staticLayout.getLineEnd(1);
        int lineEnd2 = staticLayout.getLineEnd(0);
        int dimension = (int) getContext().getResources().getDimension(R.dimen.f37251xt);
        String string4 = textView2.getContext().getString(R.string.ctg);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        float f16 = iF;
        StaticLayout staticLayout2 = new StaticLayout(strA, lineEnd2, lineEnd, paint, (int) ((f16 - textView2.getPaint().measureText(string4)) - dimension), Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
        if (staticLayout2.getLineCount() > 0) {
            int lineEnd3 = staticLayout2.getLineEnd(0);
            int i16 = lineEnd3 - 1;
            if (strA.charAt(i16) == '\n') {
                StringBuilder sb6 = new StringBuilder();
                String strSubstring = strA.substring(0, i16);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                sb6.append(strSubstring);
                sb6.append(string4);
                sb6.append(' ');
                string2 = sb6.toString();
            } else {
                StringBuilder sb7 = new StringBuilder();
                String strSubstring2 = strA.substring(0, lineEnd3);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                sb7.append(strSubstring2);
                sb7.append(string4);
                sb7.append(' ');
                string2 = sb7.toString();
            }
            Y6(textView2, string2, color, (int) (f16 - getContext().getResources().getDimension(R.dimen.f37252xu)), new u(this));
        }
    }

    public final void Y6(TextView textView, String str, int i16, int i17, di5.l lVar) {
        SpannableString spannableString = new SpannableString(str);
        View view = this.W;
        if (view == null) {
            kotlin.jvm.internal.o.o("descIconView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI", "setSuffixedIcon", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI", "setSuffixedIcon", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((WeImageView) getContext().findViewById(R.id.f39335is)).setIconColor(i16);
        int dimension = (int) getContext().getResources().getDimension(R.dimen.f36506cn);
        TextView textView2 = this.f120790r;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("activityDesc");
            throw null;
        }
        Paint.FontMetricsInt fontMetricsInt = textView2.getPaint().getFontMetricsInt();
        int i18 = ((fontMetricsInt.descent - fontMetricsInt.ascent) / 2) - (dimension / 2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActivityDescUI", "gap :" + i18, null);
        View view2 = this.W;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("descIconView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = i18;
            layoutParams2.leftMargin = i17;
            View view3 = this.W;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("descIconView");
                throw null;
            }
            view3.setLayoutParams(layoutParams2);
        }
        spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(str, i16, getContext().getResources().getColor(R.color.a9e), false, false, new s(lVar)), 0, str.length(), 17);
        textView.setText(spannableString);
    }

    public final void Z6(int i16) {
        TextView textView = this.R;
        if (textView == null) {
            kotlin.jvm.internal.o.o("nickNameText");
            throw null;
        }
        textView.setTextColor(i16);
        WeImageView weImageView = this.f120799z;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        weImageView.setIconColor(i16);
        TextView textView2 = this.N;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        textView2.setTextColor(i16);
        TextView textView3 = this.f120788p0;
        if (textView3 != null) {
            textView3.setTextColor(i16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.adn;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        View viewFindViewById = getContext().findViewById(R.id.f39294hm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120789q = viewFindViewById;
        View viewFindViewById2 = getContext().findViewById(R.id.e89);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f120790r = (TextView) viewFindViewById2;
        View viewFindViewById3 = getContext().findViewById(R.id.e8y);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.P = (TextView) viewFindViewById3;
        View viewFindViewById4 = getContext().findViewById(R.id.a9w);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.U = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = getContext().findViewById(R.id.f39337iw);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.R = (TextView) viewFindViewById5;
        View viewFindViewById6 = getContext().findViewById(R.id.f39316i8);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f120792t = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = getContext().findViewById(R.id.f39295hn);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f120794v = (TextView) viewFindViewById7;
        View viewFindViewById8 = getContext().findViewById(R.id.f39306hy);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f120795w = (TextView) viewFindViewById8;
        View viewFindViewById9 = getContext().findViewById(R.id.f42610kq4);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f120796x = (TextView) viewFindViewById9;
        View viewFindViewById10 = getContext().findViewById(R.id.b5e);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f120798y = (TextView) viewFindViewById10;
        View viewFindViewById11 = getContext().findViewById(R.id.f40997e95);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f120799z = (WeImageView) viewFindViewById11;
        View viewFindViewById12 = getContext().findViewById(R.id.f39323ig);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f120787J = (TextView) viewFindViewById12;
        View viewFindViewById13 = getContext().findViewById(R.id.f39355je);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.K = (WeImageView) viewFindViewById13;
        View viewFindViewById14 = getContext().findViewById(R.id.f39315i7);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.L = (ImageView) viewFindViewById14;
        View viewFindViewById15 = getContext().findViewById(R.id.it);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.W = viewFindViewById15;
        this.X = (LinearLayout) getContext().findViewById(R.id.f39338ix);
        this.Y = (ImageView) getContext().findViewById(R.id.f39339iy);
        this.f120788p0 = (TextView) getContext().findViewById(R.id.f39341j0);
        this.Z = getContext().findViewById(R.id.f39340iz);
        View viewFindViewById16 = getContext().findViewById(R.id.f39311i3);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.Q = (ImageView) viewFindViewById16;
        View viewFindViewById17 = getContext().findViewById(R.id.f39326ij);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.S = (ViewGroup) viewFindViewById17;
        View viewFindViewById18 = getContext().findViewById(R.id.f39327ik);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.T = (ImageView) viewFindViewById18;
        View viewFindViewById19 = getContext().findViewById(R.id.e9c);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById19;
        this.N = textView;
        com.tencent.mm.ui.sj.a(textView);
        TextView textView2 = this.P;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("activityNameText");
            throw null;
        }
        com.tencent.mm.ui.sj.a(textView2);
        TextView textView3 = this.f120794v;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("activityDescEndTime");
            throw null;
        }
        textView3.setVisibility(8);
        TextView textView4 = this.f120795w;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("activityDescParticipateCount");
            throw null;
        }
        textView4.setVisibility(8);
        LinearLayout linearLayout = this.f120792t;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("adContainer");
            throw null;
        }
        linearLayout.setVisibility(8);
        this.G = getResources().getColor(R.color.a9e);
        getController().H0(this.G);
        this.H = getIntent().getStringExtra("key_cover_url");
        String stringExtra = getIntent().getStringExtra("key_nick_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.D = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_name");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.E = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_activity_desc");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.F = stringExtra3;
        this.C = getIntent().getLongExtra("key_activity_end_time", 0L);
        this.M = getIntent().getLongExtra("key_activity_display_mask", 0L);
        TextView textView5 = this.R;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("nickNameText");
            throw null;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        String str = this.D;
        ((w90.e) xVar).getClass();
        textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
        TextView textView6 = this.P;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("activityNameText");
            throw null;
        }
        textView6.setText(this.E);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_wording_info");
        if (byteArrayExtra != null) {
            xw0 xw0Var = new xw0();
            try {
                xw0Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                xw0Var = null;
            }
            this.V = xw0Var;
        }
        String stringExtra4 = getIntent().getStringExtra("vst_id");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f120797x0 = stringExtra4;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        int iH = com.tencent.mm.ui.nk.h(this);
        View view = this.f120789q;
        if (view == null) {
            kotlin.jvm.internal.o.o("descContainer");
            throw null;
        }
        int paddingTop = view.getPaddingTop();
        View view2 = this.f120789q;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("descContainer");
            throw null;
        }
        view2.setPadding(0, paddingTop + iH, 0, 0);
        getController().H0(getResources().getColor(R.color.a9e));
        ma5.g gVarJ = new g32.m2(this.D, this.E, null, null, null, 28, null).j();
        gVarJ.m(this);
        gVarJ.K(new h(this));
        boolean booleanExtra = getIntent().getBooleanExtra("key_activity_already_participate", false);
        if (booleanExtra) {
            TextView textView7 = this.f120796x;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("participateBtn");
                throw null;
            }
            textView7.setVisibility(4);
            TextView textView8 = this.f120798y;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("cancelBtn");
                throw null;
            }
            textView8.setVisibility(4);
        } else {
            TextView textView9 = this.f120796x;
            if (textView9 == null) {
                kotlin.jvm.internal.o.o("participateBtn");
                throw null;
            }
            textView9.setVisibility(4);
            TextView textView10 = this.f120798y;
            if (textView10 == null) {
                kotlin.jvm.internal.o.o("cancelBtn");
                throw null;
            }
            textView10.setVisibility(4);
        }
        WeImageView weImageView = this.f120799z;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        weImageView.setOnClickListener(new i(this));
        TextView textView11 = this.f120796x;
        if (textView11 == null) {
            kotlin.jvm.internal.o.o("participateBtn");
            throw null;
        }
        textView11.setOnClickListener(new j(this));
        LinearLayout linearLayout2 = this.f120792t;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("adContainer");
            throw null;
        }
        linearLayout2.setOnClickListener(new k(this));
        TextView textView12 = this.f120798y;
        if (textView12 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        textView12.setOnClickListener(new n(this));
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(this.H);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (z16) {
            String str2 = this.H;
            gj0.c cVarA = p1Var.e().a(new oe2.s0(str2 != null ? str2 : ""));
            cVarA.h(p1Var.h(oe2.o1.f319039u));
            cVarA.f247285d = new r(str2, this);
            ImageView imageView = this.Q;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("coverImageView");
                throw null;
            }
            cVarA.c(imageView);
            AppCompatActivity context2 = getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context2).getController().O0(true);
            Z6(getResources().getColor(R.color.BW_100_Alpha_0_8));
            int color = getResources().getColor(R.color.f35814ml);
            TextView textView13 = this.f120790r;
            if (textView13 == null) {
                kotlin.jvm.internal.o.o("activityDesc");
                throw null;
            }
            textView13.setTextColor(color);
            TextView textView14 = this.f120790r;
            if (textView14 == null) {
                kotlin.jvm.internal.o.o("activityDesc");
                throw null;
            }
            textView14.setHintTextColor(getResources().getColor(R.color.BW_100_Alpha_0_3));
            TextView textView15 = this.P;
            if (textView15 == null) {
                kotlin.jvm.internal.o.o("activityNameText");
                throw null;
            }
            textView15.setTextColor(color);
            ImageView imageView2 = this.Q;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("coverImageView");
                throw null;
            }
            imageView2.setVisibility(0);
            ViewGroup viewGroup = this.S;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("coverMaskContainer");
                throw null;
            }
            viewGroup.setVisibility(0);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            AppCompatActivity context3 = getContext();
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
            context3.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f16 = displayMetrics.widthPixels * 1.3333334f;
            ImageView imageView3 = this.T;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("coverMaskImageView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams.height = (int) f16;
            ImageView imageView4 = this.T;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("coverMaskImageView");
                throw null;
            }
            imageView4.setLayoutParams(layoutParams);
            View view3 = this.Z;
            if (view3 != null) {
                view3.setBackgroundColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            }
            ImageView imageView5 = this.Q;
            if (imageView5 == null) {
                kotlin.jvm.internal.o.o("coverImageView");
                throw null;
            }
            imageView5.post(new g(this));
            TextView textView16 = this.f120795w;
            if (textView16 == null) {
                kotlin.jvm.internal.o.o("activityDescParticipateCount");
                throw null;
            }
            textView16.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            TextView textView17 = this.f120794v;
            if (textView17 == null) {
                kotlin.jvm.internal.o.o("activityDescEndTime");
                throw null;
            }
            textView17.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            TextView textView18 = this.f120790r;
            if (textView18 == null) {
                kotlin.jvm.internal.o.o("activityDesc");
                throw null;
            }
            textView18.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            TextView textView19 = this.f120787J;
            if (textView19 == null) {
                kotlin.jvm.internal.o.o("adTextView");
                throw null;
            }
            textView19.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            LinearLayout linearLayout3 = this.f120792t;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.o.o("adContainer");
                throw null;
            }
            linearLayout3.setBackground(getContext().getResources().getDrawable(R.drawable.abl));
        } else {
            AppCompatActivity context4 = getContext();
            kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context4).getController().O0(com.tencent.mm.ui.oj.C());
            Z6(getResources().getColor(R.color.FG_0));
            View view4 = this.Z;
            if (view4 != null) {
                view4.setBackgroundColor(getContext().getResources().getColor(R.color.FG_1));
            }
            int color2 = getResources().getColor(R.color.f35552f5);
            TextView textView20 = this.f120790r;
            if (textView20 == null) {
                kotlin.jvm.internal.o.o("activityDesc");
                throw null;
            }
            textView20.setTextColor(color2);
            TextView textView21 = this.P;
            if (textView21 == null) {
                kotlin.jvm.internal.o.o("activityNameText");
                throw null;
            }
            textView21.setTextColor(color2);
            TextView textView22 = this.f120790r;
            if (textView22 == null) {
                kotlin.jvm.internal.o.o("activityDesc");
                throw null;
            }
            textView22.setHintTextColor(getResources().getColor(R.color.FG_2));
            ImageView imageView6 = this.Q;
            if (imageView6 == null) {
                kotlin.jvm.internal.o.o("coverImageView");
                throw null;
            }
            imageView6.setVisibility(8);
            ViewGroup viewGroup2 = this.S;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("coverMaskContainer");
                throw null;
            }
            viewGroup2.setVisibility(8);
            TextView textView23 = this.f120795w;
            if (textView23 == null) {
                kotlin.jvm.internal.o.o("activityDescParticipateCount");
                throw null;
            }
            textView23.setTextColor(getContext().getResources().getColor(R.color.FG_1));
            TextView textView24 = this.f120794v;
            if (textView24 == null) {
                kotlin.jvm.internal.o.o("activityDescEndTime");
                throw null;
            }
            textView24.setTextColor(getContext().getResources().getColor(R.color.FG_0));
            TextView textView25 = this.f120790r;
            if (textView25 == null) {
                kotlin.jvm.internal.o.o("activityDesc");
                throw null;
            }
            textView25.setTextColor(getContext().getResources().getColor(R.color.FG_0));
            TextView textView26 = this.f120787J;
            if (textView26 == null) {
                kotlin.jvm.internal.o.o("adTextView");
                throw null;
            }
            textView26.setTextColor(getContext().getResources().getColor(R.color.FG_0));
            LinearLayout linearLayout4 = this.f120792t;
            if (linearLayout4 == null) {
                kotlin.jvm.internal.o.o("adContainer");
                throw null;
            }
            linearLayout4.setBackground(getContext().getResources().getDrawable(R.drawable.abp));
        }
        View viewFindViewById20 = getContext().findViewById(R.id.f39332ip);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.f120791s = (ImageView) viewFindViewById20;
        String stringExtra5 = getIntent().getStringExtra("key_avatar_url");
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(stringExtra5, null, 2, null);
        ImageView imageView7 = this.f120791s;
        if (imageView7 == null) {
            kotlin.jvm.internal.o.o("avatarImage");
            throw null;
        }
        dVarA.c(wVar, imageView7, p1Var.h(oe2.o1.f319029h));
        TextView textView27 = this.f120790r;
        if (textView27 == null) {
            kotlin.jvm.internal.o.o("activityDesc");
            throw null;
        }
        textView27.setMovementMethod(ScrollingMovementMethod.getInstance());
        if (j42.v.c(this.M)) {
            LinearLayout linearLayout5 = this.U;
            if (linearLayout5 == null) {
                kotlin.jvm.internal.o.o("avatartContainer");
                throw null;
            }
            linearLayout5.setVisibility(0);
        } else {
            LinearLayout linearLayout6 = this.U;
            if (linearLayout6 == null) {
                kotlin.jvm.internal.o.o("avatartContainer");
                throw null;
            }
            linearLayout6.setVisibility(8);
        }
        TextView textView28 = this.f120790r;
        if (textView28 == null) {
            kotlin.jvm.internal.o.o("activityDesc");
            throw null;
        }
        textView28.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
        X6();
        View viewFindViewById21 = findViewById(R.id.f39296ho);
        viewFindViewById21.post(new o(viewFindViewById21, this, booleanExtra));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
