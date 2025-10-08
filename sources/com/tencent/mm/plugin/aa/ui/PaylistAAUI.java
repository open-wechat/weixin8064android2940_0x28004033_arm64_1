package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.utils.WcPayTextApppearanceSpan;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes10.dex */
public class PaylistAAUI extends BaseAAPresenterActivity {
    public static final /* synthetic */ int S = 0;
    public String A;
    public String B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public WcPayBannerView G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f68353J;
    public String K;
    public String L;
    public int M;
    public String N;
    public String P;
    public long Q;
    public int R;

    /* renamed from: m */
    public View f68356m;

    /* renamed from: p */
    public LinearLayout f68359p;

    /* renamed from: q */
    public LinearLayout f68360q;

    /* renamed from: r */
    public LinearLayout f68361r;

    /* renamed from: s */
    public LinearLayout f68362s;

    /* renamed from: t */
    public LinearLayout f68363t;

    /* renamed from: u */
    public RelativeLayout f68364u;

    /* renamed from: v */
    public WalletTextView f68365v;

    /* renamed from: w */
    public Button f68366w;

    /* renamed from: x */
    public TextView f68367x;

    /* renamed from: y */
    public TextView f68368y;

    /* renamed from: z */
    public TextView f68369z;

    /* renamed from: h */
    public final lz0.w f68354h = (lz0.w) this.f68293f.a(this, lz0.w.class);

    /* renamed from: i */
    public final lz0.p f68355i = (lz0.p) this.f68293f.b(this, lz0.p.class);

    /* renamed from: n */
    public Dialog f68357n = null;

    /* renamed from: o */
    public Dialog f68358o = null;

    public static void W6(PaylistAAUI paylistAAUI) {
        paylistAAUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click urgeAAPay", null);
        paylistAAUI.hideLoading();
        paylistAAUI.f68357n = com.tencent.mm.wallet_core.ui.b2.h(paylistAAUI, false, null);
        lz0.v vVar = paylistAAUI.f68354h.f301468g;
        vVar.getClass();
        ((e65.q) ((e65.q) e65.u.d()).u(vVar).s(new f6(paylistAAUI))).p(new e6(paylistAAUI));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 8, Integer.valueOf(paylistAAUI.R));
    }

    public static void Y6(PaylistAAUI paylistAAUI, wq4.v vVar) {
        paylistAAUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click doPay", null);
        boolean z16 = paylistAAUI.getIntent().getIntExtra("enter_scene", 0) == 1;
        String str = vVar.f412125f;
        paylistAAUI.H = vVar.f412126g;
        paylistAAUI.N = vVar.f412128i;
        paylistAAUI.P = vVar.f412130n;
        iz0.o.q(paylistAAUI, str, z16, vVar.f412127h, paylistAAUI.f68353J, paylistAAUI.I, 233);
    }

    public static void Z6(PaylistAAUI paylistAAUI, String str) {
        tw4.e1.x(paylistAAUI.getContext(), str, "", paylistAAUI.getContext().getString(R.string.ga_), new t6(paylistAAUI));
    }

    public static void a7(PaylistAAUI paylistAAUI, String str) {
        paylistAAUI.hideLoading();
        if (x8.K0(str)) {
            co.a.makeText(paylistAAUI, R.string.a4, 1).show();
        } else {
            co.a.makeText(paylistAAUI, str, 1).show();
        }
    }

    public static void b7(PaylistAAUI paylistAAUI) {
        paylistAAUI.showCircleStWcKb();
        xf4.l.b(paylistAAUI, paylistAAUI.getString(R.string.aw), paylistAAUI.A, paylistAAUI.getString(R.string.hyh), true, 20, new l6(paylistAAUI), new n6(paylistAAUI));
    }

    public final void c7() {
        this.f68357n = com.tencent.mm.wallet_core.ui.b2.e(this, false, false, null);
        View view = this.f68356m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/PaylistAAUI", "fetchAADetailAndInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/aa/ui/PaylistAAUI", "fetchAADetailAndInit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        lz0.t tVar = this.f68354h.f301463b;
        tVar.getClass();
        ((e65.q) ((e65.q) e65.u.d()).u(tVar).s(new x6(this))).p(new w6(this));
    }

    public final boolean d7(int i16, int i17, int i18, int i19, List list) {
        return (x8.K0(this.I) || com.tencent.mm.storage.d3.A4(this.I) || com.tencent.mm.storage.d3.e4(this.I) || i19 != 4 || list.size() != 1) && i16 == 2 && i17 != 6 && i18 == 1;
    }

    public void e7(int i16, Intent intent) {
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "pay success, payMsgId: %s", this.H);
            RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) intent.getParcelableExtra("key_realname_guide_helper");
            if (realnameGuideHelper != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "do realname guide", null);
                Intent intent2 = new Intent();
                intent2.putExtra("key_realname_guide_helper", realnameGuideHelper);
                oq4.l.j(this, "wallet_core", ".id_verify.RealnameDialogActivity", intent2, null);
            }
            iz0.o.b(this.I);
            finish();
            lz0.w wVar = this.f68354h;
            lz0.u uVar = wVar.f301465d;
            String str = this.H;
            String str2 = this.f68353J;
            String str3 = this.N;
            uVar.getClass();
            ((e65.q) e65.u.g(str, str2, str3)).u(uVar).s(new j6(this));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(407L, 12L, 1L, false);
            String stringExtra = intent.getStringExtra("key_trans_id");
            long j16 = this.Q;
            String str4 = this.P;
            lz0.s sVar = wVar.f301466e;
            sVar.getClass();
            ((e65.q) e65.u.g(Long.valueOf(j16), str4, stringExtra)).u(sVar);
        }
    }

    public final void f7(List list, String str, boolean z16) {
        String strD;
        String string;
        String string2;
        boolean z17;
        ((TextView) findViewById(R.id.ksk)).setText(str);
        boolean z18 = false;
        this.E.setVisibility(z16 ? 0 : 8);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ksl);
        linearLayout.removeAllViews();
        int i16 = 0;
        while (i16 < list.size()) {
            wq4.a0 a0Var = (wq4.a0) list.get(i16);
            boolean z19 = i16 >= list.size() - 1 ? true : z18;
            LinearLayout linearLayout2 = (LinearLayout) getLayoutInflater().inflate(R.layout.c91, linearLayout, z18);
            ImageView imageView = (ImageView) linearLayout2.findViewById(R.id.ks_);
            TextView textView = (TextView) linearLayout2.findViewById(R.id.ksc);
            TextView textView2 = (TextView) linearLayout2.findViewById(R.id.ksd);
            TextView textView3 = (TextView) linearLayout2.findViewById(R.id.ksa);
            LinearLayout linearLayout3 = (LinearLayout) linearLayout2.findViewById(R.id.ksb);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, a0Var.f394327d);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = getContext();
            String str2 = a0Var.f394327d;
            lz0.p pVar = this.f68355i;
            pVar.getClass();
            if (x8.K0(str2)) {
                strD = "";
            } else {
                String strB = pVar.f430116o.b("chatroom");
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                strD = nt0.x1.d(str2, strB);
            }
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strD, textSize));
            int i17 = a0Var.f394330g;
            if (i17 == 7) {
                String string3 = getString(R.string.b8, Double.valueOf(iz0.o.r(a0Var.f394328e)));
                String str3 = getString(R.string.hh0) + string3;
                SpannableString spannableString = new SpannableString(str3);
                WcPayTextApppearanceSpan wcPayTextApppearanceSpan = new WcPayTextApppearanceSpan(null, 0, (int) textView2.getTextSize(), ColorStateList.valueOf(getResources().getColor(R.color.a0u)), null);
                wcPayTextApppearanceSpan.f170811d = com.tencent.mm.wallet_core.ui.r1.H(getContext(), 7);
                spannableString.setSpan(wcPayTextApppearanceSpan, str3.lastIndexOf(string3), str3.lastIndexOf(string3) + string3.length(), 17);
                textView2.setText(spannableString);
                textView2.setTextColor(getResources().getColor(R.color.a0u));
                textView2.setVisibility(0);
                String strA = iz0.o.a(a0Var.f394331h, a0Var.f394332i);
                if (x8.K0(strA)) {
                    linearLayout3.setGravity(16);
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(strA);
                    textView3.setVisibility(0);
                    linearLayout3.setGravity(48);
                }
                if (!x8.K0(a0Var.f394332i)) {
                    textView3.setText(iz0.o.j(60, textView3.getText().toString()));
                }
                linearLayout2 = linearLayout2;
                linearLayout.addView(linearLayout2);
            } else if (i17 == 1) {
                long j16 = a0Var.f394328e;
                if (j16 > 0) {
                    string2 = getString(R.string.b8, Double.valueOf(iz0.o.r(j16)));
                    string = getString(R.string.hgl) + string2;
                } else {
                    string = getString(R.string.hgl);
                    string2 = "";
                }
                SpannableString spannableString2 = new SpannableString(string);
                WcPayTextApppearanceSpan wcPayTextApppearanceSpan2 = new WcPayTextApppearanceSpan(null, 0, (int) textView2.getTextSize(), ColorStateList.valueOf(getResources().getColor(R.color.a0w)), null);
                wcPayTextApppearanceSpan2.f170811d = com.tencent.mm.wallet_core.ui.r1.H(getContext(), 7);
                spannableString2.setSpan(wcPayTextApppearanceSpan2, string.lastIndexOf(string2), string.lastIndexOf(string2) + string2.length(), 17);
                textView2.setText(spannableString2);
                textView2.setTextColor(getResources().getColor(R.color.a0w));
                textView2.setVisibility(0);
                if (x8.K0(a0Var.f394332i)) {
                    linearLayout3.setGravity(16);
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(iz0.o.j(60, a0Var.f394332i));
                    textView3.setVisibility(0);
                    linearLayout3.setGravity(48);
                }
                linearLayout.addView(linearLayout2);
            } else {
                textView2.setVisibility(8);
                if (x8.K0(a0Var.f394332i)) {
                    linearLayout3.setGravity(16);
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(iz0.o.j(60, a0Var.f394332i));
                    textView3.setVisibility(0);
                    linearLayout3.setGravity(48);
                }
                linearLayout.addView(linearLayout2);
            }
            View viewFindViewById = linearLayout2.findViewById(R.id.d0v);
            if (z19) {
                viewFindViewById.setBackgroundColor(getContext().getResources().getColor(R.color.a));
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                z17 = false;
                layoutParams.height = 0;
                viewFindViewById.setLayoutParams(layoutParams);
            } else {
                z17 = false;
                viewFindViewById.setBackgroundColor(getContext().getResources().getColor(R.color.a4m));
            }
            textView3.setContentDescription(getString(R.string.gah) + "\uff0c" + textView3.getText().toString());
            i16++;
            z18 = z17;
        }
    }

    public final void g7(TextView textView, SpannableString spannableString, String str, wq4.d0 d0Var) throws Resources.NotFoundException {
        int i16;
        int i17;
        Drawable drawable = getResources().getDrawable(R.raw.icons_outlined_album);
        drawable.setColorFilter(getResources().getColor(R.color.a5), PorterDuff.Mode.SRC_ATOP);
        drawable.setBounds(0, 0, lk.a(getContext(), 20), lk.a(getContext(), 20));
        y45.n nVar = new y45.n(drawable, 1);
        com.tencent.mm.wallet_core.ui.a0 a0Var = new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new j7(this, d0Var, textView), true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableString);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
        if (!x8.K0(d0Var.E)) {
            spannableStringBuilder.setSpan(nVar, 0, 1, 17);
            spannableStringBuilder.setSpan(a0Var, 0, spannableStringBuilder2.length(), 18);
        }
        TextPaint paint = textView.getPaint();
        int measuredWidth = textView.getMeasuredWidth();
        float fMeasureText = measuredWidth - (paint.measureText(" ...  ") + lk.a(getContext(), 19));
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, paint, measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int lineCount = staticLayout.getLineCount();
        if (lineCount <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "lineCount <= 0", null);
            return;
        }
        if (lineCount <= 2) {
            textView.setText(spannableStringBuilder);
            return;
        }
        int lineEnd = staticLayout.getLineEnd(0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableString.subSequence(0, lineEnd + new StaticLayout(spannableString.subSequence(lineEnd, spannableString.length()), paint, (int) fMeasureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineEnd(0)));
        spannableStringBuilder3.append((CharSequence) " ...  ");
        if (x8.K0(d0Var.E)) {
            i16 = 17;
            i17 = 18;
        } else {
            i16 = 17;
            spannableStringBuilder3.setSpan(nVar, 0, 1, 17);
            i17 = 18;
            spannableStringBuilder3.setSpan(a0Var, 0, spannableStringBuilder2.length(), 18);
        }
        Drawable drawable2 = getResources().getDrawable(R.raw.aa_paylist_unfold);
        drawable2.setColorFilter(getResources().getColor(R.color.FG_2), PorterDuff.Mode.SRC_ATOP);
        drawable2.setBounds(0, 0, lk.a(getContext(), 19), lk.a(getContext(), 19));
        spannableStringBuilder3.setSpan(new y45.n(drawable2, 1), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableString);
        spannableStringBuilder4.append((CharSequence) " ");
        if (!x8.K0(d0Var.E)) {
            spannableStringBuilder4.setSpan(nVar, 0, 1, i16);
            spannableStringBuilder4.setSpan(a0Var, 0, spannableStringBuilder2.length(), i17);
        }
        Drawable drawable3 = getResources().getDrawable(R.raw.aa_paylist_collapse);
        drawable3.setColorFilter(getResources().getColor(R.color.FG_2), PorterDuff.Mode.SRC_ATOP);
        drawable3.setBounds(0, 0, lk.a(getContext(), 19), lk.a(getContext(), 19));
        spannableStringBuilder4.setSpan(new y45.n(drawable3, 1), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
        if (staticLayout.getLineCount() <= 2) {
            textView.setText(spannableString);
            textView.setOnClickListener(null);
        } else {
            textView.setText(spannableStringBuilder3);
            textView.setOnClickListener(new u5(this, textView, spannableStringBuilder3, spannableStringBuilder4));
            textView.setSelected(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c92;
    }

    public final void h7() {
        if (x8.K0(this.A)) {
            getString(R.string.hgr);
            String string = !x8.K0(this.B) ? getString(R.string.hgs) : getString(R.string.hgr);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f68367x, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new o6(this), true), getContext());
            this.f68367x.setVisibility(0);
            oj.q0(this.f68367x.getPaint());
            this.f68368y.setVisibility(8);
        } else {
            String string2 = getString(R.string.hgt);
            String string3 = getString(R.string.b9z, this.A, string2);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f68368y, string3, spannableStringI.length() - string2.length(), spannableStringI.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new p6(this), true), getContext());
            this.f68367x.setVisibility(8);
            this.f68368y.setVisibility(0);
            oj.q0(this.f68368y.getPaint());
        }
        int iB = is4.a.b(getContext(), 6);
        int iB2 = is4.a.b(getContext(), 0);
        if (x8.K0(this.B)) {
            this.f68367x.setPadding(iB, iB, iB, iB);
            this.f68368y.setPadding(iB, iB, iB, iB);
        } else {
            this.f68367x.setPadding(iB, iB2, iB, iB);
            this.f68368y.setPadding(iB, iB2, iB, iB);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void hideLoading() {
        Dialog dialog = this.f68357n;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f68357n.dismiss();
        this.f68357n = null;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 233) {
            e7(i17, intent);
            return;
        }
        if (i16 != 222) {
            if (i16 == 234 && i17 == -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "PAY_AA_TYPE_BY_PERSON_CUSTOMIZE_CODE resultCode == RESULT_OK", null);
                finish();
                return;
            }
            return;
        }
        if (i17 == -1) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "select chatroom\uff1a%s", stringExtra);
            if (x8.K0(stringExtra)) {
                return;
            }
            Intent intent2 = new Intent(getContext(), (Class<?>) LaunchAAUI.class);
            intent2.putExtra("enter_scene", 3);
            intent2.putExtra("chatroom_name", stringExtra);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/PaylistAAUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/aa/ui/PaylistAAUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new g6(this));
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.I = getIntent().getStringExtra("chatroom");
        this.f68359p = (LinearLayout) findViewById(R.id.ksf);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ks5);
        this.f68360q = linearLayout;
        this.f68369z = (TextView) linearLayout.findViewById(R.id.ks2);
        this.f68361r = (LinearLayout) findViewById(R.id.krt);
        this.f68362s = (LinearLayout) findViewById(R.id.ksh);
        this.f68364u = (RelativeLayout) findViewById(R.id.kry);
        this.C = (TextView) findViewById(R.id.ksg);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.G = wcPayBannerView;
        wcPayBannerView.a();
        oj.o0(this.C.getPaint(), 0.8f);
        this.D = (TextView) findViewById(R.id.krx);
        this.f68356m = findViewById(R.id.m7j);
        TextView textView = (TextView) findViewById(R.id.ksi);
        this.E = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.E.setClickable(true);
        this.E.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(R.string.hh6));
        spannableStringBuilder.setSpan(new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new u6(this), true), 0, spannableStringBuilder.length(), 18);
        this.E.setText(spannableStringBuilder);
        TextView textView2 = (TextView) findViewById(R.id.krw);
        this.F = textView2;
        oj.o0(textView2.getPaint(), 0.8f);
        c7();
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean shouldEnsureSoterConnection() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(iz0.b.class);
    }
}
