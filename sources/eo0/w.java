package eo0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class w implements com.tencent.maas.speech.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f222442a;

    public w(di5.l lVar) {
        this.f222442a = lVar;
    }

    @Override // com.tencent.maas.speech.c
    public void a(MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo, MJError mJError) {
        di5.l lVar = this.f222442a;
        if (mJError != null || mJAsyncSpeechSubmitResponseInfo == null) {
            StringBuilder sb6 = new StringBuilder("onComplete: message ");
            sb6.append(mJError != null ? mJError.message : null);
            m2.e("VideoSubtitleTaskExecutor", sb6.toString(), null);
            lVar.invoke(null);
            return;
        }
        m2.j("VideoSubtitleTaskExecutor", "submitAsyncSpeechRequest onComplete: responseInfo taskID " + mJAsyncSpeechSubmitResponseInfo.f29984b + " submitTaskID " + mJAsyncSpeechSubmitResponseInfo.f29983a, null);
        StringBuilder sb7 = new StringBuilder("submitAsyncSpeechRequest onComplete: responseInfo queryIntervalMillis ");
        sb7.append(mJAsyncSpeechSubmitResponseInfo.f29985c);
        m2.j("VideoSubtitleTaskExecutor", sb7.toString(), null);
        lVar.invoke(mJAsyncSpeechSubmitResponseInfo);
    }
}
