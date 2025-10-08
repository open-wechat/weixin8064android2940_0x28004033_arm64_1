package com.tencent.mm.ui.conversation;

import android.content.Intent;

/* loaded from: classes7.dex */
public final class fa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI f194797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(OpenImKefuServiceConversationUI openImKefuServiceConversationUI) {
        super(0);
        this.f194797d = openImKefuServiceConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f194797d.getIntent();
        return Boolean.valueOf(intent != null ? intent.getBooleanExtra("key_back_to_launcher_ui_when_finish", false) : false);
    }
}
