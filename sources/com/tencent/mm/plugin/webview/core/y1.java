package com.tencent.mm.plugin.webview.core;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes6.dex */
public final class y1 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171991a;

    public y1(c3 c3Var) {
        this.f171991a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://feedback/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        c3 c3Var = this.f171991a;
        kotlin.jvm.internal.o.g(url, "url");
        Bundle bundle = new Bundle();
        bundle.putInt(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
        bundle.putInt("MMActivity.OverrideExitAnimation", R.anim.f34702dd);
        try {
            c3Var.e0().Qe(7, bundle, c3Var.V());
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(c3Var.o1(), "FeedbackJumpHandler, ex = " + e16.getMessage(), null);
            return true;
        }
    }
}
