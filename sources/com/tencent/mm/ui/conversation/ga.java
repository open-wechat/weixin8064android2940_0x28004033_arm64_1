package com.tencent.mm.ui.conversation;

import android.content.Intent;

/* loaded from: classes7.dex */
public final class ga extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI f194818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(OpenImKefuServiceConversationUI openImKefuServiceConversationUI) {
        super(0);
        this.f194818d = openImKefuServiceConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f194818d.getIntent();
        return Integer.valueOf(intent != null ? intent.getIntExtra("open_im_kefu_conversation_list_ui_from_scene", -1) : -1);
    }
}
