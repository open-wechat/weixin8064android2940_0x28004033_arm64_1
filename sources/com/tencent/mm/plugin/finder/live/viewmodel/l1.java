package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import dz0.pa;
import pp2.qa;

/* loaded from: classes.dex */
public final class l1 extends UIComponent {

    /* renamed from: d */
    public com.tencent.mm.plugin.finder.assist.i9 f110752d;

    /* renamed from: e */
    public final kd2.g0 f110753e;

    /* renamed from: f */
    public b1 f110754f;

    /* renamed from: g */
    public int f110755g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        kd2.g0 g0Var = new kd2.g0((MMFragmentActivity) activity, 0, 0L, 6, null);
        this.f110753e = g0Var;
        this.f110755g = 8;
        int intExtra = getIntent().getIntExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", 0);
        long longExtra = getIntent().getLongExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", 0L);
        g0Var.f288469b = intExtra;
        g0Var.f288470c = longExtra;
    }

    public final void B3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", "handleConfirmPostLive", null);
        com.tencent.mm.plugin.finder.assist.i9 i9Var = this.f110752d;
        if (i9Var != null) {
            i9Var.b();
        }
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        kd2.g0 g0Var = this.f110753e;
        qa.te(qaVar, 4, g0Var.f288469b, g0Var.f288470c, null, 8, null);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new g1(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b0b;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        StringBuilder sb6 = new StringBuilder("onActivityResult,requestCode:");
        sb6.append(i16);
        sb6.append(",resultCode:");
        sb6.append(i17);
        sb6.append(",face verify result:");
        sb6.append(intent != null ? Integer.valueOf(intent.getIntExtra("FACE_VERIFY_RESULT", 0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", sb6.toString(), null);
        if (i16 == 10002) {
            if (i17 == 1) {
                B3();
                return;
            }
            b1 b1Var = this.f110754f;
            if (b1Var != null) {
                b1.Y2(b1Var, false, null, null, false, 0, 0L, 62, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        boolean z16;
        com.tencent.mm.plugin.finder.assist.i9 i9VarA = com.tencent.mm.plugin.finder.assist.f9.a(com.tencent.mm.plugin.finder.assist.i9.f96777f, getActivity(), getActivity().getResources().getString(R.string.f9y), 1000L, null, 8, null);
        this.f110752d = i9VarA;
        i9VarA.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", "prepare()", null);
        String strE = np2.c.e(getContext());
        boolean z17 = false;
        if (com.tencent.mm.sdk.platformtools.w4.s(getActivity())) {
            z16 = true;
        } else {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getActivity());
            r1Var.g(getActivity().getResources().getString(R.string.dls));
            r1Var.n(getActivity().getResources().getString(R.string.vi));
            r1Var.l(new f1(this));
            r1Var.o();
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVerifyUIC", "checkNetworkAvailable() network problem", null);
            z16 = false;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVerifyUIC", "prepare() checkNetworkAvailable failed", null);
            com.tencent.mm.plugin.finder.assist.i9 i9Var = this.f110752d;
            if (i9Var != null) {
                i9Var.b();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", "checkAccountValid()", null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", "checkAccountValid() need create finder contact.", null);
            Intent intent = new Intent();
            intent.putExtra("KEY_GO_TO_AFTER_CREATE_SUCCESS", 1);
            intent.putExtra("key_router_to_profile", false);
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22385, 7, Long.valueOf(System.currentTimeMillis()));
            pa paVar = (pa) bv4.n0.c(pa.class);
            AppCompatActivity context = getActivity();
            c1 c1Var = new c1(c0Var);
            d1 d1Var = new d1(this);
            e1 e1Var = new e1(c0Var, this);
            ((dz0.d2) paVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            FinderBottomCustomDialogHelper.INSTANCE.showCreateFinderUserDialogOnLiveWithCallback(context, 3, intent, 10002, c1Var, d1Var, e1Var);
        } else {
            z17 = true;
        }
        if (z17) {
            d05.e.launchUI$default(this, null, null, new k1(this, strE, null), 3, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVerifyUIC", "prepare() checkAccountValid failed", null);
        com.tencent.mm.plugin.finder.assist.i9 i9Var2 = this.f110752d;
        if (i9Var2 != null) {
            i9Var2.b();
        }
    }
}
