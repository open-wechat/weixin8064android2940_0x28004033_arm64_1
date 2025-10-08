package com.tencent.mm.ui.conversation.banner;

import android.view.View;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f194623d;

    public i0(k0 k0Var) {
        this.f194623d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/NetWarnBanner$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f194623d;
        k0.m(k0Var, k0Var.f194637x);
        k0Var.f194637x = 1;
        if (k0Var.E == null) {
            k0Var.getClass();
            NetWarnBanner$1 netWarnBanner$1 = new NetWarnBanner$1(k0Var, com.tencent.mm.app.b0.f50648d);
            k0Var.E = netWarnBanner$1;
            netWarnBanner$1.alive();
        }
        if (k0Var.D == null) {
            k0Var.getClass();
            e4 e4Var = new e4(new g0(k0Var), true);
            k0Var.D = e4Var;
            e4Var.c(1000L, 1000L);
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/NetWarnBanner$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
