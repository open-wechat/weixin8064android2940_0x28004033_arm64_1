package com.tencent.mm.plugin.finder.viewmodel.component;

import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;
import wq4.gh2;
import wq4.lk2;
import wq4.mq2;

/* loaded from: classes2.dex */
public final class bv implements com.tencent.mm.plugin.finder.view.r9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kv f125909d;

    public bv(kv kvVar) {
        this.f125909d = kvVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
        kv kvVar = this.f125909d;
        SparseArray sparseArray = kvVar.f126933d;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i26 = 0; i26 < size; i26++) {
                int iKeyAt = sparseArray.keyAt(i26);
                sf2.l4 l4Var = (sf2.l4) sparseArray.valueAt(i26);
                if (i18 == iKeyAt) {
                    sf2.y1 y1Var = l4Var.f355449a;
                    al2 al2VarK3 = null;
                    sf2.p4 p4Var = y1Var != null ? y1Var.f355683h : null;
                    if (p4Var != null) {
                        AppCompatActivity context = kvVar.getActivity();
                        kotlin.jvm.internal.o.g(context, "context");
                        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                        if (jzVar != null) {
                            al2VarK3 = jzVar.K3(iKeyAt);
                            al2VarK3.set(14, Integer.valueOf(iKeyAt));
                        }
                        p4Var.f355518d = al2VarK3;
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        sf2.p4 p4Var;
        gh2 gh2Var;
        mq2 mq2Var;
        lk2 lk2Var;
        sf2.p4 p4Var2;
        kv kvVar = this.f125909d;
        AppCompatActivity activity = kvVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "onFragmentChange from=" + i16 + " to=" + i17 + ",fromType=" + i18 + " toType=" + i19 + ",curTabType=" + ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).C3(), null);
        SparseArray sparseArray = kvVar.f126933d;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i26 = 0; i26 < size; i26++) {
                sparseArray.keyAt(i26);
                sf2.y1 y1Var = ((sf2.l4) sparseArray.valueAt(i26)).f355449a;
                if (((y1Var == null || (p4Var2 = y1Var.f355683h) == null) ? null : p4Var2.f355515a) == sf2.o4.f355504d) {
                    com.tencent.mm.plugin.finder.view.oe oeVar = com.tencent.mm.plugin.finder.view.oe.f124737h;
                    if (y1Var != null && (p4Var = y1Var.f355683h) != null && (gh2Var = p4Var.f355516b) != null && (mq2Var = (mq2) gh2Var.getCustom(0)) != null && (lk2Var = (lk2) mq2Var.getCustom(0)) != null) {
                        raVar = new com.tencent.mm.plugin.finder.extension.reddot.ra();
                        raVar.y0(lk2Var);
                    }
                    kvVar.I3(oeVar, raVar);
                    return;
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
    }
}
