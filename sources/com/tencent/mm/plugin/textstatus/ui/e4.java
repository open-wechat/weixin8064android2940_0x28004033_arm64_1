package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class e4 implements hq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f163953a;

    public e4(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        this.f163953a = textStatusCardFeedsActivity;
    }

    @Override // hq.a
    public void onPageSelected(int i16) {
        s44.n0 n0Var;
        c75.s0 s0Var;
        c75.s0 s0Var2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCardFeedsActivity", "onPageSelected pos:" + i16, null);
        TextStatusCardFeedsActivity textStatusCardFeedsActivity = this.f163953a;
        TextStatusCardFeedUIC textStatusCardFeedUIC = (TextStatusCardFeedUIC) textStatusCardFeedsActivity.component(TextStatusCardFeedUIC.class);
        l3 l3Var = TextStatusCardFeedsActivity.f163539p;
        WxRecyclerView wxRecyclerViewP6 = textStatusCardFeedsActivity.P6();
        textStatusCardFeedUIC.getClass();
        androidx.recyclerview.widget.h3 h3VarP0 = wxRecyclerViewP6.p0(i16, false);
        c75.s0 s0Var3 = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
        if (s0Var3 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCardFeedUIC", "onPageListSelected: failed, pos=" + i16 + ", childCount=" + wxRecyclerViewP6.getChildCount(), null);
        } else {
            WeakReference weakReference = textStatusCardFeedUIC.f163831e;
            boolean z16 = ((weakReference == null || (s0Var2 = (c75.s0) weakReference.get()) == null) ? null : s0Var2.f20434h) instanceof t1;
            textStatusCardFeedUIC.f163831e = new WeakReference(s0Var3);
            StringBuilder sb6 = new StringBuilder("onPageListSelected: ");
            sb6.append(i16);
            sb6.append(", fromPagerScroll=");
            sb6.append(z16);
            sb6.append(", pagerIdentify=");
            WeakReference weakReference2 = textStatusCardFeedUIC.f163831e;
            Object obj = (weakReference2 == null || (s0Var = (c75.s0) weakReference2.get()) == null) ? null : s0Var.f20434h;
            t1 t1Var = obj instanceof t1 ? (t1) obj : null;
            sb6.append(t1Var != null ? t1Var.getIdentify() : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCardFeedUIC", sb6.toString(), null);
            if (z16) {
                c75.s0 s0VarD3 = textStatusCardFeedUIC.D3();
                Object obj2 = s0VarD3 != null ? s0VarD3.f20434h : null;
                n0Var = obj2 instanceof s44.n0 ? (s44.n0) obj2 : null;
                if (n0Var != null) {
                    n0Var.f();
                }
                textStatusCardFeedUIC.K3(true);
            } else {
                c75.s0 s0VarD32 = textStatusCardFeedUIC.D3();
                Object obj3 = s0VarD32 != null ? s0VarD32.f20434h : null;
                n0Var = obj3 instanceof s44.n0 ? (s44.n0) obj3 : null;
                if (n0Var != null) {
                    n0Var.b();
                }
            }
        }
        kotlin.jvm.internal.o.b(textStatusCardFeedsActivity.f163543e, "SCENE_HISTORY_FEED");
    }
}
