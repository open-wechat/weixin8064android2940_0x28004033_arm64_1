package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class jg0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ mg0 f107082d;

    public jg0(mg0 mg0Var) {
        this.f107082d = mg0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent;
        int itemId = menuItem.getItemId();
        mg0 mg0Var = this.f107082d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            mg0Var.s1();
            return;
        }
        ((zd2.v0) mg0Var.P0(zd2.v0.class)).T4 = true;
        Context context = mg0Var.f3734d.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        kotlin.jvm.internal.o.d(activity);
        com.tencent.mm.ui.vd.f(activity.getTaskId(), null);
        if (com.tencent.mm.ui.oj.t0()) {
            Context context2 = mg0Var.f3734d.getContext();
            com.tencent.mm.ui.ui.f(context2 instanceof Activity ? (Activity) context2 : null, true);
            Context context3 = mg0Var.f3734d.getContext();
            Activity activity2 = context3 instanceof Activity ? (Activity) context3 : null;
            if (activity2 == null || (intent = activity2.getIntent()) == null) {
                return;
            }
            intent.putExtra("KEY_PARAMS_FROM_SPLIT_SCREEN", true);
        }
    }
}
