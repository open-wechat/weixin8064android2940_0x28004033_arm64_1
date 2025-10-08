package com.tencent.mm.ui.chatting.component;

import android.content.Intent;

/* renamed from: com.tencent.mm.ui.chatting.component.if, reason: invalid class name */
/* loaded from: classes7.dex */
public class Cif implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f187545a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jf f187546b;

    public Cif(jf jfVar, Intent intent) {
        this.f187546b = jfVar;
        this.f187545a = intent;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        Intent intent2 = this.f187545a;
        intent2.removeExtra("SendAppMessageWrapper_Scene");
        if (i16 == 228) {
            jf jfVar = this.f187546b;
            if (i17 != -1) {
                com.tencent.mm.pluginsdk.model.app.d5.c(jfVar.f186947d.g(), com.tencent.mm.pluginsdk.model.app.d5.a(intent2.getExtras(), 0), true, true);
                if (jfVar.f186947d.g().isFinishing()) {
                    return;
                }
                jfVar.f186947d.g().finish();
                return;
            }
            if (intent != null && intent.getBooleanExtra("Select_stay_in_wx", false)) {
                com.tencent.mm.pluginsdk.model.app.d5.d(false, 0);
            } else {
                if (jfVar.f186947d.g().isFinishing()) {
                    return;
                }
                jfVar.f186947d.g().finish();
            }
        }
    }
}
