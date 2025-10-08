package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderEmojiListUIC;

/* loaded from: classes2.dex */
public final class cg extends po2.y {

    /* renamed from: a, reason: collision with root package name */
    public final FinderProfileTabUIC f116665a;

    public cg(FinderProfileTabUIC tabUIC) {
        kotlin.jvm.internal.o.g(tabUIC, "tabUIC");
        this.f116665a = tabUIC;
    }

    @Override // po2.y, po2.z
    public void a(Context context, po2.i tab) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        super.a(context, tab);
        tab.e(false);
    }

    @Override // po2.y, po2.z
    public void b(Context context, po2.i tab) {
        FinderEmojiListUIC finderEmojiListUIC;
        FinderEmojiListUIC finderEmojiListUIC2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        super.b(context, tab);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabViewAction", "TabViewAction super.onTabSelected after", null);
        tab.e(true);
        if (((ag) tab).f329214i == R.string.f3s) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            f3Var.Af(context, false, f3Var.f230322p);
        }
        if (tab.f329204b == 70) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            FinderHomeTabFragment finderHomeTabFragmentR4 = ((FinderProfileTabUIC) c1VarA).r4(FinderProfileEmojiFragment.class);
            if (finderHomeTabFragmentR4 != null && (finderEmojiListUIC2 = (FinderEmojiListUIC) zVar.b(finderHomeTabFragmentR4).e(FinderEmojiListUIC.class)) != null) {
                finderEmojiListUIC2.G3();
            }
        } else {
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context).a(FinderProfileTabUIC.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            FinderHomeTabFragment finderHomeTabFragmentR42 = ((FinderProfileTabUIC) c1VarA2).r4(FinderProfileEmojiFragment.class);
            if (finderHomeTabFragmentR42 != null && (finderEmojiListUIC = (FinderEmojiListUIC) zVar2.b(finderHomeTabFragmentR42).e(FinderEmojiListUIC.class)) != null) {
                finderEmojiListUIC.f125519x = false;
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("page_out", finderEmojiListUIC, finderEmojiListUIC.E3(), 10, false);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabViewAction", "TabViewAction onTabSelected before", null);
        FinderProfileTabUIC finderProfileTabUIC = this.f116665a;
        finderProfileTabUIC.getClass();
        ah0.v.V(new lh(tab, finderProfileTabUIC));
    }
}
