package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b2 implements ds2.x {

    /* renamed from: a */
    public final /* synthetic */ w02.g f94944a;

    /* renamed from: b */
    public final /* synthetic */ d2 f94945b;

    public b2(d2 d2Var, w02.g gVar) {
        this.f94945b = d2Var;
        this.f94944a = gVar;
    }

    @Override // ds2.x
    public void a(boolean z16, String str, Bundle bundle) {
        d2 d2Var = this.f94945b;
        d2Var.f94990d.hideVKB();
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(d2Var.f94990d.getContext(), "", d2Var.f94990d.getString(R.string.cax), true, false, null);
            q5.i(d2Var.f94990d.getContext(), d2Var.f94990d.f94786g, str, bundle.getBoolean("is_group_to_do", false), this.f94944a.f388165a, new a2(this, r3VarP));
        }
    }
}
