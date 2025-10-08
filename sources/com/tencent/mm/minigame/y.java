package com.tencent.mm.minigame;

import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f65094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var) {
        super(0);
        this.f65094d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        l31.t tVar;
        k6 k6Var = b0.f64983b;
        if (k6Var == null || k6Var.q0() || k6Var.R) {
            m2.s("WVA.WVAActivityDelegate", "getRenderer but runtime is finishing", null);
            tVar = null;
        } else {
            h7 h7VarG2 = k6Var.g2();
            kotlin.jvm.internal.o.e(h7VarG2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.game.page.WAGamePageView");
            tVar = (l31.t) ((l31.o) h7VarG2).Y0();
        }
        kotlin.jvm.internal.o.d(tVar);
        tVar.f279277u = this.f65094d;
        if (!Looper.getMainLooper().isCurrentThread()) {
            throw new IllegalStateException("AppBrandVASHandle: Thread Checking not in UIThread");
        }
        VASActivity.Companion.getClass();
        if (!VASActivity.vasController.e()) {
            VASActivity.vasController = new d();
        }
        if (tVar.f279279w.getChildCount() == 0) {
            m2.j("WVA.WVAActivityDelegate", "initVASContainerIfNeeded() called real create container inflate activity_common_vas_for_launcher", null);
            View viewInflate = LayoutInflater.from(a3.f181960a).inflate(R.layout.bu, (ViewGroup) null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/minigame/WVAActivityDelegate$initVASContainerIfNeeded$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/minigame/WVAActivityDelegate$initVASContainerIfNeeded$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tVar.f279279w.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        return oh5.f0.f319900a;
    }
}
