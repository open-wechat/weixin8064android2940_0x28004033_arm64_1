package com.tencent.mm.ui.chatting.component;

import android.speech.tts.TextToSpeech;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class zh implements TextToSpeech.OnInitListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji f188416a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f188417b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f188418c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f188419d;

    public zh(ji jiVar, nx4.c cVar, long j16, ArrayList arrayList) {
        this.f188416a = jiVar;
        this.f188417b = cVar;
        this.f188418c = j16;
        this.f188419d = arrayList;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i16) {
        TextToSpeech textToSpeech;
        if (i16 != 0 || (textToSpeech = com.tencent.mm.ui.tools.i0.f197156a) == null) {
            return;
        }
        textToSpeech.setOnUtteranceProgressListener(new yh(this.f188416a, this.f188417b, this.f188418c, this.f188419d));
    }
}
