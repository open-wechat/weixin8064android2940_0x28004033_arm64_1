package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public final class v8 implements dr.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f175376a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b9 f175377b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175378c;

    public v8(MMFragmentActivity mMFragmentActivity, b9 b9Var, gj4.y2 y2Var) {
        this.f175376a = mMFragmentActivity;
        this.f175377b = b9Var;
        this.f175378c = y2Var;
    }

    @Override // dr.f0
    public void onActivityResult(int i16, int i17, Intent intent) {
        ((cr.b0) ((dr.g0) bv4.n0.c(dr.g0.class))).getClass();
        br4.b bVar = br4.b.f17524a;
        gj4.y2 y2Var = this.f175378c;
        b9 b9Var = this.f175377b;
        if (i17 != -1) {
            b9Var.f174895a.j5(y2Var, "cancel", ph5.b1.d(new oh5.l("err_msg", "cancel")));
            return;
        }
        String stringExtra = intent != null ? intent.getStringExtra("setpwd_ticket") : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "get reset pwd ticket %s", stringExtra);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            b9Var.f174895a.j5(y2Var, "cancel", ph5.b1.d(new oh5.l("err_msg", "cancel")));
            return;
        }
        Intent intent2 = new Intent();
        intent2.addFlags(603979776);
        intent2.putExtra("setpwd_ticket", stringExtra);
        oq4.l.x(this.f175376a, ".plugin.account.ui.RegByMobileSetPwdUI", intent2, 1, new u8(b9Var, y2Var));
    }

    @Override // dr.f0
    public void onCancel() {
        this.f175377b.f174895a.j5(this.f175378c, "cancel", ph5.b1.d(new oh5.l("err_msg", "cancel")));
    }
}
