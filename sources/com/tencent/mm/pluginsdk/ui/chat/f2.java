package com.tencent.mm.pluginsdk.ui.chat;

import android.os.Message;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f2 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179996a;

    public f2(ChatFooter chatFooter) {
        this.f179996a = chatFooter;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        ChatFooter chatFooter = this.f179996a;
        chatFooter.f179734p.setBackgroundResource(R.drawable.ahj);
        chatFooter.f179734p.setEnabled(true);
        if (chatFooter.f179774v3) {
            ChatFooter.o(chatFooter);
            tw4.u7.i(chatFooter.getContext(), chatFooter.getContext().getResources().getString(R.string.azu), R.raw.voice_to_short);
        } else {
            tw4.d5 d5Var = chatFooter.f179778w1;
            if (d5Var != null) {
                d5Var.dismiss();
            }
        }
    }
}
