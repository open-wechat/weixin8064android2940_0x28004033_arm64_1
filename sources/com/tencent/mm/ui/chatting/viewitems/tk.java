package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class tk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ uk f192722d;

    public tk(uk ukVar) {
        this.f192722d = ukVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        uk ukVar = this.f192722d;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = ukVar.f192812f;
        chattingItemDyeingTemplate.T0(ukVar.f192807a, ukVar.f192808b, ukVar.f192809c, true, chattingItemDyeingTemplate.G, false);
        ChattingItemDyeingTemplate.m0(ukVar.f192812f, ukVar.f192810d, ukVar.f192807a, ukVar.f192808b, ukVar.f192811e);
    }
}
