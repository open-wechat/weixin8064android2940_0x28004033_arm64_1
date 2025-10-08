package com.tencent.mm.ui.conversation;

import android.content.Intent;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;

/* loaded from: classes7.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI f194889d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(OpenImKefuServiceConversationUI openImKefuServiceConversationUI) {
        super(0);
        this.f194889d = openImKefuServiceConversationUI;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f194889d.getIntent();
        if (intent != null) {
            return (OpenIMKefuStartConversationRequest) intent.getParcelableExtra("key_start_conversation_request");
        }
        return null;
    }
}
