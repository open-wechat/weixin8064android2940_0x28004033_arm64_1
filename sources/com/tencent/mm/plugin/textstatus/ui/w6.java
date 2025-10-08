package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;

/* loaded from: classes7.dex */
public final class w6 implements com.tencent.mm.plugin.textstatus.convert.dowhat.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164419a;

    public w6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164419a = textStatusDoWhatActivityV2;
    }

    @Override // com.tencent.mm.plugin.textstatus.convert.dowhat.u
    public void a(View v16, String iconId) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(iconId, "iconId");
        l5 l5Var = TextStatusDoWhatActivityV2.f163595w1;
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164419a;
        if (!textStatusDoWhatActivityV2.T6().w() || !kotlin.jvm.internal.o.b(iconId, "userdefine")) {
            if (textStatusDoWhatActivityV2.S6().isExpand) {
                return;
            }
            TextStatusDoWhatActivityV2.O6(this.f164419a, iconId, false, false, 6, null);
        } else {
            s44.d1 d1Var = textStatusDoWhatActivityV2.f163605o;
            if (d1Var != null) {
                d1Var.f218989p++;
            }
            TextStatusDoWhatActivityV2.L6(textStatusDoWhatActivityV2, iconId);
        }
    }
}
