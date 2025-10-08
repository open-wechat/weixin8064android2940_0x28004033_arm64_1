package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.List;
import wq4.lq2;
import wq4.y72;

/* loaded from: classes2.dex */
public final class pm extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.bxf;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String headUrl;
        String nickname;
        sf2.e3 item = (sf2.e3) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        y72 y72Var = item.f355329d;
        FinderContact finderContact = y72Var.f414971d;
        String str = "";
        if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
            headUrl = "";
        }
        oe2.w wVar = new oe2.w(headUrl, null, 2, null);
        View viewN = holder.n(R.id.a9m);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319033o));
        TextView textView = (TextView) holder.n(R.id.obc);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Object[] objArr = new Object[1];
        FinderContact finderContact2 = y72Var.f414971d;
        if (finderContact2 != null && (nickname = finderContact2.getNickname()) != null) {
            str = nickname;
        }
        objArr[0] = str;
        Context context = holder.f20431e;
        String string = context.getString(R.string.elv, objArr);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, 15.0f));
        long j16 = y72Var.f414974g * 1000;
        ((TextView) holder.n(R.id.dke)).setText(context.getString(j16 > nt0.kc.c() ? R.string.f47788em0 : R.string.f47789em1, qp4.m1.f(context, j16, true)));
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.qgi);
        lq2 lq2Var = y72Var.f414975h;
        if (item.f355330e == null) {
            ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).getClass();
            item.f355330e = new p42.k(context);
        }
        p42.h hVar = item.f355330e;
        kotlin.jvm.internal.o.d(hVar);
        if (lq2Var == null) {
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        p42.k kVar = (p42.k) hVar;
        List listA = kVar.a(lq2Var);
        p42.e eVar = new p42.e((int) context.getResources().getDimension(R.dimen.f36470br), false, false);
        eVar.f324242d = p42.c.f324215d;
        boolean zC = kVar.c(eVar, listA);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMemberCardConvert", "intDslView isShouldUpdate:" + zC, null);
        if (frameLayout.getChildCount() == 1 && !zC) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMemberCardConvert", "reuse last view!", null);
            return;
        }
        frameLayout.removeAllViews();
        ViewGroup viewGroupD = kVar.d("FinderMember", eVar, listA, lq2Var, null);
        if (viewGroupD.getParent() != null && (viewGroupD.getParent() instanceof ViewGroup)) {
            ViewParent parent = viewGroupD.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(viewGroupD);
        }
        frameLayout.addView(viewGroupD);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.ui.oj.o0(((TextView) holder.n(R.id.obc)).getPaint(), 0.8f);
    }
}
