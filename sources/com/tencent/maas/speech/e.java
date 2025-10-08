package com.tencent.maas.speech;

import com.tencent.maas.speech.MJSpeechManagerCallback$MJSpeechManagerCallbackArg;

/* loaded from: classes12.dex */
public class e extends MJSpeechManagerCallback$BaseCallback {

    /* renamed from: a */
    public final b f30004a;

    public e(MJSpeechManager mJSpeechManager, b bVar, boolean z16) {
        super(mJSpeechManager, z16);
        this.f30004a = bVar;
    }

    @Override // com.tencent.maas.speech.MJSpeechManagerCallback$BaseCallback
    public void onInvoke(MJSpeechManager mJSpeechManager, Object obj) {
        MJSpeechManagerCallback$MJSpeechManagerCallbackArg.AsyncQueryCompleteArg asyncQueryCompleteArg = (MJSpeechManagerCallback$MJSpeechManagerCallbackArg.AsyncQueryCompleteArg) obj;
        b bVar = this.f30004a;
        if (bVar == null || asyncQueryCompleteArg == null) {
            return;
        }
        bVar.a(asyncQueryCompleteArg.responseInfo, asyncQueryCompleteArg.error);
    }
}
