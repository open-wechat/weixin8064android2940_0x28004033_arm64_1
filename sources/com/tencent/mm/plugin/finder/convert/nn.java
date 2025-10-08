package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;
import java.util.List;
import wq4.io2;

/* loaded from: classes2.dex */
public class nn extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f98422e;

    public nn(int i16) {
        this.f98422e = i16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43951f;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.g3 item = (sf2.g3) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        SpannableString spannableString = item.f355370f;
        if (spannableString == null || spannableString.length() == 0) {
            TextView textView = (TextView) holder.n(R.id.o_w);
            if (textView != null) {
                textView.setVisibility(8);
            }
            n(holder, item, i16);
            return;
        }
        TextView textView2 = (TextView) holder.n(R.id.o_w);
        if (textView2 != null) {
            textView2.setText(spannableString);
        }
        TextView textView3 = (TextView) holder.n(R.id.o_w);
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        n(holder, item, i16);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(holder.itemView, "split_horizontal_bar");
        aVar.sd(holder.itemView, qq1.a.Finder);
        aVar.xd(holder.itemView, 32, 1, false);
        aVar.da(holder.itemView, new mn(holder));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.o_w);
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
    }

    public final void n(c75.s0 s0Var, sf2.g3 g3Var, int i16) {
        oh5.f0 f0Var;
        RecyclerView recyclerViewF3;
        wq4.km kmVar = (wq4.km) g3Var.f355368d.getCustom(8);
        String string = kmVar != null ? kmVar.getString(0) : null;
        boolean z16 = string == null || string.length() == 0;
        io2 io2Var = g3Var.f355368d;
        if (!z16) {
            wq4.km kmVar2 = (wq4.km) io2Var.getCustom(8);
            if ((kmVar2 != null ? kmVar2.getInteger(1) : 0) > 0) {
                Context context = s0Var.f20431e;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMoreInterestDividerConvert", "insertBubbleToNextFeed fail, context is not activity!", null);
                    return;
                }
                d05.z zVar = d05.z.f207384a;
                if (!(activity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderHomeUIC finderHomeUIC = (FinderHomeUIC) zVar.a((AppCompatActivity) activity).a(FinderHomeUIC.class);
                int i17 = this.f98422e;
                FinderHomeTabFragment finderHomeTabFragmentE3 = finderHomeUIC.E3(i17);
                if (finderHomeTabFragmentE3 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMoreInterestDividerConvert", "insertBubbleToNextFeed fail, get tabType:" + i17 + " fragment fail!", null);
                    return;
                }
                com.tencent.mm.plugin.finder.viewmodel.component.kr krVar = (com.tencent.mm.plugin.finder.viewmodel.component.kr) d05.z.f207384a.b(finderHomeTabFragmentE3).a(com.tencent.mm.plugin.finder.viewmodel.component.kr.class);
                krVar.getClass();
                Context context2 = s0Var.f20431e;
                Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                if (activity2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMoreInterestDividerUIC", "insertBubbleToNextFeed fail, context is not activity!", null);
                    return;
                }
                d05.z zVar2 = d05.z.f207384a;
                if (!(activity2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderHomeTabFragment finderHomeTabFragmentE32 = ((FinderHomeUIC) zVar2.a((AppCompatActivity) activity2).a(FinderHomeUIC.class)).E3(i17);
                if (finderHomeTabFragmentE32 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMoreInterestDividerUIC", "insertBubbleToNextFeed fail, get tabType:" + i17 + " fragment fail!", null);
                    return;
                }
                krVar.f126916d = i17;
                androidx.lifecycle.c1 c1VarA = zVar2.b(finderHomeTabFragmentE32).a(u70.class);
                if (!((u70) c1VarA).J3()) {
                    c1VarA = null;
                }
                u70 u70Var = (u70) c1VarA;
                if (u70Var == null || (recyclerViewF3 = u70Var.F3()) == null) {
                    f0Var = null;
                } else {
                    androidx.recyclerview.widget.t2 t2Var = krVar.f126920h;
                    if (t2Var != null) {
                        recyclerViewF3.U0(t2Var);
                    }
                    com.tencent.mm.plugin.finder.viewmodel.component.jr jrVar = new com.tencent.mm.plugin.finder.viewmodel.component.jr(finderHomeTabFragmentE32, krVar, i17, i16);
                    krVar.f126920h = jrVar;
                    recyclerViewF3.f(jrVar);
                    if (krVar.f126919g == null) {
                        com.tencent.mm.plugin.finder.viewmodel.component.ir irVar = new com.tencent.mm.plugin.finder.viewmodel.component.ir(krVar);
                        AppCompatActivity activity3 = krVar.getActivity();
                        kotlin.jvm.internal.o.g(activity3, "activity");
                        ((FinderHomeUIC) zVar2.a(activity3).a(FinderHomeUIC.class)).f125541n.add(irVar);
                        krVar.f126919g = irVar;
                    }
                    f0Var = oh5.f0.f319900a;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMoreInterestDividerUIC", "insertBubbleToNextFeed fail,tabType:" + i17 + " fragment's recyclerview null!", null);
                    return;
                }
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("insertBubbleToNextFeed fail,bubble info:");
        wq4.km kmVar3 = (wq4.km) io2Var.getCustom(8);
        sb6.append(kmVar3 != null ? kmVar3.getString(0) : null);
        sb6.append(' ');
        wq4.km kmVar4 = (wq4.km) io2Var.getCustom(8);
        sb6.append(kmVar4 != null ? Integer.valueOf(kmVar4.getInteger(1)) : null);
        sb6.append("s, is invalid!");
        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMoreInterestDividerConvert", sb6.toString(), null);
    }
}
