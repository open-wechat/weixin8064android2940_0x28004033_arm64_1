package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class q2 implements ds2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavFinderFilterUI f95667a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vz1.d2 f95668b;

    public q2(FavFinderFilterUI favFinderFilterUI, vz1.d2 d2Var) {
        this.f95667a = favFinderFilterUI;
        this.f95668b = d2Var;
    }

    @Override // ds2.x
    public final void a(boolean z16, String str, Bundle extInfo) {
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        FavFinderFilterUI favFinderFilterUI = this.f95667a;
        favFinderFilterUI.hideVKB();
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(favFinderFilterUI.getContext(), "", favFinderFilterUI.getString(R.string.cax), true, false, null);
            boolean z17 = extInfo.getBoolean("is_group_to_do");
            AppCompatActivity context = favFinderFilterUI.getContext();
            String str2 = favFinderFilterUI.f94807h;
            if (str2 != null) {
                q5.i(context, str2, str, z17, this.f95668b, new p2(r3VarP, favFinderFilterUI));
            } else {
                kotlin.jvm.internal.o.o("toUser");
                throw null;
            }
        }
    }
}
