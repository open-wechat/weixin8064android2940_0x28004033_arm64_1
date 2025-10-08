package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.CareModeTxt2VoiceUsageStruct;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.rz5;
import wq4.sz5;

@ym.c(exportInterface = hx4.w1.class)
/* loaded from: classes13.dex */
public final class ji extends a implements hx4.w1 {

    /* renamed from: e */
    public long f187615e;

    /* renamed from: f */
    public long f187616f;

    /* renamed from: i */
    public hx4.v1 f187619i;

    /* renamed from: m */
    public com.tencent.mm.sdk.platformtools.e4 f187620m;

    /* renamed from: n */
    public boolean f187621n;

    /* renamed from: p */
    public Boolean f187623p;

    /* renamed from: g */
    public final ew0.l f187617g = new ew0.l(false, 1, null);

    /* renamed from: h */
    public final fw0.h f187618h = new fw0.h(false, 1, null);

    /* renamed from: o */
    public sz5 f187622o = new sz5();

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "onChattingExitAnimStart!!", null);
        nx4.c mChattingContext = this.f186947d;
        kotlin.jvm.internal.o.f(mChattingContext, "mChattingContext");
        s0(mChattingContext, false);
        com.tencent.mm.ui.tools.i0.a();
    }

    public final void i0(int i16) {
        sz5 sz5Var = this.f187622o;
        if (sz5Var == null || sz5Var.f410337d == 0 || sz5Var.f410340g) {
            return;
        }
        CareModeTxt2VoiceUsageStruct careModeTxt2VoiceUsageStruct = new CareModeTxt2VoiceUsageStruct();
        sz5 sz5Var2 = this.f187622o;
        careModeTxt2VoiceUsageStruct.f52862d = sz5Var2.f410338e;
        careModeTxt2VoiceUsageStruct.f52863e = sz5Var2.f410339f;
        if (sz5Var2.f410341h) {
            careModeTxt2VoiceUsageStruct.f52866h = 2L;
        } else {
            careModeTxt2VoiceUsageStruct.f52866h = 1L;
        }
        careModeTxt2VoiceUsageStruct.f52867i = sz5Var2.f410337d;
        careModeTxt2VoiceUsageStruct.f52868j = i16;
        careModeTxt2VoiceUsageStruct.k();
        this.f187622o.f410340g = true;
        this.f187622o = new sz5();
    }

    public final void j0(nx4.c ui6) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        nf1.e eVar = nf1.f.f310832h;
        boolean zJ = eVar.j();
        boolean zI = eVar.i();
        if (zJ || !zI) {
            if (m0()) {
                com.tencent.mm.sdk.platformtools.x3.h(new uh(ui6));
            }
        } else {
            if (this.f187621n) {
                return;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new th(ui6));
            this.f187621n = true;
        }
    }

    public final void k0(nx4.c ui6) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        if (((AudioManager) systemService).getStreamVolume(3) == 0) {
            com.tencent.mm.sdk.platformtools.x3.h(new vh(ui6));
        }
    }

    public final void l0(nx4.c ui6, ArrayList inputText, long j16) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(inputText, "inputText");
        Activity activityG = ui6.g();
        zh zhVar = new zh(this, ui6, j16, inputText);
        synchronized (com.tencent.mm.ui.tools.i0.class) {
            if (com.tencent.mm.ui.tools.i0.f197156a == null) {
                com.tencent.mm.ui.tools.i0.f197156a = new TextToSpeech(activityG.getApplicationContext(), zhVar);
            }
            AudioManager audioManager = (AudioManager) activityG.getSystemService("audio");
            com.tencent.mm.ui.tools.i0.f197157b = audioManager;
            audioManager.setMode(0);
        }
    }

    public final boolean m0() {
        return nt0.n8.b().q().n(26, false);
    }

    public void n0(nx4.c ui6, com.tencent.mm.storage.i8 msg, CharSequence chatText) {
        boolean zBooleanValue;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(chatText, "chatText");
        ArrayList arrayListU0 = u0(chatText);
        long msgId = msg.getMsgId();
        this.f187622o.f410341h = com.tencent.mm.storage.d3.E4(msg.V0());
        this.f187616f = msgId;
        com.tencent.mm.sdk.platformtools.x3.h(new ci(ui6));
        Boolean bool = this.f187623p;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_text_to_speech_stream, false));
            this.f187623p = boolValueOf;
            kotlin.jvm.internal.o.d(boolValueOf);
            zBooleanValue = boolValueOf.booleanValue();
        }
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "saveAndPlaySpeech!!", null);
            q0(ui6, msgId, msg.P0(), arrayListU0, false);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "saveAndPlaySpeechStream!!", null);
        long jP0 = msg.P0();
        String msgText = chatText.toString();
        kotlin.jvm.internal.o.g(msgText, "msgText");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "saveAndPlaySpeechStream", null);
        l0(ui6, arrayListU0, jP0);
        boolean z16 = !m0();
        AudioManager audioManager = com.tencent.mm.ui.tools.i0.f197157b;
        if (audioManager != null) {
            if (z16) {
                audioManager.setSpeakerphoneOn(true);
                com.tencent.mm.ui.tools.i0.f197157b.setMode(0);
            } else {
                audioManager.setSpeakerphoneOn(false);
                com.tencent.mm.ui.tools.i0.f197157b.setMode(3);
            }
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        if (msgText.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextToSpeechComponent", "msg is null", null);
            return;
        }
        kotlin.jvm.internal.c0 c0Var3 = new kotlin.jvm.internal.c0();
        String strR0 = r0();
        kotlinx.coroutines.x0 x0VarB = rg0.j1.b().f345549g.f345451e;
        if (x0VarB == null) {
            x0VarB = kotlinx.coroutines.y0.b();
        }
        ha4.u uVar = new ha4.u(msgId, msgText, strR0, x0VarB);
        uVar.f260362h = new ii(c0Var3, this, ui6, msgId, jP0, msgText);
        String str = uVar.f260359e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "start trans", null);
        if (com.tencent.mm.vfs.w6.k(uVar.d())) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "already downloaded", null);
            kotlinx.coroutines.l.d(uVar.f260358d, null, null, new ha4.r(uVar, null), 3, null);
            uVar.h(ha4.k.f260317e);
        } else {
            uVar.h(ha4.k.f260318f);
            kotlinx.coroutines.l.d(uVar.f260358d, null, null, new ha4.s(uVar, null), 3, null);
        }
        fw0.h hVar = this.f187618h;
        hVar.getClass();
        fw0.e eVar = hVar.f233928g;
        if (eVar != null) {
            eVar.c();
        }
        hVar.f233928g = new fw0.e(uVar);
        hVar.f233925d = uVar;
        fw0.h hVar2 = this.f187618h;
        boolean z17 = !m0();
        hVar2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(hVar2.f233923b, "switchSpeaker: " + z17, null);
        ew0.c.d(hVar2.f233927f, z17, 0, 2, null);
        fw0.h hVar3 = this.f187618h;
        gi giVar = new gi(c0Var, this, ui6, msgId, jP0, msgText, f0Var, arrayListU0, c0Var2, uVar);
        hVar3.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(hVar3.f233923b, "setStateListener " + giVar, null);
        hVar3.f233926e = giVar;
        fw0.h hVar4 = this.f187618h;
        com.tencent.mm.sdk.platformtools.m2.j(hVar4.f233923b, "startPlay", null);
        if (!(hVar4.f233924c != null ? r1.d() : true)) {
            com.tencent.mm.sdk.platformtools.m2.j(hVar4.f233923b, "now is playing", null);
            return;
        }
        if (hVar4.f233928g == null) {
            com.tencent.mm.sdk.platformtools.m2.s(hVar4.f233923b, "no audio source, delay init", null);
            return;
        }
        ew0.c cVar = hVar4.f233927f;
        cVar.b(cVar.f224303c, cVar.f224304d);
        fw0.f fVar = hVar4.f233924c;
        if (fVar == null || fVar.d()) {
            fw0.e eVar2 = hVar4.f233928g;
            kotlin.jvm.internal.o.d(eVar2);
            fw0.f fVar2 = new fw0.f(hVar4, eVar2, hVar4.f233927f);
            hVar4.f233924c = fVar2;
            ((rd5.t0) rd5.t0.f344539d).g(fVar2);
        }
    }

    public final void o0(int i16, long j16, String subText) {
        kotlin.jvm.internal.o.g(subText, "subText");
        HashMap<String, String> map = new HashMap<>();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('_');
        sb6.append(i16);
        map.put("utteranceId", sb6.toString());
        synchronized (com.tencent.mm.ui.tools.i0.class) {
            if (com.tencent.mm.ui.tools.i0.f197156a != null && !TextUtils.isEmpty(subText)) {
                com.tencent.mm.ui.tools.i0.f197156a.speak(subText.toString(), 1, map);
            }
        }
    }

    public final void p0(nx4.c ui6) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        com.tencent.mm.sdk.platformtools.x3.h(new di(this, ui6));
    }

    public final void q0(nx4.c ui6, long j16, long j17, ArrayList inputText, boolean z16) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(inputText, "inputText");
        l0(ui6, inputText, j17);
        boolean z17 = !m0();
        AudioManager audioManager = com.tencent.mm.ui.tools.i0.f197157b;
        if (audioManager != null) {
            if (z17) {
                audioManager.setSpeakerphoneOn(true);
                com.tencent.mm.ui.tools.i0.f197157b.setMode(0);
            } else {
                audioManager.setSpeakerphoneOn(false);
                com.tencent.mm.ui.tools.i0.f197157b.setMode(3);
            }
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        ew0.l lVar = this.f187617g;
        lVar.b();
        boolean z18 = !m0();
        String str = lVar.f224333b;
        com.tencent.mm.sdk.platformtools.m2.j(str, "switchSpeaker: " + z18, null);
        ew0.c.d(lVar.f224336e, z18, 0, 2, null);
        lVar.c();
        bi biVar = new bi(inputText, this, c0Var, ui6, j16, j17, f0Var, c0Var2);
        com.tencent.mm.sdk.platformtools.m2.j(str, "setAudioFilePlayStateListener", null);
        lVar.f224338g = biVar;
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new ei(inputText, this, j16, z16, null), 1, null);
        }
    }

    public final String r0() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (context == null || context.getCacheDir() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextToSpeechComponent", "path is empty, MMApplicationContext.getContext() == null", null);
            return "";
        }
        String str = rg0.j1.u().h() + "speech";
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "path is not exists, mkdir path: %s", str);
        }
        return str;
    }

    public void s0(nx4.c ui6, boolean z16) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "stopSpeech!!", null);
        if (!(this.f187617g.f224334c != null ? r0.d() : true)) {
            ew0.l.d(this.f187617g, true, false, 2, null);
            this.f187617g.b();
        }
        if (!(this.f187618h.f233924c != null ? r0.d() : true)) {
            fw0.h.a(this.f187618h, true, false, 2, null);
        }
        TextToSpeech textToSpeech = com.tencent.mm.ui.tools.i0.f197156a;
        if (textToSpeech != null && textToSpeech.isSpeaking()) {
            synchronized (com.tencent.mm.ui.tools.i0.class) {
                TextToSpeech textToSpeech2 = com.tencent.mm.ui.tools.i0.f197156a;
                if (textToSpeech2 != null) {
                    textToSpeech2.stop();
                }
            }
        }
        i0(1);
        if (z16 || this.f187615e != 0 || this.f187616f != 0) {
            p0(ui6);
        }
        this.f187615e = 0L;
        this.f187616f = 0L;
        ew0.l lVar = this.f187617g;
        com.tencent.mm.sdk.platformtools.m2.j(lVar.f224333b, "setAudioFilePlayStateListener", null);
        lVar.f224338g = null;
        fw0.h hVar = this.f187618h;
        hVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(hVar.f233923b, "setStateListener null", null);
        hVar.f233926e = null;
    }

    public ArrayList u0(CharSequence msgText) {
        kotlin.jvm.internal.o.g(msgText, "msgText");
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"\u3002", "\uff0c", "?", "\uff1f", "!", "\uff01", ";", "\uff1b", "\n"};
        String[] strArr2 = {",", "~", "\uff5e", "\u3001", "-", "\u2014", "(", ")", "\uff08", "\uff09", " "};
        int length = msgText.length();
        String[] strArr3 = new String[length];
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < length) {
            int i19 = i16 + 1;
            String string = msgText.subSequence(i16, i19).toString();
            strArr3[i16] = string;
            if (i16 >= i17 + 10) {
                if (i16 < i17 + 22) {
                    if (ph5.z.E(strArr, string)) {
                        rz5 rz5Var = new rz5();
                        rz5Var.f409459d = msgText.subSequence(i17, i19).toString();
                        rz5Var.f409460e = i17;
                        arrayList.add(rz5Var);
                        i17 = i19;
                        i18 = i17;
                    }
                } else if (ph5.z.E(strArr, string) || ph5.z.E(strArr2, strArr3[i16])) {
                    rz5 rz5Var2 = new rz5();
                    rz5Var2.f409459d = msgText.subSequence(i17, i19).toString();
                    rz5Var2.f409460e = i17;
                    arrayList.add(rz5Var2);
                    i17 = i19;
                    i18 = i17;
                }
            }
            if (i16 == length - 1 && (i16 == 0 || i18 < i16)) {
                rz5 rz5Var3 = new rz5();
                rz5Var3.f409459d = msgText.subSequence(i17, i19).toString();
                rz5Var3.f409460e = i17;
                arrayList.add(rz5Var3);
                i18 = i19;
            }
            i16 = i19;
        }
        return arrayList;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "onChattingExitAnimStart!!", null);
        nx4.c mChattingContext = this.f186947d;
        kotlin.jvm.internal.o.f(mChattingContext, "mChattingContext");
        s0(mChattingContext, false);
        com.tencent.mm.ui.tools.i0.a();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        hx4.r0 r0Var = (hx4.r0) this.f186947d.f315255c.a(hx4.r0.class);
        boolean z16 = (js4.d.b() && js4.d.f()) ? false : 8;
        com.tencent.mm.ui.j jVar = ((tb) r0Var).f188114p;
        boolean z17 = !z16;
        jVar.getClass();
        jVar.f195795m.setVisibility(z17 ? 0 : 8);
    }
}
