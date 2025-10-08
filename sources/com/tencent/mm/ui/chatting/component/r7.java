package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class r7 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f188040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f188041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f188042f;

    public r7(t7 t7Var, boolean z16, ChatFooter chatFooter, int i16) {
        this.f188040d = z16;
        this.f188041e = chatFooter;
        this.f188042f = i16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        boolean z16 = this.f188040d;
        ChatFooter chatFooter = this.f188041e;
        if (!z16) {
            chatFooter.I0(this.f188042f, true, 0, 0);
            return null;
        }
        Boolean bool = Boolean.FALSE;
        chatFooter.setKeyboardShow(bool);
        chatFooter.setIgnoreScroll(bool);
        chatFooter.X0();
        return null;
    }
}
