package com.tencent.mm.plugin.finder.account.component;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import f60.x;
import org.json.JSONException;
import ph5.b1;
import wk5.n0;

/* loaded from: classes.dex */
public final class r implements rc {

    /* renamed from: a, reason: collision with root package name */
    public static final r f96018a = new r();

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) throws JSONException {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        m2.j("MicroMsg.NewLife.FinderAccountSwitchUICForNewLife", "enterFinderCreateContactUIForResult, resultCode:" + i16 + " curFinderUserName:" + strE, null);
        if (strE == null || n0.K(strE)) {
            return;
        }
        ((fc3.n0) ((x) bv4.n0.c(x.class))).ya("create_new_profile_succ", null, b1.d(new oh5.l("profile_finderusername", strE)), false);
    }
}
