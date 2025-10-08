package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public class h3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f172187e;

    public h3(w3 w3Var, String str) {
        this.f172187e = w3Var;
        this.f172186d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("result");
        int i16 = bundle.getInt("code_type");
        int i17 = bundle.getInt("code_version");
        w3 w3Var = this.f172187e;
        w3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewLongClickHelper", "onGetQRCodeResult", null);
        if (w3Var.f172637j == null) {
            return;
        }
        w3Var.f172628a = string;
        w3Var.f172630c = i16;
        w3Var.f172631d = i17;
        w3Var.f172629b = w6.O(this.f172186d, 0, -1);
        com.tencent.mm.sdk.platformtools.x3.h(new l3(w3Var));
        if (x8.K0(w3Var.f172628a)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuggageWebViewLongClickHelper", "processGetWXACodeNickName mResultOfImageUrl nil", null);
            return;
        }
        w80.c2 c2Var = (w80.c2) bv4.n0.c(w80.c2.class);
        int i18 = w3Var.f172630c;
        String str = w3Var.f172628a;
        ((v80.z1) c2Var).getClass();
        if (com.tencent.mm.plugin.scanner.y0.e(i18, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewLongClickHelper", "processGetWXACodeNickName", null);
            Bundle bundle2 = new Bundle();
            bundle2.putString("wxa_result", w3Var.f172628a);
            bundle2.putInt("wxa_code_type", w3Var.f172630c);
            bundle2.putInt("wxa_code_version", w3Var.f172631d);
            bundle2.putInt("type", 4);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle2, LuggageWebViewLongClickHelper$QBarLogicTask.class, new k3(w3Var));
        }
    }
}
