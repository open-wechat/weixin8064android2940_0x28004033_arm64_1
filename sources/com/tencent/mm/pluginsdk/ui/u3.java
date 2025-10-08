package com.tencent.mm.pluginsdk.ui;

import android.os.Bundle;
import android.os.Message;
import java.util.List;

/* loaded from: classes13.dex */
public class u3 implements gw0.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f181563a;

    public u3(VoiceInputLayout voiceInputLayout) {
        this.f181563a = voiceInputLayout;
    }

    @Override // gw0.b
    public void a(String[] strArr, List list) {
        for (String str : strArr) {
        }
        VoiceInputLayout voiceInputLayout = this.f181563a;
        y3 y3Var = voiceInputLayout.f179562d;
        if (y3Var != null) {
            y3Var.a(strArr, list);
        }
        voiceInputLayout.f179570o.removeMessages(0);
        voiceInputLayout.f179570o.sendEmptyMessageDelayed(0, voiceInputLayout.f179567i);
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void c(String str, boolean z16, boolean z17) {
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        VoiceInputLayout voiceInputLayout = this.f181563a;
        voiceInputLayout.f179570o.removeMessages(0);
        voiceInputLayout.f179570o.removeMessages(1);
        y3 y3Var = voiceInputLayout.f179562d;
        if (y3Var != null) {
            y3Var.e();
        }
        voiceInputLayout.h(false);
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        VoiceInputLayout voiceInputLayout = this.f181563a;
        voiceInputLayout.f179570o.removeMessages(0);
        voiceInputLayout.f179570o.removeMessages(1);
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("localCode", i16);
        bundle.putInt("errType", i17);
        bundle.putInt("errCode", i18);
        message.setData(bundle);
        message.what = 1;
        voiceInputLayout.f179571p.sendMessage(message);
    }

    @Override // gw0.b
    public void g() {
        VoiceInputLayout voiceInputLayout = this.f181563a;
        int i16 = voiceInputLayout.f179565g;
        com.tencent.mm.sdk.platformtools.e4 e4Var = voiceInputLayout.f179572q;
        if (e4Var != null) {
            e4Var.d();
        }
        voiceInputLayout.f179571p.sendEmptyMessage(0);
    }
}
