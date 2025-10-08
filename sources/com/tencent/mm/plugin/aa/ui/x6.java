package com.tencent.mm.plugin.aa.ui;

import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.utils.WcPayTextApppearanceSpan;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68666a;

    public x6(PaylistAAUI paylistAAUI) {
        this.f68666a = paylistAAUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str;
        TextView textView;
        LinkedList linkedList;
        SpannableString spannableString;
        int i16;
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        wq4.d0 d0Var = (wq4.d0) obj;
        PaylistAAUI paylistAAUI = this.f68666a;
        if (d0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.PaylistAAUI", "queryDetailRes is null!!!", null);
            PaylistAAUI.a7(paylistAAUI, null);
            return null;
        }
        String str2 = d0Var.f396916f;
        Integer numValueOf = Integer.valueOf(d0Var.f396918h);
        Integer numValueOf2 = Integer.valueOf(d0Var.f396924q);
        Integer numValueOf3 = Integer.valueOf(d0Var.f396926s);
        Integer numValueOf4 = Integer.valueOf(d0Var.f396927t);
        Integer numValueOf5 = Integer.valueOf(d0Var.f396928u);
        LinkedList linkedList2 = d0Var.A;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "get queryDetailRes: %s, billNo: %s, type: %s, state: %s, is_launcher: %s, role: %s, role_state: %s, payer_list.size: %s", d0Var, str2, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, Integer.valueOf(linkedList2.size()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "paid_num: %s, plan_num: %s, activity_amount: %s", Integer.valueOf(d0Var.f396923p), Integer.valueOf(d0Var.f396921n), Long.valueOf(d0Var.D));
        View view = paylistAAUI.f68356m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/PaylistAAUI$4", "call", "(Lcom/tencent/mm/protocal/protobuf/AAQueryDetailRes;)Ljava/lang/Void;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/aa/ui/PaylistAAUI$4", "call", "(Lcom/tencent/mm/protocal/protobuf/AAQueryDetailRes;)Ljava/lang/Void;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        paylistAAUI.f68353J = d0Var.f396919i;
        paylistAAUI.K = d0Var.H;
        paylistAAUI.M = linkedList2.size() + 1;
        paylistAAUI.L = d0Var.f396917g;
        paylistAAUI.R = d0Var.f396918h;
        paylistAAUI.G.setBannerData(d0Var.f396913J);
        String str3 = d0Var.f396919i;
        String str4 = d0Var.f396917g;
        double dR = iz0.o.r(d0Var.f396920m);
        TextView textView2 = (TextView) paylistAAUI.findViewById(R.id.kse);
        oj.o0(textView2.getPaint(), 0.8f);
        StringBuilder sb6 = new StringBuilder();
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str5 = d0Var.f396919i;
        ((o53.a) u0Var).getClass();
        sb6.append(nt0.x1.c(str5));
        sb6.append(paylistAAUI.getString(R.string.hgy));
        textView2.setText(sb6.toString());
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) paylistAAUI.findViewById(R.id.krs), str3);
        TextView textView3 = (TextView) paylistAAUI.findViewById(R.id.ks7);
        TextView textView4 = (TextView) paylistAAUI.findViewById(R.id.ks8);
        int i28 = d0Var.f396918h;
        if (i28 == 4) {
            textView4.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView2.getLayoutParams();
            layoutParams.topMargin = is4.a.b(paylistAAUI.getContext(), 8);
            textView2.setLayoutParams(layoutParams);
            str = "";
            linkedList = linkedList2;
        } else {
            if (i28 == 2) {
                str = "";
                long j16 = d0Var.D;
                textView = textView4;
                if (j16 > d0Var.f396920m) {
                    String string = paylistAAUI.getString(R.string.f45744b8, Double.valueOf(iz0.o.r(j16)));
                    String string2 = paylistAAUI.getString(R.string.f45744b8, Double.valueOf(iz0.o.r(d0Var.f396920m)));
                    String str6 = paylistAAUI.getString(R.string.hgx) + string + paylistAAUI.getString(R.string.hgv) + string2;
                    spannableString = new SpannableString(str6);
                    WcPayTextApppearanceSpan wcPayTextApppearanceSpan = new WcPayTextApppearanceSpan(null, 0, (int) textView.getTextSize(), ColorStateList.valueOf(paylistAAUI.getResources().getColor(R.color.FG_1)), null);
                    wcPayTextApppearanceSpan.f170811d = com.tencent.mm.wallet_core.ui.r1.H(paylistAAUI.getContext(), 7);
                    linkedList = linkedList2;
                    WcPayTextApppearanceSpan wcPayTextApppearanceSpan2 = new WcPayTextApppearanceSpan(null, 0, (int) textView.getTextSize(), ColorStateList.valueOf(paylistAAUI.getResources().getColor(R.color.FG_1)), null);
                    wcPayTextApppearanceSpan2.f170811d = com.tencent.mm.wallet_core.ui.r1.H(paylistAAUI.getContext(), 7);
                    spannableString.setSpan(wcPayTextApppearanceSpan, str6.indexOf(string), str6.indexOf(string) + string.length(), 17);
                    spannableString.setSpan(wcPayTextApppearanceSpan2, str6.lastIndexOf(string2), str6.lastIndexOf(string2) + string2.length(), 17);
                }
                textView4 = textView;
                textView4.setText(spannableString);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "top title : %s", spannableString.toString());
            } else {
                str = "";
                textView = textView4;
            }
            linkedList = linkedList2;
            String string3 = paylistAAUI.getString(R.string.f45744b8, Double.valueOf(dR));
            String str7 = paylistAAUI.getString(R.string.hgx) + string3;
            spannableString = new SpannableString(str7);
            WcPayTextApppearanceSpan wcPayTextApppearanceSpan3 = new WcPayTextApppearanceSpan(null, 0, (int) textView.getTextSize(), ColorStateList.valueOf(paylistAAUI.getResources().getColor(R.color.FG_1)), null);
            wcPayTextApppearanceSpan3.f170811d = com.tencent.mm.wallet_core.ui.r1.H(paylistAAUI.getContext(), 7);
            spannableString.setSpan(wcPayTextApppearanceSpan3, str7.lastIndexOf(string3), str7.lastIndexOf(string3) + string3.length(), 17);
            textView4 = textView;
            textView4.setText(spannableString);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "top title : %s", spannableString.toString());
        }
        textView4.postDelayed(new e7(paylistAAUI, textView4, textView2), 100L);
        try {
            if (x8.K0(d0Var.E)) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context = paylistAAUI.getContext();
                ((w90.e) xVar).getClass();
                paylistAAUI.g7(textView3, com.tencent.mm.pluginsdk.ui.span.a0.i(context, str4), str, d0Var);
            } else {
                textView3.setClickable(true);
                textView3.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(paylistAAUI));
                textView3.post(new f7(paylistAAUI, textView3, str4, d0Var));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Aa.PaylistAAUI", e16, str, new Object[0]);
        }
        int i29 = d0Var.f396924q;
        if (i29 == 2) {
            paylistAAUI.C.setText(R.string.hgq);
            paylistAAUI.C.setTextColor(paylistAAUI.getResources().getColor(R.color.FG_1));
        } else if (i29 == 3) {
            paylistAAUI.C.setText(R.string.hgo);
            paylistAAUI.C.setTextColor(paylistAAUI.getResources().getColor(R.color.FG_1));
        } else {
            int i36 = d0Var.f396927t;
            if (i36 == 3) {
                paylistAAUI.f68360q.setVisibility(8);
                paylistAAUI.f68359p.setVisibility(0);
                paylistAAUI.C.setText(paylistAAUI.getString(R.string.hgz));
                paylistAAUI.C.setTextColor(paylistAAUI.getResources().getColor(R.color.FG_1));
                kz0.c cVarG0 = fz0.e.aa().G0(d0Var.f396916f);
                if (cVarG0 != null) {
                    cVarG0.field_status = 4;
                    fz0.e.aa().replace(cVarG0);
                }
            } else if (i36 == 2) {
                paylistAAUI.f68360q.setVisibility(8);
                paylistAAUI.f68359p.setVisibility(0);
                int i37 = d0Var.f396928u;
                if (i37 == 6) {
                    paylistAAUI.C.setText(paylistAAUI.getString(R.string.hgp));
                    paylistAAUI.C.setTextColor(paylistAAUI.getResources().getColor(R.color.a0u));
                } else if (i37 == 2) {
                    String string4 = paylistAAUI.getString(R.string.f45744b8, Double.valueOf(iz0.o.r(d0Var.f396922o)));
                    String str8 = paylistAAUI.getString(R.string.f48504hh4) + string4;
                    SpannableString spannableString2 = new SpannableString(str8);
                    WcPayTextApppearanceSpan wcPayTextApppearanceSpan4 = new WcPayTextApppearanceSpan(null, 0, (int) paylistAAUI.C.getTextSize(), ColorStateList.valueOf(paylistAAUI.getResources().getColor(R.color.a0u)), null);
                    wcPayTextApppearanceSpan4.f170811d = com.tencent.mm.wallet_core.ui.r1.H(paylistAAUI.getContext(), 4);
                    spannableString2.setSpan(wcPayTextApppearanceSpan4, str8.lastIndexOf(string4), str8.lastIndexOf(string4) + string4.length(), 17);
                    paylistAAUI.C.setText(spannableString2);
                    paylistAAUI.C.setTextColor(paylistAAUI.getResources().getColor(R.color.a0u));
                } else if (i37 == 1) {
                    String string5 = paylistAAUI.getString(R.string.f48505hh5);
                    String str9 = paylistAAUI.getString(R.string.f48504hh4) + string5;
                    SpannableString spannableString3 = new SpannableString(str9);
                    WcPayTextApppearanceSpan wcPayTextApppearanceSpan5 = new WcPayTextApppearanceSpan(null, 0, (int) paylistAAUI.C.getTextSize(), ColorStateList.valueOf(paylistAAUI.getResources().getColor(R.color.a0u)), null);
                    wcPayTextApppearanceSpan5.f170811d = com.tencent.mm.wallet_core.ui.r1.H(paylistAAUI.getContext(), 4);
                    spannableString3.setSpan(wcPayTextApppearanceSpan5, str9.lastIndexOf(string5), str9.lastIndexOf(string5) + string5.length(), 17);
                    paylistAAUI.C.setText(spannableString3);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.PaylistAAUI", "unhandled state, state: %s, type: %s, role: %s", Integer.valueOf(d0Var.f396924q), Integer.valueOf(d0Var.f396918h), Integer.valueOf(d0Var.f396927t));
                    paylistAAUI.C.setVisibility(8);
                }
            } else if (i36 == 1) {
                if (d0Var.f396918h == 4) {
                    int i38 = d0Var.f396928u;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "renderInstantPayAreaForCustomize role:%s", Integer.valueOf(i38));
                    if (i38 == 1) {
                        paylistAAUI.f68360q.setVisibility(0);
                        paylistAAUI.f68359p.setVisibility(8);
                        WalletTextView walletTextView = (WalletTextView) paylistAAUI.findViewById(R.id.k6j);
                        paylistAAUI.f68365v = walletTextView;
                        walletTextView.setVisibility(8);
                        ((TextView) paylistAAUI.f68360q.findViewById(R.id.ks6)).setVisibility(8);
                        wq4.a0 a0VarF = iz0.o.f(linkedList);
                        if (a0VarF != null && !x8.K0(a0VarF.f394332i)) {
                            paylistAAUI.B = a0VarF.f394332i;
                        }
                        Button button = (Button) paylistAAUI.f68360q.findViewById(R.id.f42620ks4);
                        paylistAAUI.f68366w = button;
                        int i39 = d0Var.f396924q;
                        if (i39 == 2 || i39 == 3) {
                            button.setVisibility(8);
                        } else {
                            button.setText(paylistAAUI.getString(R.string.hgu));
                            paylistAAUI.f68366w.setOnClickListener(new v5(paylistAAUI));
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) paylistAAUI.f68366w.getLayoutParams();
                            layoutParams2.topMargin = 0;
                            paylistAAUI.f68366w.setLayoutParams(layoutParams2);
                        }
                    } else if (i38 != 7) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "unknown type", null);
                    } else {
                        paylistAAUI.f68360q.setVisibility(8);
                        paylistAAUI.f68359p.setVisibility(0);
                        String string6 = paylistAAUI.getString(R.string.f45744b8, Double.valueOf(iz0.o.r(d0Var.f396929v)));
                        String str10 = paylistAAUI.getString(R.string.f48500hh0) + string6;
                        SpannableString spannableString4 = new SpannableString(str10);
                        WcPayTextApppearanceSpan wcPayTextApppearanceSpan6 = new WcPayTextApppearanceSpan(null, 0, (int) paylistAAUI.C.getTextSize(), ColorStateList.valueOf(paylistAAUI.getResources().getColor(R.color.a0u)), null);
                        wcPayTextApppearanceSpan6.f170811d = com.tencent.mm.wallet_core.ui.r1.H(paylistAAUI.getContext(), 4);
                        spannableString4.setSpan(wcPayTextApppearanceSpan6, str10.lastIndexOf(string6), str10.lastIndexOf(string6) + string6.length(), 17);
                        paylistAAUI.C.setText(spannableString4);
                        paylistAAUI.C.setTextColor(paylistAAUI.getResources().getColor(R.color.a0u));
                    }
                } else {
                    wq4.a0 a0VarF2 = iz0.o.f(linkedList);
                    int i46 = d0Var.f396928u;
                    if (i46 == 1 || (a0VarF2 != null && a0VarF2.f394330g == 1)) {
                        String str11 = String.format("%.2f", Double.valueOf(iz0.o.r(d0Var.f396929v)));
                        String string7 = paylistAAUI.getString(R.string.hgm);
                        String str12 = a0VarF2.f394332i;
                        paylistAAUI.Q = d0Var.f396929v;
                        int i47 = d0Var.f396924q;
                        paylistAAUI.f68360q.setVisibility(0);
                        paylistAAUI.f68359p.setVisibility(8);
                        paylistAAUI.f68366w = (Button) paylistAAUI.f68360q.findViewById(R.id.f42620ks4);
                        paylistAAUI.f68367x = (TextView) paylistAAUI.f68360q.findViewById(R.id.krr);
                        paylistAAUI.f68368y = (TextView) paylistAAUI.f68360q.findViewById(R.id.f42616ks0);
                        paylistAAUI.f68363t = (LinearLayout) paylistAAUI.findViewById(R.id.f42617ks1);
                        if (x8.K0(str12)) {
                            i16 = 8;
                            paylistAAUI.f68369z.setVisibility(8);
                        } else {
                            paylistAAUI.f68369z.setVisibility(0);
                            paylistAAUI.f68369z.setText(str12);
                            paylistAAUI.B = paylistAAUI.f68369z.getText().toString();
                            i16 = 8;
                        }
                        paylistAAUI.h7();
                        if (i47 == 2 || i47 == 3) {
                            paylistAAUI.f68366w.setVisibility(i16);
                            paylistAAUI.f68368y.setVisibility(i16);
                        } else {
                            paylistAAUI.f68367x.setVisibility(0);
                            paylistAAUI.f68368y.setVisibility(i16);
                        }
                        paylistAAUI.f68366w.setOnClickListener(new w5(paylistAAUI));
                        paylistAAUI.f68363t.setVisibility(0);
                        paylistAAUI.f68365v = (WalletTextView) paylistAAUI.findViewById(R.id.k6j);
                        TextView textView5 = (TextView) paylistAAUI.f68360q.findViewById(R.id.ks6);
                        paylistAAUI.f68365v.b();
                        paylistAAUI.f68365v.setText(str11);
                        paylistAAUI.f68365v.setTextSize(46.0f);
                        textView5.setText(string7);
                    } else if (i46 == 7 || (a0VarF2 != null && a0VarF2.f394330g == 7)) {
                        paylistAAUI.f68360q.setVisibility(8);
                        paylistAAUI.f68359p.setVisibility(0);
                        String string8 = paylistAAUI.getString(R.string.f45744b8, Double.valueOf(iz0.o.r(d0Var.f396929v)));
                        String str13 = paylistAAUI.getString(R.string.f48500hh0) + string8;
                        SpannableString spannableString5 = new SpannableString(str13);
                        WcPayTextApppearanceSpan wcPayTextApppearanceSpan7 = new WcPayTextApppearanceSpan(null, 0, (int) paylistAAUI.C.getTextSize(), ColorStateList.valueOf(paylistAAUI.getResources().getColor(R.color.a0u)), null);
                        wcPayTextApppearanceSpan7.f170811d = com.tencent.mm.wallet_core.ui.r1.H(paylistAAUI.getContext(), 4);
                        spannableString5.setSpan(wcPayTextApppearanceSpan7, str13.lastIndexOf(string8), str13.lastIndexOf(string8) + string8.length(), 17);
                        paylistAAUI.C.setText(spannableString5);
                        paylistAAUI.C.setTextColor(paylistAAUI.getResources().getColor(R.color.a0u));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.PaylistAAUI", "unhandled state, state: %s, type: %s, role: %s", Integer.valueOf(d0Var.f396924q), Integer.valueOf(d0Var.f396918h), Integer.valueOf(d0Var.f396927t));
                        paylistAAUI.f68360q.setVisibility(8);
                        paylistAAUI.C.setVisibility(8);
                    }
                }
            }
        }
        if (d0Var.f396927t == 2 && ((i27 = d0Var.f396924q) == 2 || i27 == 3 || d0Var.f396928u == 6)) {
            paylistAAUI.D.setText(paylistAAUI.getString(R.string.f48502hh2, Double.valueOf(iz0.o.r(d0Var.f396922o))));
            i17 = 0;
            paylistAAUI.D.setVisibility(0);
            i18 = 8;
        } else {
            i17 = 0;
            i18 = 8;
            paylistAAUI.D.setVisibility(8);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            wq4.a0 a0Var = (wq4.a0) it.next();
            if (a0Var.f394330g == 1) {
                arrayList3.add(a0Var);
            } else {
                arrayList2.add(a0Var);
            }
        }
        if (!arrayList3.isEmpty() || arrayList2.size() <= 0) {
            i19 = i17;
            i26 = i18;
            if (arrayList2.isEmpty() && arrayList3.size() > 0) {
                paylistAAUI.f68361r.setVisibility(i26);
                paylistAAUI.f7(arrayList3, paylistAAUI.getString(R.string.hgh, Integer.valueOf(arrayList3.size())), paylistAAUI.d7(d0Var.f396927t, d0Var.f396928u, d0Var.f396924q, d0Var.f396918h, linkedList));
            } else if (arrayList3.size() > 0 && arrayList2.size() > 0) {
                paylistAAUI.f68361r.setVisibility(i26);
                String string9 = paylistAAUI.getString(R.string.hgj, Integer.valueOf(arrayList3.size()), Integer.valueOf(arrayList2.size()));
                arrayList3.addAll(arrayList2);
                paylistAAUI.f7(arrayList3, string9, paylistAAUI.d7(d0Var.f396927t, d0Var.f396928u, d0Var.f396924q, d0Var.f396918h, linkedList));
            } else if (d0Var.f396918h == 4 && arrayList2.isEmpty()) {
                paylistAAUI.f68361r.setVisibility(i26);
                paylistAAUI.f68362s.setVisibility(i26);
                paylistAAUI.E.setVisibility(paylistAAUI.d7(d0Var.f396927t, d0Var.f396928u, d0Var.f396924q, d0Var.f396918h, linkedList) ? i19 : i26);
            } else {
                paylistAAUI.f68361r.setVisibility(i26);
                paylistAAUI.f68362s.setVisibility(i26);
            }
        } else {
            i19 = i17;
            i26 = i18;
            paylistAAUI.f7(arrayList2, paylistAAUI.getString(R.string.hgi, Integer.valueOf(arrayList2.size())), paylistAAUI.d7(d0Var.f396927t, d0Var.f396928u, d0Var.f396924q, d0Var.f396918h, linkedList));
            paylistAAUI.f68361r.setVisibility(i26);
        }
        paylistAAUI.addIconOptionMenu(i19, R.raw.icons_outlined_more, new d7(paylistAAUI, d0Var));
        if (d0Var.f396927t == 2 && !x8.K0(d0Var.f396919i) && d0Var.f396919i.equals(nt0.w1.s())) {
            paylistAAUI.F.setVisibility(i19);
            paylistAAUI.f68364u.setPadding(i19, i19, i19, lk.a(paylistAAUI.getContext(), 24));
        } else {
            paylistAAUI.F.setVisibility(i26);
            paylistAAUI.f68364u.setPadding(i19, i19, i19, lk.a(paylistAAUI.getContext(), 32));
        }
        if (paylistAAUI.F.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "no need to show bottom tv", null);
        } else if (x8.K0(d0Var.B)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "wording is null", null);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d0Var.B);
            if (d0Var.C == 1) {
                paylistAAUI.F.setClickable(true);
                String str14 = d0Var.B;
                com.tencent.mm.wallet_core.ui.r1.y0(paylistAAUI.F, str14, 0, str14.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new y6(paylistAAUI), true), paylistAAUI.getContext());
            } else {
                paylistAAUI.F.setText(spannableStringBuilder);
            }
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(paylistAAUI.getString(R.string.hh6));
        spannableStringBuilder2.setSpan(new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new s6(paylistAAUI, d0Var), true), i19, spannableStringBuilder2.length(), 18);
        paylistAAUI.E.setText(spannableStringBuilder2);
        paylistAAUI.hideLoading();
        return null;
    }
}
