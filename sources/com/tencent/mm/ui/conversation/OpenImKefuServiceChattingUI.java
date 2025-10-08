package com.tencent.mm.ui.conversation;

import android.os.Bundle;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/conversation/OpenImKefuServiceChattingUI;", "Lcom/tencent/mm/ui/chatting/ChattingUI;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class OpenImKefuServiceChattingUI extends ChattingUI {

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f194470q = oh5.h.a(new h9(this));

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f194471r = oh5.h.a(new g9(this));

    @Override // com.tencent.mm.ui.chatting.ChattingUI
    public ChattingUIFragment T6() {
        return new OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment(true);
    }

    @Override // com.tencent.mm.ui.chatting.ChattingUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        wq4.k4 k4Var;
        super.onCreate(bundle);
        oh5.g gVar = this.f194470q;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = (OpenIMKefuStartConversationRequest) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.d(openIMKefuStartConversationRequest);
        Integer numValueOf = Integer.valueOf(openIMKefuStartConversationRequest.f68087f);
        oh5.g gVar2 = this.f194471r;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceChattingUI", "enterKefuChattingUI getContactScene: %s, isConfirmPageShown: %s", numValueOf, Boolean.valueOf(((Boolean) ((oh5.n) gVar2).getValue()).booleanValue()));
        int i16 = ((Boolean) ((oh5.n) gVar2).getValue()).booleanValue() ? 24 : 23;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest2 = (OpenIMKefuStartConversationRequest) ((oh5.n) gVar).getValue();
        String str = (openIMKefuStartConversationRequest2 == null || (k4Var = openIMKefuStartConversationRequest2.f68090i) == null) ? null : k4Var.f402871h;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest3 = (OpenIMKefuStartConversationRequest) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.d(openIMKefuStartConversationRequest3);
        sx0.f.a(str, i16, openIMKefuStartConversationRequest3.f68087f);
    }
}
