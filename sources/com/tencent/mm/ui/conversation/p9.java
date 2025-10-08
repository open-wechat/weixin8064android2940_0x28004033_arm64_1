package com.tencent.mm.ui.conversation;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class p9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment f195089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment) {
        super(0);
        this.f195089d = openImKefuChattingUIFragment;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest;
        OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment = this.f195089d;
        Intent intent2 = openImKefuChattingUIFragment.getIntent();
        if (intent2 != null && (openIMKefuStartConversationRequest = (OpenIMKefuStartConversationRequest) intent2.getParcelableExtra("key_start_conversation_request")) != null) {
            return openIMKefuStartConversationRequest;
        }
        FragmentActivity fragmentActivityThisActivity = openImKefuChattingUIFragment.thisActivity();
        if (fragmentActivityThisActivity == null || (intent = fragmentActivityThisActivity.getIntent()) == null) {
            return null;
        }
        return (OpenIMKefuStartConversationRequest) intent.getParcelableExtra("key_start_conversation_request");
    }
}
