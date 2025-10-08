package com.tencent.maas.speech;

import com.tencent.maas.speech.MJSpeechManagerCallback$MJSpeechManagerCallbackArg;

/* loaded from: classes12.dex */
public class f extends MJSpeechManagerCallback$BaseCallback {

    /* renamed from: a */
    public final c f30005a;

    public f(MJSpeechManager mJSpeechManager, c cVar, boolean z16) {
        super(mJSpeechManager, z16);
        this.f30005a = cVar;
    }

    @Override // com.tencent.maas.speech.MJSpeechManagerCallback$BaseCallback
    public void onInvoke(MJSpeechManager mJSpeechManager, Object obj) {
        MJSpeechManagerCallback$MJSpeechManagerCallbackArg.AsyncSubmitCompleteArg asyncSubmitCompleteArg = (MJSpeechManagerCallback$MJSpeechManagerCallbackArg.AsyncSubmitCompleteArg) obj;
        c cVar = this.f30005a;
        if (cVar == null || asyncSubmitCompleteArg == null) {
            return;
        }
        cVar.a(asyncSubmitCompleteArg.responseInfo, asyncSubmitCompleteArg.error);
    }
}
