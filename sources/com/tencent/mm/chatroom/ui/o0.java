package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o0 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61426a;

    public o0(ChatroomInfoUI chatroomInfoUI) {
        this.f61426a = chatroomInfoUI;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        tl.a aVarB = tl.a.b(str);
        ChatroomInfoUI chatroomInfoUI = this.f61426a;
        if (aVarB != null) {
            aVarB.c(chatroomInfoUI, null, null);
            return;
        }
        if (i17 == -66) {
            tw4.e1.r(chatroomInfoUI, chatroomInfoUI.getString(R.string.bo_), chatroomInfoUI.getString(R.string.f46545yv));
        } else {
            String string = chatroomInfoUI.getString(R.string.boa);
            if (str == null) {
                str = string;
            }
            tw4.e1.r(chatroomInfoUI, str, chatroomInfoUI.getString(R.string.f46545yv));
        }
        chatroomInfoUI.i1();
        chatroomInfoUI.c1();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionCallbackFunc", "[delChatroomMember] onResult errType:%s errCode:%s", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
