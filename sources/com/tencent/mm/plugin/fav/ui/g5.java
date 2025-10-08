package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class g5 implements ds2.x {

    /* renamed from: a */
    public final /* synthetic */ w02.g f95301a;

    /* renamed from: b */
    public final /* synthetic */ i5 f95302b;

    public g5(i5 i5Var, w02.g gVar) {
        this.f95302b = i5Var;
        this.f95301a = gVar;
    }

    @Override // ds2.x
    public void a(boolean z16, String str, Bundle bundle) {
        i5 i5Var = this.f95302b;
        i5Var.f95513d.hideVKB();
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(i5Var.f95513d.getContext(), "", i5Var.f95513d.getString(R.string.cax), true, false, null);
            q5.i(i5Var.f95513d.getContext(), i5Var.f95513d.f94850g, str, bundle.getBoolean("is_group_to_do", false), this.f95301a.f388165a, new f5(this, r3VarP));
        }
    }
}
