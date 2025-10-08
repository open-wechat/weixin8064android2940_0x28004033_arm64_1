package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class e7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f197105d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k7 f197106e;

    public e7(k7 k7Var, Activity activity) {
        this.f197106e = k7Var;
        this.f197105d = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        k7 k7Var = this.f197106e;
        if (k7Var.f197213f == null) {
            com.tencent.mm.sdk.platformtools.m2.s(k7Var.f197208a, "on post expand search menu, but item is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(k7Var.f197208a, "try to expand action view, searchViewExpand %B", Boolean.valueOf(k7Var.f197210c));
        if (k7Var.f197209b) {
            h7 h7Var = k7Var.f197224q;
            if (h7Var != null) {
                h7Var.expandActionView();
            }
        } else {
            h7 h7Var2 = k7Var.f197224q;
            if (h7Var2 != null) {
                h7Var2.expandActionView();
            }
        }
        View actionView = k7Var.f197213f.getActionView();
        if (actionView == null || !k7Var.f197210c) {
            return;
        }
        actionView.findViewById(R.id.d98).requestFocus();
        if (k7Var.i()) {
            k7Var.f197214g.postDelayed(new d7(this, actionView), 128L);
        }
    }
}
