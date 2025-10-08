package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class c2 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooterCustom f186873a;

    public c2(ChatFooterCustom chatFooterCustom) {
        this.f186873a = chatFooterCustom;
    }

    @Override // tw4.c1
    public void l(int i16) {
        ChatFooterCustom chatFooterCustom = this.f186873a;
        if (i16 == 0) {
            int i17 = ChatFooterCustom.F;
            chatFooterCustom.n();
        } else {
            if (i16 != 1) {
                return;
            }
            int i18 = ChatFooterCustom.F;
            chatFooterCustom.m();
        }
    }
}
