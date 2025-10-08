package com.tencent.mm.pluginsdk.ui.chat;

import android.view.KeyEvent;

/* loaded from: classes3.dex */
public class s0 implements d55.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180206a;

    public s0(ChatFooter chatFooter) {
        this.f180206a = chatFooter;
    }

    @Override // d55.e
    public boolean a(d55.g gVar, int i16, KeyEvent keyEvent) {
        ChatFooter chatFooter = this.f180206a;
        if (i16 != 4 && (i16 != 0 || !chatFooter.I1)) {
            return false;
        }
        chatFooter.f179724n.performClick();
        return true;
    }
}
