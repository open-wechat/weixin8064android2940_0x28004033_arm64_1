package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes8.dex */
public final class v8 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f85055d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f85056e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f85057f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f85058g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f85057f = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f85058g = new u8(this);
    }

    public final void B3() {
        if (getActivity().isDestroyed() || getActivity().isFinishing()) {
            return;
        }
        this.f85055d = true;
        this.f85057f.postDelayed(this.f85058g, 433L);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        AppBrandRuntime activeRuntime;
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var;
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var;
        com.tencent.mm.plugin.appbrand.task.c1 c1Var = com.tencent.mm.plugin.appbrand.task.c1.f83801a;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.ui.AppBrandUI");
        c1Var.a((AppBrandUI) activity, "onBackPressed(mEatBackPressed:" + this.f85056e + ')');
        if (this.f85056e) {
            return true;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.ui.AppBrandUI");
        com.tencent.mm.plugin.appbrand.xb xbVarH7 = ((AppBrandUI) activity2).h7();
        AppBrandRuntime activeRuntime2 = xbVarH7.getActiveRuntime();
        com.tencent.mm.plugin.appbrand.k6 k6Var = activeRuntime2 instanceof com.tencent.mm.plugin.appbrand.k6 ? (com.tencent.mm.plugin.appbrand.k6) activeRuntime2 : null;
        if (k6Var != null) {
            if (!k6Var.t0()) {
                k6Var = null;
            }
            if (k6Var != null && (j0Var = k6Var.f79175w2) != null && (f0Var = j0Var.f85928d) != null) {
                f0Var.m(11);
            }
        }
        ge.l lVar = xbVarH7 instanceof ge.l ? (ge.l) xbVarH7 : null;
        if (lVar == null) {
            return false;
        }
        if (!lVar.T() && (activeRuntime = lVar.getActiveRuntime()) != null) {
            try {
                activeRuntime.A0();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeContainer", "onBackPressed e = %s", e16);
                com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.appbrand.x4(lVar, e16));
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        B3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f85057f.removeCallbacksAndMessages(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onEnterAnimationComplete() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f85057f;
        Runnable runnable = this.f85058g;
        q3Var.removeCallbacks(runnable);
        ((u8) runnable).run();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        B3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        if (this.f85055d) {
            return;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f85057f;
        Runnable runnable = this.f85058g;
        q3Var.removeCallbacks(runnable);
        ((u8) runnable).run();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        this.f85057f.removeCallbacks(this.f85058g);
        this.f85056e = true;
        this.f85055d = false;
    }
}
