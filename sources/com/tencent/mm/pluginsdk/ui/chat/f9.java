package com.tencent.mm.pluginsdk.ui.chat;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoiceInputStartEvent;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class f9 implements com.tencent.mm.pluginsdk.ui.y3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t9 f180012a;

    public f9(t9 t9Var) {
        this.f180012a = t9Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void a(String[] strArr, List list) {
        if (strArr == null || strArr.length <= 0 || strArr[0].length() <= 0) {
            return;
        }
        t9 t9Var = this.f180012a;
        if (t9Var.H) {
            t9Var.H = false;
            MMEditText mMEditText = t9Var.f180243m;
            if (mMEditText != null && mMEditText.getText() != null && t9Var.f180243m.getText().length() > 0) {
                if (t9Var.I.equalsIgnoreCase("\u3002") || t9Var.I.equalsIgnoreCase(".")) {
                    if (!t9Var.f180252u || t9Var.f180243m.getSelectionStart() >= t9Var.f180243m.getText().length()) {
                        t9Var.L.e(t9Var.f180243m, t9Var.I, true);
                        t9Var.L.c(t9Var.f180243m);
                    }
                    t9Var.I = "";
                }
                String string = t9Var.f180243m.getText().toString();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "addPunctuation msg = %s,msg.length() = %s", com.tencent.mm.sdk.platformtools.x8.G1(string), Integer.valueOf(string.length()));
            }
        }
        t9Var.L.e(t9Var.f180243m, strArr[0], true);
        if (t9Var.f180243m.getText().length() != 0) {
            t9Var.f180243m.setCursorVisible(true);
            t9Var.f180243m.requestFocus();
            com.tencent.mm.sdk.platformtools.x8.s0(t9Var.f180236d);
        }
        if (!t9Var.B && strArr[0].length() != 0) {
            t9Var.B = true;
            t9Var.E = System.currentTimeMillis();
            System.currentTimeMillis();
            long j16 = t9Var.E;
            long j17 = t9Var.D;
        }
        ((ArrayList) t9Var.K).addAll(list);
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void b() {
        t9 t9Var = this.f180012a;
        t9Var.f180241i.c(false);
        t9Var.f180243m.setHint((CharSequence) null);
        t9Var.f180240h.setVisibility((t9Var.T.size() < 2 || t9Var.f180243m.getText().length() > 0) ? 8 : 0);
        VoiceInputStartEvent voiceInputStartEvent = new VoiceInputStartEvent();
        voiceInputStartEvent.f52276g.f213638a = false;
        voiceInputStartEvent.e();
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        t9 t9Var = this.f180012a;
        t9Var.D = jCurrentTimeMillis;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectStart time %s", Long.valueOf(jCurrentTimeMillis));
        t9Var.k(false);
        t9Var.B = false;
        t9Var.C = true;
        t9Var.H = true;
        t9Var.E = 0L;
        t9Var.o();
        t9Var.f180248q.setVisibility(8);
        t9Var.C = false;
        com.tencent.mm.pluginsdk.ui.s3 s3Var = t9Var.L;
        s3Var.f180660i = 3;
        s3Var.c(t9Var.f180243m);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "pauseMusic", null);
        bv4.m mVarC = bv4.n0.c(nf1.f.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        mf1.h jVar = ((nf1.f) mVarC).f310834e;
        if (jVar == null) {
            jVar = new mf1.j();
            bv4.m mVarC2 = bv4.n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((nf1.f) mVarC2).f310834e = jVar;
            bv4.m mVarC3 = bv4.n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            ((nf1.f) mVarC3).f310836g[0] = "music";
        }
        jVar.c().setStreamMute(3, true);
        MMEditText mMEditText = t9Var.f180243m;
        if (mMEditText != null) {
            if (mMEditText.getText() != null && t9Var.f180243m.getText().length() > 0) {
                t9Var.f180243m.setCursorVisible(true);
            }
            t9Var.f180243m.requestFocus();
            com.tencent.mm.sdk.platformtools.x8.s0(t9Var.f180236d);
        }
        Context context = t9Var.f180250s;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().addFlags(128);
        }
        t9Var.f180239g.setVisibility(4);
        t9Var.f180237e.setVisibility(4);
        t9Var.f180238f.setVisibility(8);
        t9Var.f180243m.setHint(t9Var.getResources().getString(R.string.k9b));
        t9Var.f180241i.c(true);
        t9Var.f180240h.setVisibility(8);
        t9Var.l(1);
        VoiceInputStartEvent voiceInputStartEvent = new VoiceInputStartEvent();
        voiceInputStartEvent.f52276g.f213638a = true;
        voiceInputStartEvent.e();
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onStateReset time %s", Long.valueOf(System.currentTimeMillis()));
        t9 t9Var = this.f180012a;
        t9Var.L.d(t9Var.f180243m);
        t9Var.o();
        Context context = t9Var.f180250s;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        t9Var.g(3);
        t9Var.f180241i.c(false);
        t9Var.f180243m.setHint((CharSequence) null);
        VoiceInputStartEvent voiceInputStartEvent = new VoiceInputStartEvent();
        voiceInputStartEvent.f52276g.f213638a = false;
        voiceInputStartEvent.e();
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void e() throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectFinish  time %s", Long.valueOf(System.currentTimeMillis()));
        t9 t9Var = this.f180012a;
        t9.c(t9Var);
        t9Var.L.d(t9Var.f180243m);
        t9Var.o();
        Context context = t9Var.f180250s;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        voiceInputBehavior.fail = 1;
        t9Var.i(voiceInputBehavior);
        t9Var.g(1);
        t9Var.f180241i.c(false);
        t9Var.f180243m.setHint((CharSequence) null);
        VoiceInputStartEvent voiceInputStartEvent = new VoiceInputStartEvent();
        voiceInputStartEvent.f52276g.f213638a = false;
        voiceInputStartEvent.e();
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectCancel time " + System.currentTimeMillis(), null);
        t9 t9Var = this.f180012a;
        t9.c(t9Var);
        t9Var.L.d(t9Var.f180243m);
        t9Var.o();
        Context context = t9Var.f180250s;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        t9Var.g(2);
        t9Var.f180241i.c(false);
        t9Var.f180243m.setHint((CharSequence) null);
        t9Var.f180240h.setVisibility((t9Var.T.size() < 2 || t9Var.f180243m.getText().length() > 0) ? 8 : 0);
        VoiceInputStartEvent voiceInputStartEvent = new VoiceInputStartEvent();
        voiceInputStartEvent.f52276g.f213638a = false;
        voiceInputStartEvent.e();
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void g(int i16, int i17, int i18) throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectError localerrorType = %s errorType = %s errCode = %s time %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(System.currentTimeMillis()));
        t9 t9Var = this.f180012a;
        t9.c(t9Var);
        t9Var.L.d(t9Var.f180243m);
        t9Var.o();
        Context context = t9Var.f180250s;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        voiceInputBehavior.fail = i16;
        t9Var.i(voiceInputBehavior);
        t9Var.g(i16);
        if (i16 == 12) {
            t9.a(t9Var, R.string.k9c);
        } else {
            t9.a(t9Var, R.string.f46362to);
        }
        t9Var.f180241i.c(false);
        t9Var.f180243m.setHint((CharSequence) null);
        VoiceInputStartEvent voiceInputStartEvent = new VoiceInputStartEvent();
        voiceInputStartEvent.f52276g.f213638a = false;
        voiceInputStartEvent.e();
    }
}
