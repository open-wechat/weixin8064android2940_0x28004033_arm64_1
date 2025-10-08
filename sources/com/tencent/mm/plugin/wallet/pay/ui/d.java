package com.tencent.mm.plugin.wallet.pay.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Looper;
import com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent;
import com.tencent.mm.wallet_core.ui.b2;
import dl.af;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public Dialog f168737a = null;

    /* renamed from: b, reason: collision with root package name */
    public Context f168738b;

    /* renamed from: c, reason: collision with root package name */
    public c f168739c;

    public d(Context context, c cVar) {
        this.f168738b = context;
        this.f168739c = cVar;
    }

    public void a() {
        Dialog dialog = this.f168737a;
        if (dialog != null) {
            dialog.dismiss();
            this.f168737a = null;
        }
    }

    public void b(boolean z16, int i16, String str) {
        Dialog dialog;
        GenFingerPrintRsaKeyEvent genFingerPrintRsaKeyEvent = new GenFingerPrintRsaKeyEvent();
        genFingerPrintRsaKeyEvent.f51720h = null;
        af afVar = genFingerPrintRsaKeyEvent.f51719g;
        afVar.f212311a = z16;
        if (z16 && ((dialog = this.f168737a) == null || !dialog.isShowing())) {
            Dialog dialog2 = this.f168737a;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            this.f168737a = b2.h(this.f168738b, false, new b(this));
        }
        afVar.f212312b = i16;
        afVar.f212313c = str;
        genFingerPrintRsaKeyEvent.f181874d = new a(this, genFingerPrintRsaKeyEvent);
        genFingerPrintRsaKeyEvent.b(Looper.getMainLooper());
    }
}
