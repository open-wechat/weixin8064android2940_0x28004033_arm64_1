package com.tencent.mm.plugin.profile.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.pluginsdk.ui.ProfileHdHeadImg;
import com.tencent.mm.pluginsdk.ui.preference.FMessageListView;
import com.tencent.mm.pluginsdk.ui.preference.PhoneNumPreference;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalContactInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.t6;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import dq4.k;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import l80.h;
import nt0.kc;
import nt0.s1;
import nt0.x1;
import o53.a;
import p53.u0;
import qp4.m1;
import qr.b1;
import r53.i3;
import rg0.j1;
import s44.i0;
import s44.r1;
import tf3.a0;
import ur.d;
import v55.c1;
import vr.v1;
import w90.e;
import x90.x;
import yf3.q7;
import yf3.u7;
import yf3.v7;
import yf3.w7;
import yf3.x7;
import yf3.y7;
import yf3.z7;
import yv0.w;

/* loaded from: classes7.dex */
public class NormalProfileHeaderPreference extends Preference implements View.OnClickListener, View.OnLongClickListener {
    public boolean K;
    public d3 L;
    public String M;
    public int N;
    public final Context P;
    public r Q;
    public View R;
    public a0 S;
    public boolean T;
    public boolean U;
    public int V;
    public boolean W;
    public FinderContact X;
    public k Y;
    public View.OnLayoutChangeListener Z;

    /* renamed from: p0, reason: collision with root package name */
    public String f144960p0;

    /* renamed from: x0, reason: collision with root package name */
    public int f144961x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f144962y0;

    public NormalProfileHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = false;
        this.Z = null;
        this.f144961x0 = 0;
        this.f144962y0 = 0;
        this.P = context;
    }

    public static String T(String str, String str2) {
        if (x8.K0(str)) {
            return null;
        }
        ((a) ((u0) n0.c(u0.class))).getClass();
        String strE = x1.e(str);
        if (!x8.K0(strE)) {
            return strE;
        }
        if (!x8.K0(str2)) {
            return str2;
        }
        ((a) ((u0) n0.c(u0.class))).getClass();
        return x1.c(str);
    }

    public static CharSequence W(Context context, d3 d3Var, int i16, String str, boolean z16) {
        String strE1;
        if (i16 == 9) {
            i16 = d3Var.getSource();
        }
        if (i16 == 1) {
            return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.bif) : d3Var.u2() ? context.getResources().getString(R.string.bie) : context.getResources().getString(R.string.big);
        }
        if (i16 == 6) {
            return context.getResources().getString(R.string.fbe);
        }
        String strP = null;
        if (i16 != 8) {
            if (i16 != 10) {
                if (i16 == 34) {
                    return context.getResources().getString(R.string.bho);
                }
                if (i16 == 48) {
                    return context.getResources().getString(R.string.bia);
                }
                if (i16 == 76) {
                    return context.getResources().getString(R.string.bi7);
                }
                if (i16 != 96) {
                    if (i16 == 161) {
                        return context.getResources().getString(R.string.f46955bi2);
                    }
                    if (i16 == 184) {
                        return context.getResources().getString(R.string.f46956bi3);
                    }
                    if (i16 == 3) {
                        return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.bii) : d3Var.u2() ? context.getResources().getString(R.string.bih) : context.getResources().getString(R.string.bij);
                    }
                    if (i16 != 4) {
                        if (i16 == 17) {
                            Activity activity = (Activity) context;
                            String strT = T(activity.getIntent().getStringExtra("share_card_username"), activity.getIntent().getStringExtra("share_card_nickname"));
                            if (x8.K0(strT)) {
                                strT = T(activity.getIntent().getStringExtra("source_from_user_name"), activity.getIntent().getStringExtra("source_from_nick_name"));
                            }
                            if (z16 || d3Var.f248405p0 > 1000000) {
                                if (x8.K0(strT)) {
                                    return context.getString(R.string.bhv);
                                }
                                x xVar = (x) n0.c(x.class);
                                String string = context.getString(R.string.bhu, strT);
                                ((e) xVar).getClass();
                                return com.tencent.mm.pluginsdk.ui.span.a0.i(context, string);
                            }
                            if (d3Var.u2()) {
                                if (x8.K0(strT)) {
                                    return context.getString(R.string.bhs);
                                }
                                x xVar2 = (x) n0.c(x.class);
                                String string2 = context.getString(R.string.bht, strT);
                                ((e) xVar2).getClass();
                                return com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2);
                            }
                            if (!x8.K0(strT)) {
                                return context.getString(R.string.bhw, strT);
                            }
                            x xVar3 = (x) n0.c(x.class);
                            String string3 = context.getString(R.string.bhx);
                            ((e) xVar3).getClass();
                            return com.tencent.mm.pluginsdk.ui.span.a0.i(context, string3);
                        }
                        if (i16 == 18) {
                            return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.f46958bi5) : d3Var.u2() ? context.getResources().getString(R.string.f46957bi4) : context.getResources().getString(R.string.bi6);
                        }
                        switch (i16) {
                            case 12:
                                break;
                            case 13:
                                break;
                            case 14:
                                break;
                            case 15:
                                return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.bic) : d3Var.u2() ? context.getResources().getString(R.string.bib) : context.getResources().getString(R.string.bid);
                            default:
                                switch (i16) {
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                        return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.bil) : d3Var.u2() ? context.getResources().getString(R.string.bik) : context.getResources().getString(R.string.bim);
                                    case 25:
                                        return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.bhq) : d3Var.u2() ? context.getResources().getString(R.string.bhp) : context.getResources().getString(R.string.bhr);
                                    case 30:
                                        return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.bi9) : d3Var.u2() ? context.getResources().getString(R.string.bi8) : context.getResources().getString(R.string.bi_);
                                    default:
                                        switch (i16) {
                                            case 58:
                                            case a9.CTRL_INDEX /* 59 */:
                                            case 60:
                                                return context.getResources().getString(R.string.fqr);
                                            default:
                                                return null;
                                        }
                                }
                        }
                    }
                    return context.getResources().getString(R.string.fbd);
                }
            }
            return (z16 || d3Var.f248405p0 > 1000000) ? context.getResources().getString(R.string.bio) : d3Var.u2() ? context.getResources().getString(R.string.bin) : context.getResources().getString(R.string.bip);
        }
        t6 t6VarS0 = w.da().S0(str);
        if (t6VarS0 == null) {
            strE1 = d3Var.e1();
        } else {
            strE1 = t6VarS0.field_chatroomName;
            if (x8.K0(strE1)) {
                strE1 = d3Var.e1();
            }
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strE1, true);
        if (d3VarN != null && !x8.K0(d3VarN.h1())) {
            strP = x8.K0(d3VarN.S0()) ? s1.p(d3VarN.h1()) : d3VarN.S0();
        }
        return (z16 || d3Var.f248405p0 > 1000000) ? !x8.K0(strP) ? context.getString(R.string.f46954bi1, strP) : context.getString(R.string.bhz) : d3Var.u2() ? context.getResources().getString(R.string.f46953bi0, strP) : context.getResources().getString(R.string.bhy);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0527  */
    @Override // com.tencent.mm.ui.base.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(android.view.View r37) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference.F(android.view.View):void");
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.R == null) {
            this.R = super.G(viewGroup);
        }
        return this.R;
    }

    public final String V(d3 d3Var) {
        String strL2;
        if (d3.E3(this.L.h1())) {
            Resources resources = this.P.getResources();
            Object[] objArr = new Object[1];
            objArr[0] = x8.K0(d3Var.X) ? ((a) ((u0) n0.c(u0.class))).ma(d3Var.W) : d3Var.X;
            strL2 = resources.getString(R.string.aoi, objArr).trim();
        } else {
            strL2 = d3Var.l2();
        }
        boolean z16 = x8.f182599a;
        return strL2 == null ? "" : strL2;
    }

    public i0 X() {
        View view = this.R;
        if (view != null) {
            return ((z7) view.getTag()).f436138v;
        }
        return null;
    }

    public final void Y(y7 y7Var, CharSequence charSequence, String str) throws Resources.NotFoundException {
        if (y7Var.getText() != null) {
            CharSequence text = y7Var.getText();
            y7Var.setText(charSequence);
            o55.r rVar = new o55.r(this.P, y7Var.getView());
            rVar.f316747u = new w7(this);
            rVar.f316750x = new x7(this, str);
            rVar.L = new q7(this, y7Var, text);
            if (!(y7Var.getView().getTag(R.id.ohu) instanceof int[])) {
                rVar.n(this.f144961x0, this.f144962y0);
            } else {
                int[] iArr = (int[]) y7Var.getView().getTag(R.id.ohu);
                rVar.n(iArr[0], iArr[1]);
            }
        }
    }

    public void Z() {
        FMessageListView fMessageListView;
        View view = this.R;
        if (view != null && (fMessageListView = ((z7) view.getTag()).f436135s) != null) {
            fMessageListView.b();
        }
        if (X() != null) {
            X().j3(0L);
        }
    }

    public void a0(boolean z16, int i16, boolean z17) {
        int iA = nk.a(this.f186180d);
        this.T = z16;
        this.U = z17;
        this.V = i16;
        this.W = r1.f();
        if (i16 <= 0) {
            this.V = iA;
        }
        r rVar = this.Q;
        if (rVar != null) {
            ((h0) rVar).notifyDataSetChanged();
        }
        m2.j("MicroMsg.NormalProfileHeaderPreference", "setHasStory action=%s weuiActionBarHeight=%s", Integer.valueOf(i16), Integer.valueOf(iA));
    }

    public final void b0(String str, d3 d3Var) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.NormalProfileHeaderPreference", "view stranger remark, username is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_Scene", this.N);
        intent.putExtra("Contact_mode_name_type", 0);
        intent.putExtra("Contact_ModStrangerRemark", true);
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("Contact_Nick", d3Var.S0());
        intent.putExtra("Contact_RemarkName", d3Var.F0());
        ((d) ((v1) n0.c(v1.class))).f375172d.v(intent, this.P);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        Context context = this.P;
        if (id6 == R.id.f42894lu3) {
            d3 d3Var = this.L;
            if (d3Var == null) {
                m2.e("MicroMsg.NormalProfileHeaderPreference", "contact is null", null);
            } else if (d3Var.u2()) {
                PhoneNumPreference phoneNumPreference = (PhoneNumPreference) ((h0) this.Q).h("contact_profile_phone");
                Intent intent = new Intent();
                intent.putExtra("Contact_Scene", this.N);
                intent.putExtra("Contact_User", d3Var.h1());
                intent.putExtra("view_mode", true);
                phoneNumPreference.getClass();
                intent.putExtra("contact_phone_number_by_md5", (String) null);
                intent.putExtra("contact_phone_number_list", d3Var.f248423x1);
                ((d) ((v1) n0.c(v1.class))).f375172d.j(intent, context);
            } else if (x8.K0(d3Var.Q0())) {
                b0(d3Var.h1(), d3Var);
            } else {
                b0(d3Var.Q0(), d3Var);
            }
        } else if (id6 == R.id.jp_) {
            a0 a0Var = this.S;
            if (a0Var != null) {
                a0Var.e();
            }
        } else if (id6 == R.id.cey) {
            String strH1 = this.L.h1();
            Intent intent2 = new Intent(context, (Class<?>) ProfileHdHeadImg.class);
            intent2.putExtra(d4.COL_USERNAME, strH1);
            Context context2 = this.P;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "clickAvatar", "(Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "clickAvatar", "(Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            l1.fa(((Activity) context).getIntent(), 16, 1, this.L.h1());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int id6 = view.getId();
        Context context = this.P;
        if (id6 == R.id.cff || id6 == R.id.cf6 || id6 == R.id.f40545cf0 || id6 == R.id.cf7) {
            TextView textView = (TextView) view;
            if (textView.getText() != null) {
                String string = textView.getText().toString();
                int iIndexOf = string.indexOf(58);
                if (iIndexOf >= 0) {
                    string = string.substring(iIndexOf + 1).trim();
                }
                SpannableString spannableString = new SpannableString(textView.getText());
                spannableString.setSpan(new BackgroundColorSpan(context.getResources().getColor(R.color.FG_3)), iIndexOf >= 0 ? iIndexOf + 2 : 0, textView.getText().length(), 33);
                Y(new u7(this, textView), spannableString, string);
            }
            ie0.a.i(true, this, "com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        if (id6 != R.id.cf8) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        if (c1.f378898a.g(new RepairerConfigGlobalContactInfo()) == 1) {
            ((h) ((b1) n0.c(b1.class))).Ia(x8.G1(this.L.h1()) + "-" + m1.d("yyyy-MM-dd_HH:mm:ss", kc.e()) + ".txt", this.L);
        }
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view;
        if (mMNeat7extView.a() != null) {
            String string2 = mMNeat7extView.a().toString();
            SpannableString spannableString2 = new SpannableString(mMNeat7extView.a());
            spannableString2.setSpan(new BackgroundColorSpan(context.getResources().getColor(R.color.FG_3)), 0, mMNeat7extView.a().length(), 33);
            Y(new v7(this, mMNeat7extView), spannableString2, string2);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }

    public NormalProfileHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = false;
        this.Z = null;
        this.f144961x0 = 0;
        this.f144962y0 = 0;
        this.P = context;
    }

    public NormalProfileHeaderPreference(Context context) {
        super(context);
        this.K = false;
        this.Z = null;
        this.f144961x0 = 0;
        this.f144962y0 = 0;
        this.P = context;
    }
}
