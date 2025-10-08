package com.tencent.mm.ui.chatting.component;

import android.os.Looper;
import android.speech.tts.UtteranceProgressListener;
import java.util.ArrayList;
import java.util.List;
import wq4.rz5;
import wq4.sz5;

/* loaded from: classes13.dex */
public final class yh extends UtteranceProgressListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji f188384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f188385b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f188386c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f188387d;

    public yh(ji jiVar, nx4.c cVar, long j16, ArrayList arrayList) {
        this.f188384a = jiVar;
        this.f188385b = cVar;
        this.f188386c = j16;
        this.f188387d = arrayList;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onDone(String utteranceId) throws NumberFormatException {
        kotlin.jvm.internal.o.g(utteranceId, "utteranceId");
        List listB0 = wk5.n0.b0(utteranceId, new String[]{"_"}, false, 0, 6, null);
        long j16 = Long.parseLong((String) listB0.get(0));
        int i16 = Integer.parseInt((String) listB0.get(1));
        int i17 = i16 + 1;
        ArrayList arrayList = this.f188387d;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        rz5 rz5Var = (rz5) obj;
        ji jiVar = this.f188384a;
        com.tencent.mm.sdk.platformtools.e4 e4Var = jiVar.f187620m;
        kotlin.jvm.internal.o.d(e4Var);
        e4Var.d();
        int length = rz5Var.f409460e + rz5Var.f409459d.length();
        hx4.v1 v1Var = jiVar.f187619i;
        if (v1Var != null) {
            v1Var.a(length, Long.valueOf(j16));
        }
        if (i16 == arrayList.size() - 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "notify end", null);
            jiVar.i0(2);
            jiVar.p0(this.f188385b);
            return;
        }
        rz5 rz5Var2 = (rz5) arrayList.get(i17);
        if (rz5Var2 != null && rz5Var2.f409461f) {
            String subText = ((rz5) arrayList.get(i17)).f409459d;
            kotlin.jvm.internal.o.f(subText, "subText");
            jiVar.o0(i17, j16, subText);
        } else {
            ew0.l lVar = jiVar.f187617g;
            com.tencent.mm.sdk.platformtools.m2.j(lVar.f224333b, "resume", null);
            lVar.f224336e.a(false);
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onError(String utteranceId) {
        kotlin.jvm.internal.o.g(utteranceId, "utteranceId");
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onStart(String utteranceId) throws NumberFormatException {
        kotlin.jvm.internal.o.g(utteranceId, "utteranceId");
        List listB0 = wk5.n0.b0(utteranceId, new String[]{"_"}, false, 0, 6, null);
        long j16 = Long.parseLong((String) listB0.get(0));
        int i16 = Integer.parseInt((String) listB0.get(1));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "play with android tts onStart:%s, msgId:%s, index:%s", utteranceId, Long.valueOf(j16), Integer.valueOf(i16));
        ji jiVar = this.f188384a;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextToSpeechComponent", "notify start", null);
            nx4.c cVar = this.f188385b;
            jiVar.j0(cVar);
            jiVar.k0(cVar);
            jiVar.f187615e = j16;
            jiVar.f187622o.f410337d = this.f188386c;
            jiVar.f187616f = 0L;
            com.tencent.mm.sdk.platformtools.x3.h(new wh(cVar));
        }
        sz5 sz5Var = jiVar.f187622o;
        if (i16 >= sz5Var.f410338e) {
            sz5Var.f410338e = i16 + 1;
        }
        Object obj = this.f188387d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        rz5 rz5Var = (rz5) obj;
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        int i17 = rz5Var.f409460e;
        f0Var.f292775d = i17;
        hx4.v1 v1Var = jiVar.f187619i;
        if (v1Var != null) {
            v1Var.a(i17, Long.valueOf(j16));
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new xh(f0Var, rz5Var, this.f188384a, j16), true);
        jiVar.f187620m = e4Var;
        e4Var.c(0L, 200L);
    }
}
