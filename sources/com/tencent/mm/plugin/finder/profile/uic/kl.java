package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import wq4.g81;

/* loaded from: classes2.dex */
public class kl extends d6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    public static /* synthetic */ void D3(kl klVar, g81 g81Var, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoLiteApp");
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        klVar.C3(g81Var, str);
    }

    public final int B3(int i16) {
        return Math.max((int) ((com.tencent.mm.ui.oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a).y - i16) * 0.3d), getContext().getResources().getDimensionPixelSize(R.dimen.db));
    }

    public final void C3(g81 liteApp, String str) {
        kotlin.jvm.internal.o.g(liteApp, "liteApp");
        Bundle bundle = new Bundle();
        String string = liteApp.getString(0);
        String string2 = liteApp.getString(1);
        if (string2 == null) {
            string2 = "";
        }
        String string3 = liteApp.getString(2);
        if (string3 == null) {
            string3 = "";
        }
        if (!(str == null || wk5.n0.K(str))) {
            if (wk5.n0.K(string3)) {
                string3 = "repostId=" + str;
            } else {
                string3 = string3 + "&repostId=" + str;
            }
        }
        String string4 = liteApp.getString(4);
        if (string4 == null) {
            string4 = "";
        }
        bundle.putString("appId", string);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, string2);
        bundle.putString("query", string3);
        bundle.putString("minVersion", string4);
        if (liteApp.getInteger(5) == 1) {
            bundle.putBoolean("forbidRightGesture", true);
            bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
            bundle.putInt("nextAnimIn", R.anim.e3);
            bundle.putInt("currentAnimOut", R.anim.e1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingProfileFragmentUIC", "gotoLiteApp appId: " + string + ", path: " + string2 + " query: " + string3, null);
        vj.k9 k9Var = (vj.k9) bv4.n0.c(vj.k9.class);
        if (string == null) {
            string = "";
        }
        ((pa0.m4) k9Var).Ka(string);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(getContext(), bundle, true, false, new jl(this));
    }
}
