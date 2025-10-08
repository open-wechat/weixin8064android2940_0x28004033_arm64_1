package com.tencent.mm.plugin.ipcall.ui;

import android.os.Message;

/* loaded from: classes10.dex */
public class t1 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ IPCallDynamicTextView f134535a;

    public t1(IPCallDynamicTextView iPCallDynamicTextView) {
        this.f134535a = iPCallDynamicTextView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        IPCallDynamicTextView iPCallDynamicTextView = this.f134535a;
        double d16 = iPCallDynamicTextView.f134139d;
        if ((d16 <= 0.0d || iPCallDynamicTextView.f134141f >= iPCallDynamicTextView.f134142g) && (d16 >= 0.0d || iPCallDynamicTextView.f134141f <= iPCallDynamicTextView.f134142g)) {
            iPCallDynamicTextView.getClass();
            IPCallDynamicTextView.a(iPCallDynamicTextView, iPCallDynamicTextView.f134142g);
            return;
        }
        iPCallDynamicTextView.getClass();
        IPCallDynamicTextView.a(iPCallDynamicTextView, iPCallDynamicTextView.f134141f);
        iPCallDynamicTextView.f134141f += iPCallDynamicTextView.f134139d;
        iPCallDynamicTextView.f134148p.sendEmptyMessageDelayed(1, iPCallDynamicTextView.f134144i);
    }
}
