package com.tencent.mm.plugin.webview.ui.tools.media;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a */
    public rn0.g1 f175745a;

    public final boolean a(Activity activity, int i16, int i17, Intent intent) {
        gj4.m mVar;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (203 != i16) {
            return false;
        }
        if (this.f175745a == null) {
            m2.s("MicroMsg.MPVideoTransmit", "onActivityResult mpMsgInfo is null", null);
            return true;
        }
        if (i17 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
            String stringExtra2 = intent != null ? intent.getStringExtra("custom_send_text") : null;
            if (stringExtra != null) {
                rn0.g1 g1Var = this.f175745a;
                kotlin.jvm.internal.o.d(g1Var);
                m0 m0Var = new m0(this, activity);
                MpVideoDataParcelable mpVideoDataParcelable = new MpVideoDataParcelable();
                mpVideoDataParcelable.f175670d = stringExtra;
                mpVideoDataParcelable.f175672f = stringExtra2;
                mpVideoDataParcelable.f175674h = g1Var;
                com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, mpVideoDataParcelable, h0.class, m0Var);
            }
        } else {
            m2.s("MicroMsg.MPVideoTransmit", "share cancel", null);
            if ((activity instanceof WebViewUI) && (mVar = ((WebViewUI) activity).f173806x0) != null) {
                rn0.g1 g1Var2 = this.f175745a;
                kotlin.jvm.internal.o.d(g1Var2);
                mVar.C(g1Var2.f399816f, "canceled");
            }
        }
        return true;
    }
}
