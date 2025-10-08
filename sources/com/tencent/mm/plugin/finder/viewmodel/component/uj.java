package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Build;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class uj implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f128023d;

    public uj(fl flVar) {
        this.f128023d = flVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        fl flVar = this.f128023d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            AppCompatActivity activity = flVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(pg.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            pg.B3((pg) c1VarA, false, false, false, null, false, false, 63, null);
            return;
        }
        com.tencent.mm.ui.vd.f(flVar.getActivity().getTaskId(), null);
        if (!com.tencent.mm.ui.oj.t0() || Build.VERSION.SDK_INT < 26) {
            return;
        }
        AppCompatActivity activity2 = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((pg) d05.z.f207384a.a(activity2).a(pg.class)).f127392d = false;
        flVar.getActivity().finish();
        if (com.tencent.mm.ui.ui.b(flVar.getActivity())) {
            flVar.getIntent().removeFlags(4096);
        } else {
            flVar.getIntent().addFlags(4096);
        }
        ah0.v.T(0L, new tj(flVar));
    }
}
