package com.tencent.mm.plugin.label.ui.searchContact;

import android.os.Message;
import com.tencent.mm.autogen.events.UpdateFtsSearchDataEvent;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes.dex */
public final class o extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134888a;

    public o(ContactManagerUI contactManagerUI) {
        this.f134888a = contactManagerUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what == 5001) {
            ContactManagerUI contactManagerUI = this.f134888a;
            int i16 = ContactManagerUI.A;
            synchronized (contactManagerUI) {
                UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
                updateSearchIndexAtOnceEvent.f52264g.f212357a = 0L;
                updateSearchIndexAtOnceEvent.e();
                new UpdateFtsSearchDataEvent().e();
                if (contactManagerUI.f134839s) {
                    q3 q3Var = contactManagerUI.f134840t;
                    if (q3Var != null) {
                        q3Var.postDelayed(new u(contactManagerUI), 500L);
                    }
                } else {
                    q3 q3Var2 = contactManagerUI.f134840t;
                    if (q3Var2 != null) {
                        q3Var2.postDelayed(new v(contactManagerUI), 100L);
                    }
                }
            }
        }
    }
}
