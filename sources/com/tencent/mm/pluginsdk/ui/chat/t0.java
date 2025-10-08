package com.tencent.mm.pluginsdk.ui.chat;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes7.dex */
public class t0 implements k55.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180225a;

    public t0(ChatFooter chatFooter) {
        this.f180225a = chatFooter;
    }

    @Override // k55.j
    public boolean a(String str, Bundle bundle) {
        ChatFooter chatFooter = this.f180225a;
        try {
            return nq4.i.f313373a.h((View) chatFooter.f179719m.getRealEditText(), str, chatFooter.D2.c(), bundle, chatFooter.Q);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatFooter", e16, null, new Object[0]);
            return false;
        }
    }
}
