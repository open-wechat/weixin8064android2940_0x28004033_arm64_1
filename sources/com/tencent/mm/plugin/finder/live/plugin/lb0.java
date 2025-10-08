package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import wq4.ku1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class lb0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ pb0 f107296d;

    /* renamed from: e */
    public final /* synthetic */ ku1 f107297e;

    /* renamed from: f */
    public final /* synthetic */ boolean f107298f;

    /* renamed from: g */
    public final /* synthetic */ boolean f107299g;

    /* renamed from: h */
    public final /* synthetic */ boolean f107300h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb0(pb0 pb0Var, ku1 ku1Var, boolean z16, boolean z17, boolean z18) {
        super(0);
        this.f107296d = pb0Var;
        this.f107297e = ku1Var;
        this.f107298f = z16;
        this.f107299g = z17;
        this.f107300h = z18;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ImageSpan imageSpan;
        SpannableString spannableStringI;
        int length;
        FinderContact finderContact;
        String nickname;
        FinderContact finderContact2;
        String username;
        FinderContact finderContact3;
        pb0 pb0Var = this.f107296d;
        View view = pb0Var.f107821x;
        if (view != null) {
            pb0Var.w1(view);
        }
        pb0Var.K0(0);
        ViewGroup viewGroup = pb0Var.f3734d;
        viewGroup.setAlpha(0.01f);
        com.tencent.mm.ui.oj.o0(pb0.s1(pb0Var).getPaint(), 0.8f);
        String str = ((zd2.v0) pb0Var.S0().a(zd2.v0.class)).f444185n;
        ku1 ku1Var = this.f107297e;
        boolean zB = kotlin.jvm.internal.o.b(str, ku1Var.getString(4));
        boolean z16 = this.f107299g;
        boolean z17 = this.f107298f;
        boolean z18 = this.f107300h;
        String strX1 = (zB || z17 || z16 || z18) ? pb0.x1(z17, z16, z18) : "";
        if (strX1.length() == 0) {
            ud2.c1 c1Var = ud2.c1.f372194a;
            th1 th1Var = (th1) ku1Var.getCustom(8);
            LinkedList list = th1Var != null ? th1Var.getList(11) : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(9, ud2.g2.f372233h);
            imageSpan = (ImageSpan) ph5.n0.X(ud2.c1.q(c1Var, list, new int[]{9}, null, null, 0, null, null, 0, 0, null, linkedHashMap, com.tencent.mm.plugin.appbrand.jsapi.r6.CTRL_INDEX, null));
        } else {
            imageSpan = null;
        }
        th1 th1Var2 = (th1) ku1Var.getCustom(11);
        FinderContact finderContact4 = th1Var2 != null ? (FinderContact) th1Var2.getCustom(0) : null;
        String str2 = pb0Var.f107813p;
        if (finderContact4 != null) {
            StringBuilder sb6 = new StringBuilder("#initTopComment reply text span. reply to ");
            th1 th1Var3 = (th1) ku1Var.getCustom(11);
            sb6.append((th1Var3 == null || (finderContact3 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact3.getUsername());
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            TextPaint paint = pb0.s1(pb0Var).getPaint();
            kotlin.jvm.internal.o.f(paint, "getPaint(...)");
            md2.k4 k4Var = md2.k4.f304092a;
            CharSequence charSequenceUb = dz0.pa.Ub(paVar, context, paint, md2.k4.G0(k4Var, ku1Var.getString(4), ku1Var.getString(0), false, 4, null), 0, 8, null);
            bv4.m mVarC2 = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            dz0.pa paVar2 = (dz0.pa) mVarC2;
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            TextPaint paint2 = pb0.s1(pb0Var).getPaint();
            kotlin.jvm.internal.o.f(paint2, "getPaint(...)");
            th1 th1Var4 = (th1) ku1Var.getCustom(11);
            String str3 = (th1Var4 == null || (finderContact2 = (FinderContact) th1Var4.getCustom(0)) == null || (username = finderContact2.getUsername()) == null) ? "" : username;
            th1 th1Var5 = (th1) ku1Var.getCustom(11);
            CharSequence charSequenceUb2 = dz0.pa.Ub(paVar2, context2, paint2, md2.k4.G0(k4Var, str3, (th1Var5 == null || (finderContact = (FinderContact) th1Var5.getCustom(0)) == null || (nickname = finderContact.getNickname()) == null) ? "" : nickname, false, 4, null), 0, 8, null);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context3 = viewGroup.getContext();
            String strT1 = pb0.t1(pb0Var, strX1, imageSpan, viewGroup.getContext().getString(R.string.efk, charSequenceUb, charSequenceUb2));
            ((w90.e) xVar).getClass();
            spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context3, strT1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "#initTopComment normal span.", null);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context4 = viewGroup.getContext();
            String strConcat = pb0.t1(pb0Var, strX1, imageSpan, md2.k4.G0(md2.k4.f304092a, ku1Var.getString(4), ku1Var.getString(0), false, 4, null)).concat(" ");
            ((w90.e) xVar2).getClass();
            spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context4, strConcat);
        }
        if (strX1.length() > 0) {
            Drawable drawableA = ud2.u.a(ud2.v.f372356f, pb0.x1(z17, z16, z18), 0.0f, 0.0f, 6, null);
            String strX12 = pb0.x1(z17, z16, z18);
            float f16 = ud2.w.f372362k;
            spannableStringI.setSpan(new ud2.v(drawableA, new ud2.w(strX12, f16, f16, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_0_5), ud2.w.f372360i, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_5), ud2.w.f372361j, 0.0f, 128, null)), 0, strX1.length() + 0, 33);
            length = strX1.length() + 0;
        } else {
            length = 0;
        }
        if (imageSpan != null) {
            spannableStringI.setSpan(imageSpan, length, length + 1, 33);
        }
        TextView textViewS1 = pb0.s1(pb0Var);
        Context context5 = viewGroup.getContext();
        int i16 = R.dimen.co;
        textViewS1.setTextSize(0, is4.a.h(context5, z18 ? R.dimen.co : R.dimen.cb));
        pb0.s1(pb0Var).setText(spannableStringI);
        pb0.s1(pb0Var).setSingleLine(!z18);
        TextView textViewU1 = pb0Var.u1();
        Context context6 = viewGroup.getContext();
        if (z18) {
            i16 = R.dimen.cb;
        }
        textViewU1.setTextSize(0, is4.a.h(context6, i16));
        if (z18) {
            pb0Var.u1().setAlpha(0.55f);
        } else {
            pb0Var.u1().setAlpha(1.0f);
        }
        TextView textViewU12 = pb0Var.u1();
        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
        Context context7 = viewGroup.getContext();
        String string = ku1Var.getString(2);
        ((w90.e) xVar3).getClass();
        textViewU12.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context7, string));
        ScrollView scrollView = (ScrollView) ((oh5.n) pb0Var.f107816s).getValue();
        CharSequence text = pb0Var.u1().getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        scrollView.setVisibility(text.length() > 0 ? 0 : 8);
        pb0Var.u1().setMovementMethod(ScrollingMovementMethod.getInstance());
        pb0Var.u1().post(new kb0(pb0Var, ku1Var));
        return oh5.f0.f319900a;
    }
}
