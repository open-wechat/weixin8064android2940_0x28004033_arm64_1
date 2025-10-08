package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class w9 implements mx0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f195275a;

    public w9(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f195275a = openImKefuServiceConversationFmUI;
    }

    @Override // mx0.x
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "closeOpenImKfConversation success", null);
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f195275a;
        Activity context = openImKefuServiceConversationFmUI.getContext();
        Activity context2 = openImKefuServiceConversationFmUI.getContext();
        tw4.u7.i(context, context2 != null ? context2.getString(R.string.hep) : null, R.raw.icons_filled_done);
    }

    @Override // mx0.x
    public void b(int i16, int i17, int i18, String str, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuServiceConversationUI", "closeOpenImKfConversation failed errType: " + i17 + ", errCode: " + i18 + ", errMsg: " + str, null);
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f195275a;
        Activity context = openImKefuServiceConversationFmUI.getContext();
        Activity context2 = openImKefuServiceConversationFmUI.getContext();
        tw4.u7.i(context, context2 != null ? context2.getString(R.string.hen) : null, R.raw.ic_filled_loading_fail);
    }
}
