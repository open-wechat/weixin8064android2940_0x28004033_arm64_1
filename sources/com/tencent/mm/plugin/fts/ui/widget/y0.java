package com.tencent.mm.plugin.fts.ui.widget;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.List;

/* loaded from: classes15.dex */
public class y0 implements gw0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f129994a;

    public y0(VoiceInputLayout voiceInputLayout) {
        this.f129994a = voiceInputLayout;
    }

    @Override // gw0.b
    public void a(String[] strArr, List list) {
        VoiceInputLayout voiceInputLayout = this.f129994a;
        g0 g0Var = (g0) voiceInputLayout.f129885d;
        g0Var.getClass();
        if (strArr != null && strArr.length > 0 && strArr[0].length() > 0) {
            g0Var.f129931a = strArr[0];
            g0Var.b();
        }
        if (list != null && !list.isEmpty() && list.iterator().hasNext()) {
            g0Var.f129932b = (String) list.iterator().next();
        }
        voiceInputLayout.f129892n.removeMessages(0);
        voiceInputLayout.f129892n.sendEmptyMessageDelayed(0, voiceInputLayout.f129889h);
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        VoiceInputLayout voiceInputLayout = this.f129994a;
        voiceInputLayout.f129892n.removeMessages(0);
        voiceInputLayout.f129892n.removeMessages(1);
        g0 g0Var = (g0) voiceInputLayout.f129885d;
        g0Var.c();
        j0 j0Var = g0Var.f129933c;
        j0Var.f129941c = false;
        g0Var.b();
        j0Var.f129944f.setVisibility(8);
        j0Var.f129940b.a(g0Var.f129932b, g0Var.f129931a);
        g0Var.f129931a = "";
        g0Var.f129932b = "";
        voiceInputLayout.k(false);
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        VoiceInputLayout voiceInputLayout = this.f129994a;
        voiceInputLayout.f129892n.removeMessages(0);
        voiceInputLayout.f129892n.removeMessages(1);
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("localCode", i16);
        bundle.putInt("errType", i17);
        bundle.putInt("errCode", i18);
        message.setData(bundle);
        message.what = 1;
        voiceInputLayout.f129893o.sendMessage(message);
    }

    @Override // gw0.b
    public void g() {
        VoiceInputLayout voiceInputLayout = this.f129994a;
        int i16 = voiceInputLayout.f129887f;
        e4 e4Var = voiceInputLayout.f129894p;
        if (e4Var != null) {
            e4Var.d();
        }
        voiceInputLayout.f129893o.sendEmptyMessage(0);
    }
}
