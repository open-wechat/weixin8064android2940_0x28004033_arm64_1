package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import wq4.m92;

/* loaded from: classes.dex */
public final class ef implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ FinderNewManagementUI f104216a;

    /* renamed from: b */
    public final /* synthetic */ MMSwitchBtn f104217b;

    public ef(FinderNewManagementUI finderNewManagementUI, MMSwitchBtn mMSwitchBtn) {
        this.f104216a = finderNewManagementUI;
        this.f104217b = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        FinderNewManagementUI context = this.f104216a;
        MMSwitchBtn mMSwitchBtn = this.f104217b;
        if (!z16) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            df dfVar = new df(mMSwitchBtn);
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, true);
            i1Var.q(context.getResources().getString(R.string.nrv), 17, 0);
            i1Var.f198461i = new b32.n(1, context);
            i1Var.f198469q = new b32.o(1, dfVar, context);
            i1Var.f198453d = new b32.p(dfVar);
            i1Var.f198483x = new b32.q(1, context, 0L);
            i1Var.u();
            return;
        }
        mMSwitchBtn.setCheck(true);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        AppCompatActivity context2 = context.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_CONTINUE_WATCH_INT_SYNC, 1);
        k32.e eVar = k32.e.f285996e;
        b32.m mVar = new b32.m(context2);
        eVar.getClass();
        m92 m92Var = new m92();
        m92Var.set(0, 1);
        k32.u0.r(eVar, m92Var, mVar, false, false, null, null, 60, null);
    }
}
