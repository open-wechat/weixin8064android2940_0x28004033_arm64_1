package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.List;

/* loaded from: classes.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseLanguageUI f69825d;

    public t0(ChooseLanguageUI chooseLanguageUI) {
        this.f69825d = chooseLanguageUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vz0.y yVar = vz0.z.f387276a;
        List listQ0 = ph5.n0.Q0(vz0.z.f387278c.keySet());
        ChooseLanguageUI chooseLanguageUI = this.f69825d;
        String str = (String) listQ0.get(chooseLanguageUI.f69023g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChooseLanguageUI", "btnConfirm OnClickListener result:" + str, null);
        Intent intent = new Intent();
        intent.putExtra("INTENT_KEY_LANGUAGE_CODE", str);
        chooseLanguageUI.setResult(-1, intent);
        chooseLanguageUI.finish();
    }
}
