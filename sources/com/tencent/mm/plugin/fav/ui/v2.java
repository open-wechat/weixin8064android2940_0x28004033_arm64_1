package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public final class v2 implements ds2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f95811a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vz1.d2 f95812b;

    public v2(w2 w2Var, vz1.d2 d2Var) {
        this.f95811a = w2Var;
        this.f95812b = d2Var;
    }

    @Override // ds2.x
    public final void a(boolean z16, String str, Bundle extInfo) {
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        if (z16) {
            w2 w2Var = this.f95811a;
            MMActivity mMActivity = w2Var.f95832e;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(mMActivity, "", is4.a.r(mMActivity, R.string.cax), true, false, null);
            q5.i(w2Var.f95832e, w2Var.f95834g, str, extInfo.getBoolean("is_group_to_do"), this.f95812b, new u2(r3VarP, w2Var));
        }
    }
}
