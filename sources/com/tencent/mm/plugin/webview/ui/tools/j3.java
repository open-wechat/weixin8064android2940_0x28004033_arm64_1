package com.tencent.mm.plugin.webview.ui.tools;

import android.app.Dialog;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class j3 implements vm4.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k3 f174806a;

    public j3(k3 k3Var) {
        this.f174806a = k3Var;
    }

    @Override // vm4.j
    public void a(float f16) {
        k3 k3Var = this.f174806a;
        if (k3Var.c().f173806x0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e(k3Var.f175535b, "WalletKeyboard onShowKeyboard error, jsapi is null", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("state", "height");
        map.put("extData", "" + f16);
        k3Var.c().f173806x0.g0("wxpay:keyboard_event", map, null);
    }

    @Override // vm4.j
    public void b(int i16, String text) {
        kotlin.jvm.internal.o.g(text, "text");
        k3 k3Var = this.f174806a;
        if (k3Var.c().f173806x0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e(k3Var.f175535b, "WalletKeyboard onTextChange error, jsapi is null", null);
            return;
        }
        HashMap map = new HashMap();
        if (i16 == 66) {
            Dialog dialog = k3Var.f175540g;
            if (dialog != null) {
                dialog.show();
            } else {
                k3Var.f175540g = tw4.e1.P(k3Var.c(), "", k3Var.c().getString(R.string.ba7), false, false, null);
            }
            map.put("state", "enter");
        } else if (text.equals("#outtime")) {
            map.put("state", "outtime");
            Dialog dialog2 = k3Var.f175540g;
            if (dialog2 != null && dialog2.isShowing()) {
                Dialog dialog3 = k3Var.f175540g;
                kotlin.jvm.internal.o.d(dialog3);
                dialog3.dismiss();
            }
        } else {
            if (text.equals("#callpay")) {
                Dialog dialog4 = k3Var.f175540g;
                if (dialog4 == null || !dialog4.isShowing()) {
                    return;
                }
                Dialog dialog5 = k3Var.f175540g;
                kotlin.jvm.internal.o.d(dialog5);
                dialog5.dismiss();
                return;
            }
            map.put("state", "input");
        }
        map.put("extData", text);
        k3Var.c().f173806x0.g0("wxpay:keyboard_event", map, null);
    }
}
