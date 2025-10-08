package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class qk implements mw0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192192a;

    public qk(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f192192a = chattingItemDyeingTemplate;
    }

    @Override // mw0.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "switchSubscribeStatus onError", null);
        nx4.c cVar = this.f192192a.f190419s;
        if (cVar != null) {
            cVar.G();
        }
    }

    @Override // mw0.g
    public void b(String str, mw0.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "switchSubscribeStatus onFinish isSubscribed: %b, switchOpen: %b", Boolean.valueOf(hVar.f307367a), Boolean.valueOf(hVar.f307368b));
    }
}
