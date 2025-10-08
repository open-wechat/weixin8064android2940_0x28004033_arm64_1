package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExtTranslateVoiceEvent;

/* loaded from: classes7.dex */
public class x6 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ z6 f175417d;

    public x6(z6 z6Var) {
        this.f175417d = z6Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ExtTranslateVoiceEvent extTranslateVoiceEvent = new ExtTranslateVoiceEvent();
        extTranslateVoiceEvent.f51561g.f214561c = 3;
        extTranslateVoiceEvent.e();
        z6 z6Var = this.f175417d;
        z6Var.f175518h.j5(z6Var.f175515e, "translateVoice:fail", null);
    }
}
